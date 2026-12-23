package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.UnexpectedAlertBehaviour;

import support.PracticePages;

/**
 * Working with the page while a JavaScript alert is open throws UnhandledAlertException.
 * Selenium 4 dismisses unexpected alerts by default and then throws, so this example asks it to
 * leave the alert alone (UnexpectedAlertBehaviour.IGNORE) to make the exception easy to see.
 * Local practice page: practice-pages/alerts.html
 */
public class UnhandledAlertExample {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get(PracticePages.url("alerts.html"));
			driver.findElement(By.xpath("//button[contains(text(),'Alert Box')]")).click();
			// The alert is still open, so the next command fails.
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
