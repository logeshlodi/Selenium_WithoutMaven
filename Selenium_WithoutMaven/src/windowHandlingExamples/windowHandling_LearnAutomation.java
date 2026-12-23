package windowHandlingExamples;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * Closes every pop-up window and returns to the main one, using an Iterator over the window handles.
 * The first version relied on a job site that used to open advert pop-ups on load; it no longer does,
 * so the local practice-pages/windows.html opens two pop-ups when you click a button.
 */
public class windowHandling_LearnAutomation {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("windows.html"));

			// It will return the parent window name as a String
			String parent = driver.getWindowHandle();
			System.out.println("Parent Window : " + parent);

			driver.findElement(By.id("openPopups")).click();
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.getWindowHandles().size() == 3);

			// This will return the handles of every window opened by WebDriver
			Set<String> handles = driver.getWindowHandles();

			// Now we will iterate using Iterator
			Iterator<String> iterator = handles.iterator();
			while (iterator.hasNext()) {
				String childWindow = iterator.next();
				System.out.println("Window in Iterator : " + childWindow);
				// Close every window that is not the parent
				if (!parent.equals(childWindow)) {
					System.out.println("Closing: " + driver.switchTo().window(childWindow).getCurrentUrl());
					driver.close();
				}
			}

			// once all pop-ups are closed, switch to parent window
			driver.switchTo().window(parent);
			System.out.println("Switched to Parent Window : " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
