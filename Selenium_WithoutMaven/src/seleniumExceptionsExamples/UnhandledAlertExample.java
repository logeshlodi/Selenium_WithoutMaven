package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnhandledAlertExample {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		
		WebDriver driver= new ChromeDriver();
		driver.get("http://www.leafground.com/Alert.xhtml");
		
		WebElement alert=driver.findElement(By.xpath("//button[contains(text(),'Alert Box')]"));
		alert.click();
		
		WebElement getLabel=driver.findElement(
		By.xpath("//*[@id='contentblock']/section/div[1]/div/div/label"));
		
		getLabel.click();
	}
}
