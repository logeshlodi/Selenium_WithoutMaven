package io.github.logeshlodi.selenium.classic.robot;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Moves and clicks the real mouse with java.awt.Robot (Firefox). Robot works outside the browser,
 * so it can reach things Selenium cannot, like an operating-system pop-up. Needs a visible desktop
 * (CI gives it one with Xvfb).
 *
 * Dec 2026: uses LeafGround's live input page (www.leafground.com/input.xhtml), which replaced the
 * old Edit page, instead of only a local copy; the e-mail field is found from the heading above it.
 * The click point used to be a guess from the window size (window width / 4 + 20); it is now worked
 * out from where the field is on the screen, and the program counts the field's mouse presses to
 * check that Robot's click got there. Local copy: practice-pages/leafground/input.html.
 */
public class RobotMouseClickExample {

	public static void main(String[] args) throws AWTException {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new FirefoxDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("leafground/input.html", "https://www.leafground.com/input.xhtml"));

			WebElement emailField = driver.findElement(By.xpath("//h5[starts-with(normalize-space(),'Type email and Tab')]/following::input[1]"));
			emailField.sendKeys("ENTER");

			// Create object of Robot class
			Robot robot = new Robot();

			// 1. The size of the browser window. Dimension holds a width and a height.
			//    element.getLocation() alone cannot place an operating-system pop-up: the browser's developer tools cannot see it.
			Dimension size = driver.manage().window().getSize();
			System.out.println("Dimension x and y :" + size.getWidth() + " " + size.getHeight());

			// 2. Where the field is on the screen: the page's place on the screen plus the field's place in the page.
			JavascriptExecutor js = (JavascriptExecutor) driver;
			@SuppressWarnings("unchecked")
			List<Number> point = (List<Number>) js.executeScript(
					"const r = arguments[0].getBoundingClientRect();"
							+ "const left = window.mozInnerScreenX !== undefined ? window.mozInnerScreenX"
							+ " : window.screenX + (window.outerWidth - window.innerWidth) / 2;"
							+ "const top = window.mozInnerScreenY !== undefined ? window.mozInnerScreenY"
							+ " : window.screenY + window.outerHeight - window.innerHeight;"
							+ "return [Math.round(left + r.left + r.width / 2), Math.round(top + r.top + r.height / 2)];",
					emailField);
			int screenX = point.get(0).intValue();
			int screenY = point.get(1).intValue();
			// Count real mouse presses on the field, so the program can check that Robot's click got there
			js.executeScript("const f = arguments[0]; f.dataset.mouseDowns = '0';"
					+ "f.addEventListener('mousedown', () => { f.dataset.mouseDowns = String(Number(f.dataset.mouseDowns) + 1); });",
					emailField);

			// 3. Move there and click the left mouse button
			robot.mouseMove(screenX, screenY);
			robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
			robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
			System.out.println("Clicked at " + screenX + ", " + screenY);
			robot.delay(1000);

			// 4. Press Enter, as you would to close a pop-up.
			robot.keyPress(KeyEvent.VK_ENTER);
			// Always release what you press. A key left pressed stays down for the whole computer after the
			// program ends: here a stuck Enter key kept answering other programs' dialogs until it was fixed.
			robot.keyRelease(KeyEvent.VK_ENTER);
			System.out.println("Pressed Enter");
			robot.delay(500);

			Check.check(!"0".equals(emailField.getDomAttribute("data-mouse-downs")), "Robot's click reached the e-mail field at " + screenX + ", " + screenY);
		} finally {
			// Close the main window
			driver.quit();
		}
	}
}
