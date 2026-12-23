package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Clearing a read-only text box throws InvalidElementStateException.
 * Local practice page: practice-pages/HiddenField.html
 */
public class InvalidElementStateExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("HiddenField.html"));
			driver.findElement(By.id("textID")).clear();
			throw new AssertionError("Expected InvalidElementStateException, but nothing was thrown");
		} catch (InvalidElementStateException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
