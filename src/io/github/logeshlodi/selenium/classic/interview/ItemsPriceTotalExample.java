package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Interview question: "Add up the prices in a web table and check the total row."
 * Live site: letcode.in/table.
 */
public class ItemsPriceTotalExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://letcode.in/table");

			WebElement table = driver.findElement(By.id("shopping"));
			List<WebElement> rows = table.findElements(By.cssSelector("tbody tr"));
			int sum = 0;
			for (WebElement row : rows) {
				List<WebElement> cols = row.findElements(By.tagName("td"));
				String price = cols.get(1).getText().trim();
				System.out.println("Price in row: " + price);
				sum += Integer.parseInt(price);
			}
			System.out.println("Total " + sum);

			// "tfoot td" works whether or not the page wraps the footer cells in a <tr>.
			List<WebElement> footer = table.findElements(By.cssSelector("tfoot td"));
			int shownTotal = Integer.parseInt(footer.get(1).getText().trim());
			if (shownTotal == sum) {
				System.out.println("Pass");
			} else {
				// Throwing (not just printing "Fail") makes the program exit with an error, so CI notices.
				throw new AssertionError("Fail: table shows " + shownTotal + " but the rows add up to " + sum);
			}
		} finally {
			driver.quit();
		}
	}
}
