package InterviewQuestions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Interview question asked in a company interview: "Click a link that opens a new window,
 * work in the new window, close it and return to the first one."
 *
 * The original version used a retailer's corporate site, which has since changed.
 * The local practice-pages/windows.html has the same "Shop Now" and "Replacement Parts" links.
 */
public class UST_AutomationQuestion {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.navigate().to(PracticePages.url("windows.html"));
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

			// To find parent window using getWindowHandle()
			String parentWindow = driver.getWindowHandle();
			System.out.println("Parent Window ID : " + parentWindow);

			driver.findElement(By.xpath("//*[text()='Shop Now']")).click();

			// To find all windows using getWindowHandles()
			Set<String> allWindows = driver.getWindowHandles();
			System.out.println("No of Windows Opened: " + allWindows.size());
			System.out.println("All Opened Windows : " + allWindows);
			System.out.println("Parent URL: " + driver.getCurrentUrl());

			// Pick the handle that is not the parent. Relying on list.get(1) works too,
			// but the order of a Set is not guaranteed, so this is safer.
			List<String> list = new ArrayList<>(allWindows);
			list.remove(parentWindow);
			driver.switchTo().window(list.get(0));
			System.out.println("Current URL: " + driver.getCurrentUrl());

			WebElement replacementParts = driver.findElement(By.xpath("//*[text()='Replacement Parts']"));
			replacementParts.click();
			System.out.println(driver.findElement(By.id("picked")).getText());

			driver.close();

			// Switch to Parent window after closing the child window
			driver.switchTo().window(parentWindow);
			System.out.println("Back on: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
