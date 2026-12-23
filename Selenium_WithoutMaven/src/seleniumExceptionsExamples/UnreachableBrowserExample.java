package seleniumExceptionsExamples;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class UnreachableBrowserExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.

		WebDriver driver= new InternetExplorerDriver();
		driver.get("http://www.google.co.in");
	}

}
