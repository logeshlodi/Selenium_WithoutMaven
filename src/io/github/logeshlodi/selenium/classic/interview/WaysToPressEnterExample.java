package io.github.logeshlodi.selenium.classic.interview;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question: "Name different ways to submit a search."
 * With no argument it tries all four ways; pass a number 1 to 4 to try one, for example:
 *   ./scripts/run.sh io.github.logeshlodi.selenium.classic.interview.WaysToPressEnterExample 4
 * Way 4 uses the Robot class, which presses a real key: it needs a visible desktop (CI gives it one with Xvfb).
 *
 * Dec 2026: searches the live Wikipedia portal (www.wikipedia.org) instead of a local copy of
 * Google's page (Google shows bot checks to automated browsers). Wikipedia's box is named "search".
 * Each way now checks that the "Theni" article opened. Local copy: practice-pages/wikipedia/.
 */
public class WaysToPressEnterExample {

	public static void main(String[] args) throws AWTException {
		List<Integer> methods = args.length > 0 ? List.of(Integer.parseInt(args[0])) : List.of(1, 2, 3, 4);
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			for (int method : methods) {
				driver.get(PracticePages.page("wikipedia/index.html", "https://www.wikipedia.org/"));
				WebElement searchBox = driver.findElement(By.name("search"));

				switch (method) {
				case 1: // Method 1: send the Enter key with the text (most common)
					searchBox.sendKeys("Theni" + Keys.ENTER);
					break;
				case 2: // Method 2: a newline character works like Enter
					searchBox.sendKeys("Theni\n");
					break;
				case 3: // Method 3: submit() submits the form that contains the element
					searchBox.sendKeys("Theni");
					searchBox.submit();
					break;
				default: // Method 4: the Robot class presses a real key on the operating system (needs a visible desktop)
					searchBox.sendKeys("Theni");
					Robot robot = new Robot();
					robot.keyPress(KeyEvent.VK_ENTER);
					robot.keyRelease(KeyEvent.VK_ENTER);
				}
				new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.titleContains("Theni"));
				System.out.println("Method " + method + " -> " + driver.getTitle());
				Check.check(driver.getTitle().contains("Theni"), "method " + method + " submitted the search");
			}
		} finally {
			driver.quit();
		}
	}
}
