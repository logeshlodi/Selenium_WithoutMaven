package io.github.logeshlodi.selenium.classic.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Clearing a read-only text box throws InvalidElementStateException.
 *
 * Dec 2026: uses the "Readonly input" of the web form the Selenium project keeps for practice
 * (www.selenium.dev/selenium/web/web-form.html), live, instead of a local HiddenField.html.
 * Local copy: practice-pages/seleniumdev/web-form.html.
 */
public class InvalidElementStateExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("seleniumdev/web-form.html", "https://www.selenium.dev/selenium/web/web-form.html"));
			WebElement readOnly = driver.findElement(By.name("my-readonly"));
			System.out.println("readOnly: " + readOnly.getDomProperty("readOnly"));
			Check.checkEquals("true", readOnly.getDomProperty("readOnly"), "the field is read-only");
			readOnly.clear();
			throw new AssertionError("Expected InvalidElementStateException, but nothing was thrown");
		} catch (InvalidElementStateException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
