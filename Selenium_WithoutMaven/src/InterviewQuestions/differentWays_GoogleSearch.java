package InterviewQuestions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Interview question: "Name different ways to submit a search."
 * Uses the local search page, because Google shows bot checks to automated browsers.
 * Pass a number 1 to 4 to try one way, for example: ./scripts/run.sh InterviewQuestions.differentWays_GoogleSearch 4
 */
public class differentWays_GoogleSearch {

	public static void main(String[] args) throws AWTException, InterruptedException {
		int method = args.length > 0 ? Integer.parseInt(args[0]) : 1;
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("search.html"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement searchBox = driver.findElement(By.name("q"));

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
				Thread.sleep(1000); // Robot works outside Selenium, so there is no element to wait for.
			}
			System.out.println("Method " + method + " -> " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
