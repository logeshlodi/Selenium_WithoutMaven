package io.github.logeshlodi.selenium.classic.advanced;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class UntrustedCertificateChromeExample {

	public static void main(String[] args) {

		//Create instance of ChromeOptions Class
		ChromeOptions chromeOptions = new ChromeOptions();

		//Using the accept insecure cert method with true as parameter to accept the untrusted certificate
		chromeOptions.setAcceptInsecureCerts(true);
				
		//Creating instance of Chrome driver by passing reference of ChromeOptions object
		WebDriver driver = new ChromeDriver(chromeOptions);
		
		//Launching the URL
		driver.get("https://expired.badssl.com/");
		System.out.println("The page title is : " +driver.getTitle());
		driver.quit();
	}

}