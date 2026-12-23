package waitConceptExamples;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

public class ExplicitWait_alertIsPresent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();

		// Maximize browser
		driver.manage().window().maximize();

		// Navigate to URL
		// Local practice page: every element on it changes after a delay.
		driver.get(PracticePages.url("waits.html"));
		
		WebElement simpleAlert = driver.findElement(By.id("accept"));
		simpleAlert.click();
		
		//Wait up to 30 seconds for the alert; the page opens it after 2 seconds
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());

		//Alert accept = driver.switchTo().alert();
		alert.accept();
		
		driver.quit();

	}

}