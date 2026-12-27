package io.github.logeshlodi.selenium.classic.capabilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

/**
 * Starts Firefox in a private window.
 *
 * Another way is a Firefox profile with private browsing switched on:
 *   FirefoxProfile profile = new FirefoxProfile();
 *   profile.setPreference("browser.privatebrowsing.autostart", true);
 *   options.setProfile(profile);
 * Pointing at your own everyday profile folder also loads its bookmarks and extensions,
 * which makes tests depend on one machine, so a fresh profile is the better habit.
 */
public class FirefoxPrivateExample {

	public static void main(String[] args) {
		FirefoxOptions firefoxOptions = new FirefoxOptions();
		firefoxOptions.addArguments("-private");

		// Shown for reference: a fresh profile with private browsing on.
		FirefoxProfile profile = new FirefoxProfile();
		profile.setPreference("browser.privatebrowsing.autostart", true);
		firefoxOptions.setProfile(profile);

		WebDriver driver = new FirefoxDriver(firefoxOptions);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			System.out.println(driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
