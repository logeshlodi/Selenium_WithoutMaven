package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "Is this link underlined before and after you hover over it?"
 * getCssValue reads the computed style.
 *
 * Dec 2026: uses the "தமிழ்" (Tamil) link in the language list of the live Wikipedia portal
 * (www.wikipedia.org), instead of a local copy of Google's page (Google shows bot checks). The list
 * is folded away on narrow windows, so the program opens it first when needed. A fundraising
 * banner may lie over the link in December; the program hides whatever covers the link, because a
 * banner is not what it tests. It now checks both answers. Local copy: practice-pages/wikipedia/.
 */
public class TextUnderlinedExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
			JavascriptExecutor js = (JavascriptExecutor) driver;

			WebElement tamil = driver.findElement(By.xpath("//a[@lang='ta' and contains(text(),'தமிழ்')]"));
			if (!tamil.isDisplayed()) {
				driver.findElement(By.id("js-lang-list-button")).click();
				new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(tamil));
			}

			// Move the mouse away first, so "before" really is without hovering
			new Actions(driver).moveToElement(driver.findElement(By.tagName("h1"))).perform();
			String textStyle = tamil.getCssValue("text-decoration");
			System.out.println("Before hover: " + textStyle);

			// Put the link in the middle of the window, and hide anything that lies over it
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", tamil);
			Object hidden = js.executeScript(
					"const a = arguments[0], r = a.getBoundingClientRect();"
							+ "const e = document.elementFromPoint(r.left + r.width / 2, r.top + r.height / 2);"
							+ "if (!e || e === a || a.contains(e)) { return null; }"
							+ "let top = e;"
							+ "while (top.parentElement && top.parentElement !== document.body"
							+ "    && !['fixed', 'absolute'].includes(getComputedStyle(top).position)) { top = top.parentElement; }"
							+ "top.style.display = 'none';"
							+ "return top.tagName + (top.id ? '#' + top.id : '');",
					tamil);
			if (hidden != null) {
				System.out.println("Hid what lay over the link: " + hidden);
			}

			new Actions(driver).moveToElement(tamil).perform();
			String textStyleAfterHovering;
			try {
				// The browser applies the :hover style a moment after the mouse arrives
				textStyleAfterHovering = new WebDriverWait(driver, Duration.ofSeconds(5))
						.until(webDriver -> tamil.getCssValue("text-decoration").contains("underline") ? tamil.getCssValue("text-decoration") : null);
			} catch (TimeoutException notYet) {
				textStyleAfterHovering = tamil.getCssValue("text-decoration");
			}
			System.out.println("After hover: " + textStyleAfterHovering);

			Check.check(!textStyle.contains("underline"), "the link is not underlined before hovering");
			Check.check(textStyleAfterHovering.contains("underline"), "the link is underlined while the mouse is over it");
		} finally {
			driver.quit();
		}
	}
}
