package io.github.logeshlodi.selenium.classic.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Switching to a frame index that does not exist (the page has 3 frames, index 5 is asked for).
 *
 * Dec 2026: uses LeafGround's live frame page (www.leafground.com/frame.xhtml), which replaced
 * the old frames page, instead of only a local copy. Local copy: practice-pages/leafground/frame.html.
 */
public class NoSuchFrameExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("leafground/frame.html", "https://www.leafground.com/frame.xhtml"));
			System.out.println("Frames on the page: " + driver.findElements(By.tagName("iframe")).size());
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
