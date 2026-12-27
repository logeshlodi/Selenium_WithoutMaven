package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "Type into a box without using findElement."
 * Method 1: switchTo().activeElement() returns the element that has focus.
 * Method 2: PageFactory finds the field for you; with no @FindBy, it uses the field name as id or name.
 *
 * Dec 2026: types into the search box of the live Wikipedia portal (www.wikipedia.org), which has
 * autofocus like Google's, instead of a local copy of Google's page (Google shows bot checks to
 * automated browsers). Wikipedia's box is named "search", not "q". Each method now checks that the
 * search opened the "Theni" article. Local copy: practice-pages/wikipedia/.
 */
public class ActiveElementExample {

	// Method 2 below fills this in. @FindBy makes the locator explicit; without it PageFactory looks for id or name "search".
	@FindBy(name = "search")
	static WebElement search;

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			String start = PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/");

			// Method 1: the search box has autofocus, so it is the active element.
			driver.get(start);
			driver.switchTo().activeElement().sendKeys("Theni" + Keys.ENTER);
			wait.until(ExpectedConditions.titleContains("Theni"));
			System.out.println("Method 1 title: " + driver.getTitle());
			Check.check(driver.getTitle().contains("Theni"), "method 1 (activeElement) searched for Theni");

			// Method 2
			driver.get(start);
			PageFactory.initElements(driver, ActiveElementExample.class);
			search.sendKeys("Theni" + Keys.ENTER);
			wait.until(ExpectedConditions.titleContains("Theni"));
			System.out.println("Method 2 title: " + driver.getTitle());
			Check.check(driver.getTitle().contains("Theni"), "method 2 (PageFactory) searched for Theni");
		} finally {
			driver.quit();
		}
	}
}
