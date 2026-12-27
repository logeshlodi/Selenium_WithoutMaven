package io.github.logeshlodi.selenium.classic.interview;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "How do you highlight an element?" Answer: change its style with JavaScript.
 *
 * Dec 2026: flashes the search button of the live Wikipedia portal (www.wikipedia.org) instead of a
 * local copy of Google's page (Google shows bot checks to automated browsers, and its "btnK" button
 * is gone). Checks the style the script left. Local copy: practice-pages/wikipedia/index.html.
 */
public class HighlightElementExample {

	public static void main(String[] args) throws InterruptedException {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));

			WebElement button = driver.findElement(By.cssSelector("#search-form button[type='submit']"));

			// Blink the button a few times. Thread.sleep is fine here: it is for the human watching, not for syncing.
			for (int i = 0; i <= 10; i++) {
				driver.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", button);
				Thread.sleep(250);
				driver.executeScript("arguments[0].setAttribute('style','background: red');", button);
				Thread.sleep(250);
			}
			Check.checkEquals("background: red", button.getDomAttribute("style"), "the button's style after flashing");
		} finally {
			driver.quit();
		}
	}
}
