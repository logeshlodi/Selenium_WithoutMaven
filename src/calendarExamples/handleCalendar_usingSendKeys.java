package calendarExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Types a date and time straight into a browser date-time field, without opening a calendar.
 * Uses the local practice-pages/datetime.html (the first version used a demo page that has changed).
 * The digits you type follow the browser's locale; the value Selenium reads back is always ISO (yyyy-MM-ddTHH:mm).
 */
public class handleCalendar_usingSendKeys {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get(PracticePages.url("datetime.html"));

			WebElement dateBox = driver.findElement(By.xpath("//form//input[@name='bdaytime']"));

			// Fill the date as mm/dd/yyyy (09/25/2013) in an English (US) browser
			dateBox.sendKeys("09252013");
			// Press tab to move to the time part
			dateBox.sendKeys(Keys.TAB);
			// Fill the time as 02:45 PM
			dateBox.sendKeys("0245PM");

			System.out.println("Value read back: " + dateBox.getDomProperty("value"));
		} finally {
			driver.quit();
		}
	}
}
