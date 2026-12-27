package io.github.logeshlodi.selenium.classic.advanced;

import org.openqa.selenium.InsecureCertificateException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Untrusted (self-signed) certificate in Firefox, both ways:
 * 1. acceptInsecureCerts = false (the default): Selenium throws InsecureCertificateException.
 * 2. acceptInsecureCerts = true: the page opens.
 * Live site: badssl.com, which serves broken certificates on purpose.
 */
public class UntrustedCertificateFirefoxExample {

	public static void main(String[] args) {
		open(false);
		open(true);
	}

	private static void open(boolean acceptInsecureCerts) {
		FirefoxOptions firefoxOptions = new FirefoxOptions();
		firefoxOptions.setAcceptInsecureCerts(acceptInsecureCerts);
		WebDriver driver = new FirefoxDriver(firefoxOptions);
		try {
			driver.get("https://self-signed.badssl.com/");
			System.out.println("acceptInsecureCerts=" + acceptInsecureCerts + ": page title is " + driver.getTitle());
		} catch (InsecureCertificateException e) {
			System.out.println("acceptInsecureCerts=" + acceptInsecureCerts + ": Firefox refused the certificate ("
					+ e.getClass().getSimpleName() + ")");
		} finally {
			driver.quit();
		}
	}
}
