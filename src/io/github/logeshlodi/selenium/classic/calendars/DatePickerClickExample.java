package io.github.logeshlodi.selenium.classic.calendars;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Picks a date in a pop-up calendar by clicking "Next" until the right month shows.
 *
 * The first version booked a flight on an airline's site; that page and its ids have changed,
 * and the date (October 2019) was in the past. This uses the official jQuery UI date picker demo,
 * which has the same kind of calendar, and always picks a date about 40 days from today.
 */
public class DatePickerClickExample {

	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://jqueryui.com/datepicker/");
			driver.manage().window().maximize();

			// The demo lives inside an iframe.
			driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
			driver.findElement(By.id("datepicker")).click();

			LocalDate target = LocalDate.now().plusDays(40);
			String monthYear = target.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH));
			String day = String.valueOf(target.getDayOfMonth());
			selectDate(monthYear, day);

			String picked = driver.findElement(By.id("datepicker")).getDomProperty("value");
			System.out.println("Picked " + picked + " (wanted " + target + ")");
			if (!picked.equals(target.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")))) {
				throw new AssertionError("Date picker shows " + picked);
			}
		} finally {
			driver.quit();
		}
	}

	private static void selectDate(String monthYear, String day) {
		// A loop instead of recursion: it stops after 24 months instead of running forever.
		for (int clicks = 0; clicks < 24; clicks++) {
			String shown = driver.findElement(By.cssSelector("#ui-datepicker-div .ui-datepicker-title")).getText();
			if (shown.equals(monthYear)) {
				List<WebElement> days = driver.findElements(By.xpath("//div[@id='ui-datepicker-div']//td/a"));
				for (WebElement dayCell : days) {
					if (dayCell.getText().equals(day)) {
						dayCell.click();
						return;
					}
				}
				throw new IllegalStateException("Day " + day + " not found in " + monthYear);
			}
			driver.findElement(By.xpath("//a[@title='Next']")).click();
		}
		throw new IllegalStateException("Month " + monthYear + " not reached");
	}
}
