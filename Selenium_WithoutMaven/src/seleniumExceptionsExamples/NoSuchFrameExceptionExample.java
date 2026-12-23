package seleniumExceptionsExamples;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoSuchFrameExceptionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver= new ChromeDriver();
		driver.get("http://www.leafground.com/frame.xhtml");

		driver.switchTo().frame(5);
	}

}
