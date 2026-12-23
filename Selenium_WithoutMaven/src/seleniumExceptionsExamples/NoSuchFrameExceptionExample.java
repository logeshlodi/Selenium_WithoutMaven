package seleniumExceptionsExamples;

import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Switching to a frame index that does not exist (the page has 2 frames, index 5 is asked for).
 * Local practice page: practice-pages/frames.html
 */
public class NoSuchFrameExceptionExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("frames.html"));
			driver.switchTo().frame(5);
			throw new AssertionError("Expected NoSuchFrameException, but nothing was thrown");
		} catch (NoSuchFrameException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
