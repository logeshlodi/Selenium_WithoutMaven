package io.github.logeshlodi.selenium.classic.waits;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Explicit wait for an alert that opens a few seconds after a click.
 *
 * Dec 2026: runs on LetCode's live waits page (letcode.in/waits), whose button opens an alert
 * after a delay, instead of only a local page, and checks the alert the wait returned.
 * Local copy: practice-pages/letcode/waits.html.
 */
public class ExplicitWaitAlertIsPresentExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("letcode/waits.html", "https://letcode.in/waits"));

			driver.findElement(By.id("accept")).click();

			// Wait up to 30 seconds for the alert; the page opens it after a few seconds
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			// Alert accept = driver.switchTo().alert(); would fail here: the alert is not open yet
			String text = alert.getText();
			System.out.println("Alert says: " + text);
			alert.accept();
			Check.check(text != null && !text.isBlank(), "the wait returned the alert");
		} finally {
			driver.quit();
		}
	}
}
