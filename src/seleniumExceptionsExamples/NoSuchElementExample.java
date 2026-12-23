package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Looking for an element with a wrong locator (name "qb" instead of "q") throws NoSuchElementException.
 * Uses the local search page (Google shows bot checks to automated browsers).
 */
public class NoSuchElementExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("search.html"));
			driver.findElement(By.name("qb")).sendKeys("Agni");
			throw new AssertionError("Expected NoSuchElementException, but nothing was thrown");
		} catch (NoSuchElementException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
