package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Using the driver after quit() throws NoSuchSessionException: the browser session is gone.
 */
public class NoSuchSessionExceptionExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("search.html"));
			driver.quit();
			driver.findElement(By.name("q"));
			throw new AssertionError("Expected NoSuchSessionException, but nothing was thrown");
		} catch (NoSuchSessionException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
