package io.github.logeshlodi.selenium.classic.javascript;

import java.time.Duration;
import java.util.Locale;

import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Certificate errors and JavaScript, two ways.
 *
 * Way 1, the first version's way (restored from the old version, December 2026): on Safari's
 * certificate warning page, call Safari's own script
 * CertificateWarningController.visitInsecureWebsiteWithTemporaryBypass() with JavascriptExecutor to
 * click through the warning. That script exists only on Safari's warning page (the import of
 * SafariDriver was in the first version), so this way runs only on macOS, and newer Safari versions
 * may not have the script any more: then the program says so and goes on with way 2.
 * Turn on "Allow Remote Automation" in Safari's Develop menu once (or run safaridriver --enable).
 *
 * Way 2, the supported way in every browser: the acceptInsecureCerts capability (see also
 * advanced.UntrustedCertificateChromeExample). Once the page loads, JavascriptExecutor can read it as
 * usual. Live site: badssl.com, which serves broken certificates on purpose.
 * learn-selenium-java has the same two ways in its SafariCertificateWarningExample.
 */
public class SafariCertificateWarningExample {

	public static void main(String[] args) {
		if (System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac")) {
			safariWay();
		} else {
			System.out.println("Way 1 needs Safari, which runs only on macOS: skipped here.");
		}

		// Way 2: acceptInsecureCerts
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get("https://self-signed.badssl.com/");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			Object protocol = js.executeScript("return location.protocol");
			Object heading = js.executeScript("return document.querySelector('h1') && document.querySelector('h1').textContent");
			System.out.println("The page title is : " + driver.getTitle());
			System.out.println("Protocol " + protocol + ", heading: " + heading);
		} finally {
			driver.quit();
		}
	}

	/** Way 1: Safari's own JavaScript on its warning page. */
	private static void safariWay() {
		WebDriver driver = new SafariDriver();
		try {
			driver.get("https://revoked.badssl.com");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("CertificateWarningController.visitInsecureWebsiteWithTemporaryBypass()");
			try {
				new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> "revoked.badssl.com".equals(webDriver.getTitle()));
			} catch (TimeoutException e) {
				System.out.println("Way 1: the page did not open after the bypass");
			}
			System.out.println("Way 1, the page title is : " + driver.getTitle());
		} catch (JavascriptException e) {
			System.out.println("Way 1 does not work in this Safari: " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
