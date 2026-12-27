package io.github.logeshlodi.selenium.classic.capabilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Starts Chrome in incognito mode with ChromeOptions.
 *
 * DesiredCapabilities is the Selenium 3 way and is not needed in Selenium 4:
 *   DesiredCapabilities capabilities = DesiredCapabilities.chrome();   // removed in Selenium 4
 *   capabilities.setCapability(ChromeOptions.CAPABILITY, options);
 * The browser's Options class (ChromeOptions, EdgeOptions, FirefoxOptions) replaces it.
 */
public class ChromeIncognitoExample {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");

		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			System.out.println(driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
