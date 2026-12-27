package io.github.logeshlodi.selenium.classic.javascript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Certificate errors and JavaScript.
 *
 * The first version called CertificateWarningController.visitInsecureWebsiteWithTemporaryBypass(),
 * a script that only existed on Internet Explorer's warning page. Modern browsers do not let page
 * JavaScript skip a certificate warning, so the supported way is the acceptInsecureCerts capability
 * (see advanced.UntrustedCertificateChromeExample). Once the page loads, JavascriptExecutor
 * can read it as usual. Live site: badssl.com, which serves broken certificates on purpose.
 */
public class SafariCertificateWarningExample {

	public static void main(String[] args) {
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
}
