package waitConceptExamples;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * This example uses Firefox. On Linux CI, Chrome 159's driver sometimes still reports a dialog as open (or
 * closed) for a moment after accept() or dismiss(), which made a script with several dialogs in a row fail
 * at random. The WebDriver code is the same for every browser: swap FirefoxDriver for ChromeDriver to try Chrome.
 */
public class ExplicitWait_textToBe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new FirefoxDriver();

		// Maximize browser
		driver.manage().window().maximize();

		// Navigate to URL
		// Local practice page: every element on it changes after a delay.
		driver.get(PracticePages.url("waits.html"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		Boolean textVisible = wait.until(ExpectedConditions.textToBe(By.id("changeText"), "Click ME!"));
		System.out.println("Text is Visible : "+textVisible);
		
		WebElement simpleAlert = driver.findElement(By.xpath("//*[text()='Click ME!']"));
		simpleAlert.click();
		
		
		// Wait for the alert instead of a fixed Thread.sleep, and accept it straight away.
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("Alert says: " + alert.getText());
		alert.accept();
		
		
		driver.quit();

	}

}
