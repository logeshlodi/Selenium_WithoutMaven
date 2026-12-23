package waitConceptExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

public class ExplicitWait_invisibilityOf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
				WebDriver driver = new ChromeDriver();

				// Maximize browser
				driver.manage().window().maximize();

				// Navigate to URL
				// Local practice page: every element on it changes after a delay.
		driver.get(PracticePages.url("waits.html"));
				
						
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				WebElement buttonDisapper = driver.findElement(By.id("btn"));
				Boolean btn = wait.until(ExpectedConditions.invisibilityOf(buttonDisapper));
				System.out.println("Button get Disapper : " +btn);
				
				WebElement textAppear = driver.findElement(By.xpath("//*[contains(text(),'Button is disappeared')]"));
				WebElement text = wait.until(ExpectedConditions.visibilityOf(textAppear));
			    String textString =  text.getText().toString();
				System.out.println("Text that Appear :  " +textString);
				
				String str = "I know you can do it! Button is disappeared!";
				if(str.equalsIgnoreCase(textString))
				{
					System.out.println("Both are Same");
				}
				
				
				driver.quit();

	}

}
