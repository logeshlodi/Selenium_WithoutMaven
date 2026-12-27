package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "Type into a search box and click one of the auto-suggestions."
 * An explicit wait replaces Thread.sleep(5000): it waits only as long as needed.
 *
 * Dec 2026: runs on the live Wikipedia portal (www.wikipedia.org) instead of only a local copy.
 * Google, the site of the first version, shows a bot check to automated browsers, so Wikipedia's
 * search box, which suggests articles while you type, stands in for it. The program now checks
 * that the suggestion it clicked opened that article. Local copy: practice-pages/wikipedia/.
 *
 * Dec 2026 (later): in one CI live run no suggestions appeared within 10 seconds. The page's
 * script may not have been listening yet when the text was typed, or the suggestions request
 * was slow. The program now waits for the page to finish loading before it types, waits up to
 * 20 seconds, and if nothing shows, types the text again once.
 */
public class SearchSuggestionsExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(webDriver -> "complete".equals(((JavascriptExecutor) webDriver).executeScript("return document.readyState")));

			WebElement searchBox = driver.findElement(By.name("search"));
			searchBox.sendKeys("Game of Thrones");

			By suggestionsLocator = By.cssSelector(".suggestions-dropdown .suggestion-title");
			List<WebElement> searchSuggestions;
			try {
				searchSuggestions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(suggestionsLocator));
			} catch (TimeoutException e) {
				// Type again: a new input event makes the page ask for suggestions once more.
				System.out.println("No suggestions yet; typing the text again");
				searchBox.clear();
				searchBox.sendKeys("Game of Thrones");
				searchSuggestions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(suggestionsLocator));
			}
			Check.check(!searchSuggestions.isEmpty(), "the search box shows suggestions while typing");

			String clicked = null;
			for (WebElement suggestion : searchSuggestions) {
				String text = suggestion.getText();
				System.out.println(text);
				if (text.contains("season")) {
					clicked = text;
					suggestion.click();
					break;
				}
			}
			// Another way: click by position, for example the third suggestion: searchSuggestions.get(2).click();
			Check.check(clicked != null, "a suggestion contains 'season'");

			wait.until(ExpectedConditions.titleContains(clicked));
			System.out.println("Page title after picking a suggestion: " + driver.getTitle());
			Check.check(driver.getTitle().contains(clicked), "clicking the suggestion opened '" + clicked + "'");
		} finally {
			driver.quit();
		}
	}
}
