package io.github.logeshlodi.selenium.classic.calendars;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Types a date and time straight into a browser date-time field, without opening a calendar.
 * The digits you type follow the browser's language (day, month and year order, 12- or 24-hour
 * clock); the value Selenium reads back is always ISO (yyyy-MM-ddTHH:mm).
 *
 * Dec 2026: runs on the live Guru99 demo page it was written for (demo.guru99.com/test/), which
 * still has the "bdaytime" field, instead of only a local copy. The program asks the browser which
 * order it shows, types in that order, and checks the value. Local copy: practice-pages/guru99/test.html.
 */
public class DatePickerSendKeysExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get(PracticePages.page("guru99/test.html", "https://demo.guru99.com/test/"));

			WebElement dateBox = driver.findElement(By.xpath("//form//input[@name='bdaytime']"));

			// The order of day, month and year, and the clock, in this browser's language
			JavascriptExecutor js = (JavascriptExecutor) driver;
			@SuppressWarnings("unchecked")
			List<String> order = (List<String>) js.executeScript(
					"return new Intl.DateTimeFormat(navigator.language).formatToParts(new Date(2013, 8, 25))"
							+ ".filter(p => ['day', 'month', 'year'].includes(p.type)).map(p => p.type)");
			boolean twelveHours = Boolean.TRUE.equals(js.executeScript(
					"return new Intl.DateTimeFormat(navigator.language, {hour: 'numeric'}).resolvedOptions().hour12 === true"));
			Map<String, String> parts = Map.of("day", "25", "month", "09", "year", "2013");
			String date = order.stream().map(parts::get).reduce("", String::concat);
			System.out.println("This browser shows " + order + (twelveHours ? ", 12-hour clock" : ", 24-hour clock"));

			// Fill the date 25 September 2013 (09/25/2013 in an English (US) browser)
			dateBox.sendKeys(date);
			// Press tab to move to the time part
			dateBox.sendKeys(Keys.TAB);
			// Fill the time as 02:45 PM
			dateBox.sendKeys(twelveHours ? "0245PM" : "1445");

			String value = dateBox.getDomProperty("value");
			System.out.println("Value read back: " + value);
			Check.checkEquals("2013-09-25T14:45", value, "the typed date and time");
		} finally {
			driver.quit();
		}
	}
}
