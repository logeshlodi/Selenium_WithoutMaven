package io.github.logeshlodi.selenium.classic.robot;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Scrolls with the operating system's Page Down and Page Up keys, pressed by java.awt.Robot.
 * Needs a visible desktop (CI gives it one with Xvfb).
 *
 * Dec 2026: runs on the live forms tutorial page it was written for (www.echoecho.com/htmlforms11.htm)
 * instead of only a local long page. The sleeps became Robot's own delay and a wait for
 * window.scrollY, and the program checks that each key scrolled. Local copy: practice-pages/echoecho/.
 */
public class RobotScrollExample {

	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("echoecho/htmlforms11.html", "http://www.echoecho.com/htmlforms11.htm"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_PAGE_DOWN);
			robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
			robot.delay(1000);
			wait.until(webDriver -> scrollY(js) > 0);
			System.out.println("After Page Down: " + scrollY(js));
			Check.check(scrollY(js) > 0, "Page Down scrolled down");

			robot.keyPress(KeyEvent.VK_PAGE_UP);
			robot.keyRelease(KeyEvent.VK_PAGE_UP);
			robot.delay(1000);
			wait.until(webDriver -> scrollY(js) == 0);
			System.out.println("After Page Up: " + scrollY(js));
			Check.check(scrollY(js) == 0, "Page Up scrolled back to the top");
		} finally {
			driver.quit();
		}
	}

	private static long scrollY(JavascriptExecutor js) {
		return Math.round(((Number) js.executeScript("return window.scrollY")).doubleValue());
	}
}
