package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Clicking an element that is on the page but hidden.
 * Selenium 3 threw ElementNotVisibleException; Selenium 4 throws ElementNotInteractableException.
 * Local practice page: practice-pages/HiddenField.html
 */
public class ElementNotVisibleExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("HiddenField.html"));
			driver.findElement(By.id("buttonID")).click();
			throw new AssertionError("Expected ElementNotInteractableException, but nothing was thrown");
		} catch (ElementNotInteractableException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
