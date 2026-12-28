package io.github.logeshlodi.selenium.classic.waits;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * An element that is there on some loads and not on others: check for it with
 * {@code findElements(...).isEmpty()}, which returns an empty list, instead of {@code findElement},
 * which throws {@code NoSuchElementException} after the implicit wait. Compare
 * {@link ExplicitWaitInvisibilityOfExample} (an element that goes away while you watch).
 *
 * <p>Reloads the page ten times and counts how often the "Gallery" menu item was there. Checks
 * that the four other items are there every time, and that {@code findElements} never waited:
 * with no implicit wait set it answers at once.
 *
 * <p>Dec 2026 (control coverage): new program. It uses
 * {@code the-internet.herokuapp.com/disappearing_elements} (the default), whose
 * menu shows "Gallery" on about half of the loads, or its local copy
 * {@code practice-pages/theinternet/disappearing_elements.html} ({@code -Dpages=local}), which does the same.
 */
public class DisappearingElementsExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("theinternet/disappearing_elements.html", "https://the-internet.herokuapp.com/disappearing_elements"));
			int withGallery = 0;
			for (int load = 1; load <= 10; load++) {
				long started = System.nanoTime();
				List<WebElement> gallery = driver.findElements(By.linkText("Gallery"));
				long millis = (System.nanoTime() - started) / 1_000_000;
				List<String> menu = driver.findElements(By.cssSelector("ul li a")).stream().map(WebElement::getText).toList();
				System.out.println("Load " + load + ": " + menu + (gallery.isEmpty() ? " (no Gallery)" : "") + ", findElements took " + millis + " ms");
				Check.check(menu.containsAll(List.of("Home", "About", "Contact Us", "Portfolio")), "the four fixed items are there on load " + load);
				Check.check(millis < 5_000, "findElements answered without waiting for the missing item");
				if (!gallery.isEmpty()) {
					withGallery++;
				}
				driver.navigate().refresh();
			}
			System.out.println("Gallery was there on " + withGallery + " of 10 loads");
		} finally {
			driver.quit();
		}
	}
}
