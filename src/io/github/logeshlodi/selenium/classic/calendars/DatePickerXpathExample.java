package io.github.logeshlodi.selenium.classic.calendars;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Picks a day with one XPath instead of a loop.
 * Uses the official jQuery UI date picker demo (the first version used a blog post with the same widget).
 */
public class DatePickerXpathExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new FirefoxDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://jqueryui.com/datepicker/");
			driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));

			// click on date picker so that we can get the calendar in view
			driver.findElement(By.id("datepicker")).click();

			// print every cell of the calendar
			List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td"));
			for (WebElement dateCell : allDates) {
				System.out.print(dateCell.getText() + " ");
			}
			System.out.println();

			// Click on date 28 or any other date of your choice
			driver.findElement(By.xpath("//a[text()='28']")).click();
			System.out.println("Picked: " + driver.findElement(By.id("datepicker")).getDomProperty("value"));
		} finally {
			driver.quit();
		}
	}
}
