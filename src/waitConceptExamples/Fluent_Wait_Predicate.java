package waitConceptExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import support.PracticePages;

/**
 * FluentWait with a true/false condition.
 *
 * The first version built a Guava Predicate and never used it (wait.until(predicate) was commented out),
 * because Selenium 3.x removed until(Predicate). In Selenium 4 a condition is any
 * Function<WebDriver, Boolean>; the wait ends when it returns true. A lambda is the simplest way to write it.
 */
public class Fluent_Wait_Predicate {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("waits.html"));

			// Click on timer so clock will start; after 5 seconds the text changes to WebDriver
			driver.findElement(By.xpath("//button[text()='Click me to start timer']")).click();

			FluentWait<WebDriver> wait = new FluentWait<>(driver)
					.pollingEvery(Duration.ofSeconds(1))
					.withTimeout(Duration.ofSeconds(30))
					.ignoring(NoSuchElementException.class); // make sure that this exception is ignored

			Boolean ready = wait.until(d -> {
				String text = d.findElement(By.id("demo")).getText();
				System.out.println("Value is >>> " + text);
				return text.equalsIgnoreCase("WebDriver");
			});
			System.out.println("Condition met: " + ready);
		} finally {
			driver.quit();
		}
	}
}
