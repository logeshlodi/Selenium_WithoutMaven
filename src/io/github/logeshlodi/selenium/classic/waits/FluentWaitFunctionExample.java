package io.github.logeshlodi.selenium.classic.waits;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * FluentWait with a Function that returns an element (or null to keep waiting).
 * The written-out Function class is kept on purpose, so you can see what a lambda replaces.
 *
 * Fixed: it polled every 30 seconds with a 30 second timeout, so it only checked once.
 * Dec 2026: the blog post with the timer is gone, so this uses the live dynamic loading page 1 of
 * the-internet.herokuapp.com (kept by Sauce Labs for practice): after Start, the hidden
 * "Hello World!" is shown a few seconds later. Local copy: practice-pages/theinternet/dynamic_loading/1.html.
 */
public class FluentWaitFunctionExample {

	public static void main(String[] args) {
		// Start browser
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/dynamic_loading/1.html", "https://the-internet.herokuapp.com/dynamic_loading/1"));

			// Click Start; a few seconds later the text "Hello World!" shows
			driver.findElement(By.xpath("//div[@id='start']/button[text()='Start']")).click();

			FluentWait<WebDriver> wait = new FluentWait<>(driver);
			// Check every second
			wait.pollingEvery(Duration.ofSeconds(1));
			// Give up after 30 seconds
			wait.withTimeout(Duration.ofSeconds(30));
			wait.ignoring(NoSuchElementException.class);

			// The Function takes the driver and returns the element when ready, or null to keep waiting.
			WebElement shownHello = wait.until(new Function<WebDriver, WebElement>() {
				@Override
				public WebElement apply(WebDriver webDriver) {
					WebElement helloText = webDriver.findElement(By.cssSelector("#finish h4"));
					// getText() is empty while the element is hidden
					String text = helloText.getText();
					System.out.println("Value is >>> '" + text + "'");
					return text.equals("Hello World!") ? helloText : null;
				}
			});

			System.out.println("Final visible status is >>>>> " + shownHello.isDisplayed());
			Check.check(shownHello.isDisplayed(), "the wait returned the element once it showed 'Hello World!'");
		} finally {
			driver.quit();
		}
	}
}
