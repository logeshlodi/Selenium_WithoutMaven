package InterviewQuestions;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import support.PracticePages;

/**
 * Interview question: "Type into a box without using findElement."
 * Method 1: switchTo().activeElement() returns the element that has focus.
 * Method 2: PageFactory finds the field for you; with no @FindBy, it uses the field name (q) as id or name.
 */
public class activeElementExamples {

	// Method 2 below fills this in. @FindBy makes the locator explicit; without it PageFactory looks for id or name "q".
	@FindBy(name = "q")
	static WebElement q;

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			// Method 1: the search box has autofocus, so it is the active element.
			driver.get(PracticePages.url("search.html"));
			driver.switchTo().activeElement().sendKeys("Theni" + Keys.ENTER);
			System.out.println("Method 1 title: " + driver.getTitle());

			// Method 2
			driver.get(PracticePages.url("search.html"));
			PageFactory.initElements(driver, activeElementExamples.class);
			q.sendKeys("Theni" + Keys.ENTER);
			System.out.println("Method 2 title: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
