package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Text boxes: type, append, read, clear, and whether one is enabled.
 *
 * Dec 2026: LeafGround replaced its old Edit page with www.leafground.com/input.xhtml, which has
 * the same tasks; this now uses that live page instead of only a local copy. Its ids are made up by
 * the page's framework, so each field is found from the heading above it. The program checks every
 * step. Local copy: practice-pages/leafground/input.html.
 */
public class TextFieldExample {

	/** The first field after the h5 heading that starts with the given words. */
	static By fieldAfter(String heading) {
		return By.xpath("//h5[starts-with(normalize-space(),'" + heading + "')]/following::input[1]");
	}

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("leafground/input.html", "https://www.leafground.com/input.xhtml"));

			// Type an e-mail and press Tab: the focus moves to the next field
			WebElement email = driver.findElement(fieldAfter("Type email and Tab"));
			email.sendKeys("learner@example.com" + Keys.TAB);
			Check.checkEquals("learner@example.com", email.getDomProperty("value"), "the e-mail was typed");
			Check.check(!email.equals(driver.switchTo().activeElement()), "Tab moved the focus to the next element");

			// Append to the text that is there
			WebElement appendText = driver.findElement(fieldAfter("Append Country to this City"));
			appendText.sendKeys(" India" + Keys.TAB);
			Check.checkEquals("Chennai India", appendText.getDomProperty("value"), "the country was appended");

			// Read the text in a box: the value property, not getText()
			WebElement retrieveTextField = driver.findElement(fieldAfter("Retrieve the typed text"));
			System.out.println("Get the Text in Textbox : " + retrieveTextField.getDomProperty("value"));
			Check.checkEquals("My learning is superb so far.", retrieveTextField.getDomProperty("value"), "the default text");

			WebElement clearTextField = driver.findElement(fieldAfter("Clear the typed text"));
			clearTextField.clear();
			Check.checkEquals("", clearTextField.getDomProperty("value"), "the field was cleared");

			WebElement disabledTextField = driver.findElement(fieldAfter("Verify if text box is disabled"));
			System.out.println("Text Disable is : " + disabledTextField.isEnabled());
			Check.check(!disabledTextField.isEnabled(), "the field after 'Verify if text box is disabled' is disabled");
		} finally {
			driver.quit();
		}
	}
}
