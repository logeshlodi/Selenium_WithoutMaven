package io.github.logeshlodi.selenium.classic.waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * FluentWait with a true/false condition.
 *
 * The first version built a Guava Predicate and never used it (wait.until(predicate) was commented out),
 * because Selenium 3.x removed until(Predicate). In Selenium 4 a condition is any
 * Function<WebDriver, Boolean>; the wait ends when it returns true. A lambda is the simplest way to write it.
 *
 * Dec 2026: the blog post with the timer is gone, so this uses the live dynamic loading page 1 of
 * the-internet.herokuapp.com (kept by Sauce Labs for practice): after Start, the hidden
 * "Hello World!" is shown a few seconds later. Local copy: practice-pages/theinternet/dynamic_loading/1.html.
 */
public class FluentWaitPredicateExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/dynamic_loading/1.html", "https://the-internet.herokuapp.com/dynamic_loading/1"));

			// Click Start; a few seconds later the text "Hello World!" shows
			driver.findElement(By.xpath("//div[@id='start']/button[text()='Start']")).click();

			FluentWait<WebDriver> wait = new FluentWait<>(driver)
					.pollingEvery(Duration.ofSeconds(1))
					.withTimeout(Duration.ofSeconds(30))
					.ignoring(NoSuchElementException.class); // keep polling while the element is missing

			Boolean shown = wait.until(webDriver -> {
				String text = webDriver.findElement(By.cssSelector("#finish h4")).getText();
				System.out.println("Value is >>> '" + text + "'");
				return text.equals("Hello World!");
			});
			System.out.println("Condition met: " + shown);
			Check.check(shown, "the condition became true");
		} finally {
			driver.quit();
		}
	}
}
