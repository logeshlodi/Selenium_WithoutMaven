package io.github.logeshlodi.selenium.classic.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Looking for an element with a wrong locator (name "qb", which no element has) throws NoSuchElementException.
 * findElements, by contrast, returns an empty list.
 *
 * Dec 2026: opens the live Wikipedia portal (www.wikipedia.org) instead of a local copy of
 * Google's page (Google shows bot checks to automated browsers). Local copy: practice-pages/wikipedia/.
 */
public class NoSuchElementExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
			Check.checkEquals(0, driver.findElements(By.name("qb")).size(), "findElements returns an empty list");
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
