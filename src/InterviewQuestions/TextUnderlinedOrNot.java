package InterviewQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import support.PracticePages;

/**
 * Interview question: "Is this link underlined before and after you hover over it?"
 * getCssValue reads the computed style. Uses the local search page (Google shows bot checks).
 */
public class TextUnderlinedOrNot {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.url("search.html"));

			WebElement tamil = driver.findElement(By.xpath("//a[contains(text(),'தமிழ்')]"));
			String textStyle = tamil.getCssValue("text-decoration");
			System.out.println("Before hover: " + textStyle);

			new Actions(driver).moveToElement(tamil).perform();

			String textStyleAfterHovering = tamil.getCssValue("text-decoration");
			System.out.println("After hover: " + textStyleAfterHovering);
		} finally {
			driver.quit();
		}
	}
}
