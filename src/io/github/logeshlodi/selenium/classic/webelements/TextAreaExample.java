package io.github.logeshlodi.selenium.classic.webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * A text area: type several lines, add to the end, read what it holds, and empty it with the
 * keyboard. Compare {@link TextFieldExample} (one-line fields).
 *
 * <p>What it teaches: a text area's text is its {@code value} property, not its {@code getText()}
 * (that is the text it had when the page loaded); {@code Keys.ENTER} starts a new line instead of
 * sending the form; {@code clear()} and {@code Keys.chord(Keys.CONTROL, "a")} then
 * {@code Keys.DELETE} are two ways to empty it.
 *
 * <p>Dec 2026 (control coverage): new program, for a control no classic program had. It uses the
 * text area of Selenium's own practice form, {@code www.selenium.dev/selenium/web/web-form.html}
 * (the default), or its local copy {@code practice-pages/seleniumdev/web-form.html}
 * ({@code -Dpages=local}), which got the same {@code my-textarea} field.
 */
public class TextAreaExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("seleniumdev/web-form.html", "https://www.selenium.dev/selenium/web/web-form.html"));
			WebElement area = driver.findElement(By.name("my-textarea"));
			Check.checkEquals("textarea", area.getTagName(), "my-textarea is a text area");
			System.out.println("Visible rows: " + area.getDomAttribute("rows"));

			// Several lines: Keys.ENTER is a new line inside a text area
			area.clear();
			area.sendKeys("First line", Keys.ENTER, "Second line");
			Check.checkEquals("First line\nSecond line", area.getDomProperty("value"), "two lines typed");

			// Add to the end: sendKeys types where the cursor is, which is the end after typing
			area.sendKeys(" - and more");
			Check.check(area.getDomProperty("value").endsWith("Second line - and more"), "text added at the end");

			// getText() is the text in the HTML, not what was typed
			System.out.println("getText(): '" + area.getText() + "', value: '" + area.getDomProperty("value") + "'");

			// Empty it with the keyboard: select all, then delete
			area.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
			Check.checkEquals("", area.getDomProperty("value"), "Control+A then Delete emptied it");

			// And with clear()
			area.sendKeys("Typed again");
			area.clear();
			Check.checkEquals("", area.getDomProperty("value"), "clear() emptied it");
		} finally {
			driver.quit();
		}
	}
}
