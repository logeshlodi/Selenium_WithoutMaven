package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Picks one of the suggestions an auto-complete field shows while you type.
 *
 * Dec 2026: the public practice page it was written for has changed, so this uses jQuery UI's
 * own live auto-complete demo (jqueryui.com/resources/demos/autocomplete/default.html), the widget
 * that page used, instead of only a local copy. The suggestions appear a moment after typing, so
 * the program waits for them instead of reading the list at once, and checks the field's value.
 * Local copy: practice-pages/jqueryui/autocomplete-default.html.
 */
public class AutoCompleteExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("jqueryui/autocomplete-default.html", "https://jqueryui.com/resources/demos/autocomplete/default.html"));

			WebElement enterOptions = driver.findElement(By.id("tags"));
			enterOptions.sendKeys("s");

			List<WebElement> multipleOptions = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[contains(@class,'ui-autocomplete')]/li")));
			System.out.println("No of Options : " + multipleOptions.size());

			boolean clicked = false;
			for (WebElement suggestion : multipleOptions) {
				String option = suggestion.getText();
				System.out.println(option);
				if (option.equals("Scala")) {
					suggestion.click();
					clicked = true;
					break;
				}
			}
			Check.check(clicked, "'Scala' is one of the suggestions");
			Check.checkEquals("Scala", enterOptions.getDomProperty("value"), "the field holds the clicked suggestion");
		} finally {
			driver.quit();
		}
	}
}
