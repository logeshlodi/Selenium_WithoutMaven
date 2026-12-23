package waitConceptExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import support.PracticePages;

/**
 * FluentWait: you choose the timeout, how often to check, and which exceptions to ignore while waiting.
 * The first version logged in to a travel demo site that now blocks automated browsers;
 * this uses the local waits page, whose search results load 2 seconds after you type.
 */
public class FluentWaitExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.navigate().to(PracticePages.url("waits.html"));
			driver.findElement(By.id("src")).sendKeys("Ban");

			Wait<WebDriver> wait = new FluentWait<>(driver)
					.withTimeout(Duration.ofSeconds(30))
					.pollingEvery(Duration.ofMillis(500))
					.ignoring(NoSuchElementException.class);

			// A lambda replaces the anonymous "new Function<WebDriver, WebElement>() { ... }" class (Java 8+).
			WebElement firstResult = wait.until(d -> d.findElement(By.xpath("//li[@select-id='results[0]']")));
			System.out.println("First result: " + firstResult.getText());
			firstResult.click();
		} finally {
			driver.quit();
		}
	}
}
