package io.github.logeshlodi.selenium.classic.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Clicking an element that is on the page but hidden.
 * Selenium 3 threw ElementNotVisibleException; Selenium 4 throws ElementNotInteractableException.
 *
 * Dec 2026: uses a live practice page instead of a local HiddenField.html: on
 * the-internet.herokuapp.com/dynamic_loading/1 the "Hello World!" text is in the page from the
 * start but hidden until you press Start. findElement finds it; click() cannot.
 * Local copy: practice-pages/theinternet/dynamic_loading/1.html.
 */
public class ElementNotVisibleExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("theinternet/dynamic_loading/1.html", "https://the-internet.herokuapp.com/dynamic_loading/1"));
			WebElement hidden = driver.findElement(By.cssSelector("#finish h4"));
			System.out.println("isDisplayed: " + hidden.isDisplayed());
			Check.check(!hidden.isDisplayed(), "the element is in the page but hidden");
			hidden.click();
			throw new AssertionError("Expected ElementNotInteractableException, but nothing was thrown");
		} catch (ElementNotInteractableException e) {
			// Catching it here shows the exception on purpose; in a real test you would fix the cause instead.
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		} finally {
			driver.quit();
		}
	}
}
