package InterviewQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Interview question: "How do you highlight an element?" Answer: change its style with JavaScript.
 * Uses the local search page, because Google shows bot checks to automated browsers.
 */
public class HighLight {

	public static void main(String[] args) throws InterruptedException {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("search.html"));

			WebElement button = driver.findElement(By.name("btnK"));

			// Blink the button a few times. Thread.sleep is fine here: it is for the human watching, not for syncing.
			for (int i = 0; i <= 10; i++) {
				driver.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", button);
				Thread.sleep(250);
				driver.executeScript("arguments[0].setAttribute('style','background: red');", button);
				Thread.sleep(250);
			}
		} finally {
			driver.quit();
		}
	}
}
