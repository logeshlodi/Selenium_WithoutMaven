package cookiesExamples;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * Logs in, then saves every cookie to output/Cookies.data so useStoredCookie can log in again without the form.
 *
 * Local practice page: practice-pages/login.html (any user name, password "practice"). It keeps the login
 * in a cookie, as many real sites keep a session id. Never put a real password in code.
 * (A public demo site was tried first, but its server only accepts a session cookie on the connection
 * that created it, so the reuse step could not be shown reliably.)
 *
 * Cookie API cheat sheet:
 *   driver.manage().getCookies()             all cookies
 *   driver.manage().getCookieNamed(name)     one cookie
 *   driver.manage().addCookie(cookie)        add (you must be on the cookie's domain first)
 *   driver.manage().deleteCookieNamed(name)  delete one
 *   driver.manage().deleteAllCookies()       delete all
 */
public class ReadCookieDetails {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("login.html"));
			driver.findElement(By.id("username")).sendKeys("learner");
			driver.findElement(By.id("password")).sendKeys("practice");
			driver.findElement(By.cssSelector("button[type='submit']")).click();
			// Wait until the login has finished: the site sets the logged-in session cookie on the next page.
			new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.urlContains("/secure"));
			System.out.println("Logged in, now on: " + driver.getCurrentUrl());

			File file = new File("output/Cookies.data");
			file.getParentFile().mkdirs();
			// try-with-resources closes the file even if something fails
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
				for (Cookie ck : driver.manage().getCookies()) {
					// Expiry is saved as milliseconds since 1970, which is easy to read back. null = session cookie.
					String expiry = ck.getExpiry() == null ? "null" : String.valueOf(ck.getExpiry().getTime());
					String line = ck.getName() + ";" + ck.getValue() + ";" + ck.getDomain() + ";" + ck.getPath() + ";"
							+ expiry + ";" + ck.isSecure();
					writer.write(line);
					writer.newLine();
					System.out.println("Cookie : " + ck.getName() + " (domain " + ck.getDomain() + ")");
				}
			}
			System.out.println("Saved cookies to " + file);
		} finally {
			driver.quit();
		}
	}
}
