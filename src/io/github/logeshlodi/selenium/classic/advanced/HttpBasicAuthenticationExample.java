package io.github.logeshlodi.selenium.classic.advanced;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Logging in through the browser's own username/password pop-up (HTTP Basic authentication).
 * Selenium cannot type into that pop-up, so there are three ways around it.
 * Live site: the-internet.herokuapp.com/basic_auth (public demo login admin/admin).
 *
 *   Way 1 (default): register the credentials with HasAuthentication (Selenium 4, Chromium browsers).
 *   Way 2: put the credentials in the URL. Simple, but some browsers block it and it leaks into logs.
 *   Way 3: a Chrome extension that answers the pop-up. This was the original lesson; current Chrome
 *          releases may refuse unpacked or old extensions, so try it with: ... HttpBasicAuthenticationExample 3
 */
public class HttpBasicAuthenticationExample {

	public static void main(String[] args) {
		int way = args.length > 0 ? Integer.parseInt(args[0]) : 1;
		ChromeOptions options = new ChromeOptions();
		if (way == 3) {
			options.addExtensions(new File("extensions/http-window-authentication.crx"));
		}
		ChromeDriver driver = new ChromeDriver(options);
		try {
			if (way == 1) {
				((HasAuthentication) driver).register(UsernameAndPassword.of("admin", "admin"));
				driver.get("https://the-internet.herokuapp.com/basic_auth");
			} else if (way == 2) {
				driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
			} else {
				// The extension id is fixed by the .crx file; Chrome shows it on chrome://extensions
				driver.get("chrome-extension://enhldmjbphoeibbpdhmjkchohnidgnah/popin.html");
				driver.findElement(By.id("url")).sendKeys("https://the-internet.herokuapp.com/basic_auth");
				driver.findElement(By.id("username")).sendKeys("admin");
				driver.findElement(By.id("password")).sendKeys("admin");
				driver.findElement(By.xpath("//button[.='Add']")).click();
				driver.get("https://the-internet.herokuapp.com/basic_auth");
			}

			String message = driver.findElement(By.tagName("p")).getText();
			System.out.println("Way " + way + ": " + message);
			if (!message.contains("Congratulations")) {
				throw new AssertionError("Login through the pop-up did not work: " + message);
			}
		} finally {
			driver.quit();
		}
	}
}
