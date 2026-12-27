package io.github.logeshlodi.selenium.classic.calendars;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Picks a day by looping over every cell in the calendar table.
 * Uses the official jQuery UI date picker demo (the first version used a blog post with the same widget).
 */
public class DatePickerListExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new FirefoxDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://jqueryui.com/datepicker/");
			driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));

			// click on date picker so that we can get the calendar in view
			driver.findElement(By.id("datepicker")).click();

			// this will find all matching nodes in calendar
			List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td"));

			// iterate over the cells and click the one whose text is 28
			for (WebElement dateCell : allDates) {
				if (dateCell.getText().equalsIgnoreCase("28")) {
					dateCell.click();
					break;
				}
			}
			System.out.println("Picked: " + driver.findElement(By.id("datepicker")).getDomProperty("value"));
		} finally {
			driver.quit();
		}
	}
}
