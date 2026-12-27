package io.github.logeshlodi.selenium.classic.exceptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Working with the page while a JavaScript alert is open throws UnhandledAlertException.
 * Selenium 4 dismisses unexpected alerts by default and then throws, so this example asks it to
 * leave the alert alone (UnexpectedAlertBehaviour.IGNORE) to make the exception easy to see.
 *
 * Dec 2026: uses the live JavaScript alerts page of the-internet.herokuapp.com (kept by Sauce Labs
 * for practice) instead of only a local page. Local copy: practice-pages/theinternet/javascript_alerts.html.
 */
public class UnhandledAlertExample {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get(PracticePages.page("theinternet/javascript_alerts.html", "https://the-internet.herokuapp.com/javascript_alerts"));
			driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
			// Wait until the alert is open (alertIsPresent does not close it), then use the page: that command fails.
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
			driver.findElement(By.id("result")).click();
			throw new AssertionError("Expected UnhandledAlertException, but nothing was thrown");
		} catch (UnhandledAlertException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
