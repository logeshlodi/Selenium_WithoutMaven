package io.github.logeshlodi.selenium.classic.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Using the driver after quit() throws NoSuchSessionException: the browser session is gone.
 *
 * Dec 2026: opens the live Wikipedia portal (www.wikipedia.org) instead of a local copy of
 * Google's page. Local copy: practice-pages/wikipedia/index.html.
 */
public class NoSuchSessionExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
			driver.quit();
			driver.findElement(By.name("search"));
			throw new AssertionError("Expected NoSuchSessionException, but nothing was thrown");
		} catch (NoSuchSessionException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
