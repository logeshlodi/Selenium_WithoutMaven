package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Interview question asked in a company interview: "Click a link that opens a new window,
 * work in the new window, close it and return to the first one."
 *
 * Dec 2026: runs on the live the-internet.herokuapp.com/windows page (kept by Sauce Labs for
 * practice) instead of only a local copy. The retailer's corporate site of the first version has
 * changed and is not a practice site. "Click Here" opens the new window; the program reads its
 * heading, closes it and checks that only the first window is left. Local copy:
 * practice-pages/theinternet/windows.html.
 */
public class SwitchToNewWindowExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.navigate().to(PracticePages.page("theinternet/windows.html", "https://the-internet.herokuapp.com/windows"));
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

			// To find parent window using getWindowHandle()
			String parentWindow = driver.getWindowHandle();
			String parentTitle = driver.getTitle();
			System.out.println("Parent Window ID : " + parentWindow);

			driver.findElement(By.linkText("Click Here")).click();
			new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.numberOfWindowsToBe(2));

			// To find all windows using getWindowHandles()
			Set<String> allWindows = driver.getWindowHandles();
			System.out.println("No of Windows Opened: " + allWindows.size());
			System.out.println("All Opened Windows : " + allWindows);
			System.out.println("Parent URL: " + driver.getCurrentUrl());

			// Pick the handle that is not the parent. Relying on list.get(1) works too,
			// but the order of a Set is not guaranteed, so this is safer.
			List<String> windowList = new ArrayList<>(allWindows);
			windowList.remove(parentWindow);
			driver.switchTo().window(windowList.get(0));
			System.out.println("Current URL: " + driver.getCurrentUrl());

			String heading = driver.findElement(By.tagName("h3")).getText();
			System.out.println("New window says: " + heading);
			Check.checkEquals("New Window", heading, "the driver works in the new window");

			driver.close();

			// Switch to Parent window after closing the child window
			driver.switchTo().window(parentWindow);
			System.out.println("Back on: " + driver.getTitle());
			Check.checkEquals(parentTitle, driver.getTitle(), "back in the parent window");
			Check.checkEquals(1, driver.getWindowHandles().size(), "only the parent window is left");
		} finally {
			driver.quit();
		}
	}
}
