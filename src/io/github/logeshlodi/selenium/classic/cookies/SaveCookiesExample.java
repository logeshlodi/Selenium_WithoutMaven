package io.github.logeshlodi.selenium.classic.cookies;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Logs in, then saves every cookie to output/Cookies.data so UseStoredCookiesExample can log in again without the form.
 *
 * Dec 2026: logs in to the live Sauce Demo shop (www.saucedemo.com, kept by Sauce Labs for
 * practice) with the public demo login its own login page prints (standard_user / secret_sauce),
 * instead of only a local page. Sauce Demo keeps the login in a cookie ("session-username"), so
 * the reuse step in UseStoredCookiesExample works on the live site too. Local copy: practice-pages/saucedemo/.
 * Never put a real password in code.
 *
 * Cookie API cheat sheet:
 *   driver.manage().getCookies()             all cookies
 *   driver.manage().getCookieNamed(name)     one cookie
 *   driver.manage().addCookie(cookie)        add (you must be on the cookie's domain first)
 *   driver.manage().deleteCookieNamed(name)  delete one
 *   driver.manage().deleteAllCookies()       delete all
 */
public class SaveCookiesExample {

	/** Where the cookies are saved; UseStoredCookiesExample reads the same file. */
	static final File COOKIE_FILE = new File("output/Cookies.data");

	/** The shop's address, local or live; UseStoredCookiesExample opens the same one. */
	static String shop(String page) {
		return PracticePages.page("saucedemo/" + (page.isEmpty() ? "index.html" : page), "https://www.saucedemo.com/" + page);
	}

	/**
	 * Chrome options that turn off Chrome's password manager: after a login with a well-known demo
	 * password, it opens its own "Change your password" dialog over the page.
	 */
	static ChromeOptions withoutPasswordManager() {
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", Map.of(
				"credentials_enable_service", false,
				"profile.password_manager_enabled", false,
				"profile.password_manager_leak_detection", false));
		return options;
	}

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver(withoutPasswordManager());
		try {
			driver.get(shop(""));
			driver.findElement(By.id("user-name")).sendKeys("standard_user");
			driver.findElement(By.id("password")).sendKeys("secret_sauce");
			driver.findElement(By.id("login-button")).click();
			// Wait until the login has finished: the shop sets the session cookie and opens the products page.
			new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.urlContains("inventory"));
			System.out.println("Logged in, now on: " + driver.getCurrentUrl());

			Set<Cookie> cookies = driver.manage().getCookies();
			Check.check(driver.manage().getCookieNamed("session-username") != null, "the login set the session cookie");

			COOKIE_FILE.getParentFile().mkdirs();
			// try-with-resources closes the file even if something fails
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(COOKIE_FILE))) {
				for (Cookie cookie : cookies) {
					// Expiry is saved as milliseconds since 1970, which is easy to read back. null = session cookie.
					String expiry = cookie.getExpiry() == null ? "null" : String.valueOf(cookie.getExpiry().getTime());
					String line = cookie.getName() + ";" + cookie.getValue() + ";" + cookie.getDomain() + ";" + cookie.getPath() + ";"
							+ expiry + ";" + cookie.isSecure();
					writer.write(line);
					writer.newLine();
					System.out.println("Cookie : " + cookie.getName() + " (domain " + cookie.getDomain() + ")");
				}
			}
			System.out.println("Saved " + cookies.size() + " cookies to " + COOKIE_FILE);
		} finally {
			driver.quit();
		}
	}
}
