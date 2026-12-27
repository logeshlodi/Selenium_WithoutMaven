package io.github.logeshlodi.selenium.classic.exceptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * An element found before the page changed is "stale" afterwards.
 * Searching opens a new page, so the old searchBox reference no longer points at anything.
 * The fix is to find what you need again after the change.
 *
 * Dec 2026: searches the live Wikipedia portal (www.wikipedia.org) instead of a local copy of
 * Google's page (Google shows bot checks to automated browsers). The program waits until the new
 * page has loaded before it uses the old element: a command sent while the browser is still
 * swapping pages can fail with another error. Then it shows the fix: the heading found again on
 * the new page. Local copy: practice-pages/wikipedia/.
 */
public class StaleElementReferenceExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
			WebElement searchBox = driver.findElement(By.name("search"));
			searchBox.sendKeys("Agni" + Keys.ENTER);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			wait.until(ExpectedConditions.stalenessOf(searchBox));
			wait.until(ExpectedConditions.titleContains("Agni"));
			wait.until(webDriver -> "complete".equals(((JavascriptExecutor) webDriver).executeScript("return document.readyState")));

			boolean thrown = false;
			try {
				searchBox.clear();
			} catch (StaleElementReferenceException e) {
				// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
				System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
				thrown = true;
			}
			Check.check(thrown, "the element from the old page throws StaleElementReferenceException");

			// The fix: find the element again on the new page
			WebElement heading = driver.findElement(By.id("firstHeading"));
			System.out.println("Found again on the new page: " + heading.getText());
			Check.checkEquals("Agni", heading.getText(), "the heading found on the new page can be used");
		} finally {
			driver.quit();
		}
	}
}
