package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "Type into a text box without sendKeys."
 * Answer: set the value with JavaScript (or press keys with the Robot class).
 * Note: setting .value skips key events, so pages that react to typing may not notice. Prefer sendKeys in real tests.
 *
 * Dec 2026: fills the search box of the live Wikipedia portal (www.wikipedia.org) instead of a
 * local copy of Google's page (Google shows bot checks to automated browsers), and checks the
 * value. Local copy: practice-pages/wikipedia/index.html.
 */
public class InputWithoutSendKeysExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement searchBox = driver.findElement(By.name("search"));
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			// Alternative without a WebElement: document.getElementsByName('search')[0].value='Theni'
			executor.executeScript("arguments[0].value='Theni'", searchBox);

			System.out.println("Box now holds: " + searchBox.getDomProperty("value"));
			Check.checkEquals("Theni", searchBox.getDomProperty("value"), "JavaScript filled the box");
		} finally {
			driver.quit();
		}
	}
}
