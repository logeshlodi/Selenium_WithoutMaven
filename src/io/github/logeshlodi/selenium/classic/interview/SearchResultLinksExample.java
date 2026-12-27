package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "Print the URLs of the search results."
 *
 * Dec 2026: searches the live Wikipedia portal (www.wikipedia.org) and reads Wikipedia's result
 * list, instead of a local copy of Google's results (Google shows bot checks to automated
 * browsers). "12 Angry Men jury" matches no article title exactly, so Wikipedia shows a list of
 * results. Local copy: practice-pages/wikipedia/.
 */
public class SearchResultLinksExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
			driver.manage().window().maximize();

			driver.findElement(By.name("search")).sendKeys("12 Angry Men jury" + Keys.ENTER);

			// Wait for the results instead of a fixed Thread.sleep.
			new WebDriverWait(driver, Duration.ofSeconds(15))
					.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("ul.mw-search-results")));

			// To print every link on the page instead: driver.findElements(By.tagName("a")) and getDomAttribute("href").
			List<WebElement> mainLinks = driver.findElements(By.cssSelector("ul.mw-search-results .mw-search-result-heading a"));
			for (WebElement link : mainLinks) {
				System.out.println(link.getText() + " -> " + link.getDomAttribute("href"));
			}
			Check.check(!mainLinks.isEmpty(), "the results page lists result links (" + mainLinks.size() + ")");
			Check.check(mainLinks.stream().allMatch(link -> link.getDomAttribute("href") != null), "every result link has an address");
		} finally {
			driver.quit();
		}
	}
}
