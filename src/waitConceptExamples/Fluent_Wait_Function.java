package waitConceptExamples;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import support.PracticePages;

/**
 * FluentWait with a Function that returns an element (or null to keep waiting).
 * The written-out Function class is kept on purpose, so you can see what a lambda replaces.
 *
 * Fixed: it polled every 30 seconds with a 30 second timeout, so it only checked once.
 */
public class Fluent_Wait_Function {

	public static void main(String[] args) {
		// Start browser
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			// Local practice page (the first version used a blog post with the same timer).
			driver.get(PracticePages.url("waits.html"));

			// Click on timer so clock will start; after 5 seconds the text changes to WebDriver
			driver.findElement(By.xpath("//button[text()='Click me to start timer']")).click();

			FluentWait<WebDriver> wait = new FluentWait<>(driver);
			// Check every second
			wait.pollingEvery(Duration.ofSeconds(1));
			// Give up after 30 seconds
			wait.withTimeout(Duration.ofSeconds(30));
			wait.ignoring(NoSuchElementException.class);

			// The Function takes the driver and returns the element when ready, or null to keep waiting.
			WebElement element = wait.until(new Function<WebDriver, WebElement>() {
				@Override
				public WebElement apply(WebDriver d) {
					WebElement ele = d.findElement(By.id("demo"));
					String text = ele.getText();
					System.out.println("Value is >>> " + text);
					return text.equalsIgnoreCase("WebDriver") ? ele : null;
				}
			});

			System.out.println("Final visible status is >>>>> " + element.isDisplayed());
		} finally {
			driver.quit();
		}
	}
}
