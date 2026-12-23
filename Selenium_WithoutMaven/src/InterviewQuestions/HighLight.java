package InterviewQuestions;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HighLight {

	public static void main(String[] args) throws InterruptedException, AWTException{
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		ChromeDriver driver = new ChromeDriver();		
		driver.manage().window().maximize();		
		driver.get("http://google.com/");
		WebElement button = driver.findElement(By.name("btnK"));

		for (int i = 0; i <= 10; i++) {
			driver.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');",button);
			Thread.sleep(250);
			driver.executeScript("arguments[0].setAttribute('style','background: red');", button);
			Thread.sleep(250);
		}
		driver.quit();
	}

}
