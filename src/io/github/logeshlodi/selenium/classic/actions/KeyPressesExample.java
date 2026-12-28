package io.github.logeshlodi.selenium.classic.actions;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * The keyboard: single special keys ({@code Keys.TAB}, {@code Keys.ESCAPE}...), a letter, a
 * shortcut with {@code Keys.chord}, and a held key with {@code Actions.keyDown}/{@code keyUp}.
 * Compare {@code interview.WaysToPressEnterExample} and
 * {@link KeyDownMultiSelectExample} (Control held while clicking).
 *
 * <p>Checks the key the page reports for each press ("You entered: ESCAPE") and the text left in
 * the field after a select-all shortcut and a held Shift.
 *
 * <p>Dec 2026 (control coverage): new program. It uses
 * {@code the-internet.herokuapp.com/key_presses} (the default), which names the last
 * key pressed, or its local copy {@code practice-pages/theinternet/key_presses.html} ({@code -Dpages=local}).
 */
public class KeyPressesExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("theinternet/key_presses.html", "https://the-internet.herokuapp.com/key_presses"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement field = driver.findElement(By.id("target"));
			By result = By.id("result");

			// One key at a time; the page names it the way Selenium's Keys enum does
			Map<CharSequence, String> keys = Map.of(
					Keys.ESCAPE, "ESCAPE",
					Keys.SPACE, "SPACE",
					Keys.ARROW_LEFT, "LEFT",
					Keys.BACK_SPACE, "BACK_SPACE",
					"q", "Q");
			for (Map.Entry<CharSequence, String> key : keys.entrySet()) {
				field.sendKeys(key.getKey());
				wait.until(ExpectedConditions.textToBe(result, "You entered: " + key.getValue()));
				Check.checkEquals("You entered: " + key.getValue(), driver.findElement(result).getText(), "pressed " + key.getValue());
			}

			// A shortcut: Keys.chord presses Control and A together (select all), then typing replaces the text
			field.clear();
			field.sendKeys("some old text");
			field.sendKeys(Keys.chord(Keys.CONTROL, "a"), "new");
			Check.checkEquals("new", field.getDomProperty("value"), "Control+A, then typing, replaced the text");

			// Hold a key down for several presses: Shift makes capitals
			new Actions(driver).click(field).keyDown(Keys.SHIFT).sendKeys("abc").keyUp(Keys.SHIFT).sendKeys("d").perform();
			Check.checkEquals("newABCd", field.getDomProperty("value"), "Shift held for abc, released for d");
		} finally {
			driver.quit();
		}
	}
}
