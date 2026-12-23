package InterviewQuestions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * Interview question: "Type into a search box and click one of the auto-suggestions."
 *
 * Google shows bot checks to automated browsers, so this uses the local
 * practice-pages/search.html, which has the same name="q" box and a role="listbox" list.
 * An explicit wait replaces Thread.sleep(5000): it waits only as long as needed.
 */
public class GetGoogleSuggestions {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("search.html"));

			WebElement searchBox = driver.findElement(By.name("q"));
			searchBox.sendKeys("Game of Thrones");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			List<WebElement> searchSuggestions = wait.until(
					ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("ul[role='listbox'] li")));

			for (WebElement suggestion : searchSuggestions) {
				String text = suggestion.getText();
				System.out.println(text);
				if (text.contains("cast")) {
					suggestion.click();
					break;
				}
			}
			System.out.println("Page title after picking a suggestion: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
