package seleniumExceptionsExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * An element found before the page changed is "stale" afterwards.
 * Searching rebuilds the search form, so the old searchBox reference no longer points at the page.
 * The fix is to find the element again after the change. Uses the local search page.
 */
public class StaleElementReferenceExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("search.html"));
			WebElement searchBox = driver.findElement(By.name("q"));
			searchBox.sendKeys("Agni" + Keys.ENTER);
			// Fix: WebElement freshSearchBox = driver.findElement(By.name("q"));
			searchBox.clear();
			throw new AssertionError("Expected StaleElementReferenceException, but nothing was thrown");
		} catch (StaleElementReferenceException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
