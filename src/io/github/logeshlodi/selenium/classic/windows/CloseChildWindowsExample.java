package io.github.logeshlodi.selenium.classic.windows;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Closes every pop-up window and returns to the main one, using an Iterator over the window handles.
 *
 * Dec 2026: the job site of the first version no longer opens advert pop-ups, so this uses the live
 * windows page of the-internet.herokuapp.com (kept by Sauce Labs for practice): clicking
 * "Click Here" twice opens two new windows. The program checks that it closed both.
 * Local copy: practice-pages/theinternet/windows.html.
 */
public class CloseChildWindowsExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/windows.html", "https://the-internet.herokuapp.com/windows"));

			// It will return the parent window name as a String
			String parent = driver.getWindowHandle();
			System.out.println("Parent Window : " + parent);

			// Two pop-ups, like the adverts the first version closed
			driver.findElement(By.linkText("Click Here")).click();
			driver.switchTo().window(parent); // the new window may take the focus; click again in the first one
			driver.findElement(By.linkText("Click Here")).click();
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.numberOfWindowsToBe(3));

			// This will return the handles of every window opened by WebDriver
			Set<String> windowHandles = driver.getWindowHandles();

			// Now we will iterate using Iterator
			Iterator<String> handleIterator = windowHandles.iterator();
			int closed = 0;
			while (handleIterator.hasNext()) {
				String childWindow = handleIterator.next();
				System.out.println("Window in Iterator : " + childWindow);
				// Close every window that is not the parent
				if (!parent.equals(childWindow)) {
					System.out.println("Closing: " + driver.switchTo().window(childWindow).getTitle());
					driver.close();
					closed++;
				}
			}

			// All pop-ups closed: back to the parent window
			driver.switchTo().window(parent);
			System.out.println("Switch to Parent Window : " + parent);
			Check.checkEquals(2, closed, "the loop closed the two pop-ups");
			Check.checkEquals(Set.of(parent), driver.getWindowHandles(), "only the parent window is left");
		} finally {
			driver.quit();
		}
	}
}
