package io.github.logeshlodi.selenium.classic.advanced;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/*
 * Dec 2026: in two CI live runs Edge never finished loading self-signed.badssl.com, and with
 * Selenium's default page-load timeout (5 minutes) the example hung until the run stopped it.
 * It now sets a 30-second page-load timeout and, if the page does not load in time, tries once
 * more in a new Edge window. The lesson (setAcceptInsecureCerts) is unchanged.
 */
public class UntrustedCertificateEdgeExample {

	public static void main(String[] args) {

		for (int attempt = 1; ; attempt++) {
			//Creating an object of EdgeOptions class
			EdgeOptions edgeOptions = new EdgeOptions();

			//Accepting the Insecure certificates through boolean parameter
			edgeOptions.setAcceptInsecureCerts(true);

			//Creating instance of Edge driver by passing reference of EdgeOptions object
			// No driver path needed: Selenium Manager finds msedgedriver
			WebDriver driver = new EdgeDriver(edgeOptions);
			try {
				driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
				driver.get("https://self-signed.badssl.com/");
				System.out.println("The page title is : " + driver.getTitle());
				return;
			} catch (TimeoutException e) {
				if (attempt == 2) {
					throw e;
				}
				System.out.println("The page did not load in 30 seconds; trying once more in a new Edge window");
			} finally {
				driver.quit();
			}
		}
	}

}
