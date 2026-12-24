package InterviewQuestions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * Interview question: "Print the URLs of the search results."
 * Uses the local search page, because Google shows bot checks to automated browsers.
 */
public class SearchResultLinks {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("search.html"));
			driver.manage().window().maximize();

			driver.findElement(By.name("q")).sendKeys("12 Angry men" + Keys.ENTER);

			// Wait for the results instead of a fixed Thread.sleep.
			List<WebElement> mainLinks = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#search h3 + div cite")));

			// To print every link on the page instead: driver.findElements(By.tagName("a")) and getAttribute("href").
			for (WebElement link : mainLinks) {
				System.out.println(link.getText());
			}
		} finally {
			driver.quit();
		}
	}
}
