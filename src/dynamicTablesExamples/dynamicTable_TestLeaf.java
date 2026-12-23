package dynamicTablesExamples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Reads a web table: headers, rows, cells, a row found by its text, and the row with the lowest progress.
 * The original TestLeaf table page is no longer online; the local practice-pages/table.html has the same data.
 * Headers are now in <thead>, so the data rows start at tbody/tr[1].
 */
public class dynamicTable_TestLeaf {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("table.html"));

			WebElement table = driver.findElement(By.id("table_id"));

			// Header details
			List<WebElement> tableHeader = table.findElements(By.tagName("th"));
			System.out.println("No of Table Headers : " + tableHeader.size());
			for (WebElement headerElement : tableHeader) {
				System.out.println("Header Value : " + headerElement.getText());
			}

			// Row details
			List<WebElement> allRows = table.findElements(By.cssSelector("tbody tr"));
			int rowSize = allRows.size();
			System.out.println("No of Table Rows : " + rowSize);
			for (WebElement rowElement : allRows) {
				System.out.println("Row Values are : " + rowElement.getText());
			}

			// Cell details
			List<WebElement> allCells = table.findElements(By.tagName("td"));
			System.out.println("No of Table Cells : " + allCells.size());

			// Tick the "Vital Task" box in the row whose first cell has this text
			String wantedTopic = "Learn to interact with Elements"; // could come from a test data file
			for (int i = 1; i <= rowSize; i++) {
				String topic = table.findElement(By.xpath("tbody/tr[" + i + "]/td[1]")).getText();
				if (topic.equalsIgnoreCase(wantedTopic)) {
					table.findElement(By.xpath("tbody/tr[" + i + "]/td[3]/input")).click();
					System.out.println("Ticked the row: " + topic);
					break;
				}
			}

			// Tick the "Vital Task" box in the row with the lowest progress
			List<Integer> progressValues = new ArrayList<>();
			for (WebElement row : allRows) {
				String progress = row.findElements(By.tagName("td")).get(1).getText().replace("%", "");
				progressValues.add(Integer.parseInt(progress));
			}
			System.out.println("Progress values: " + progressValues);
			String lowest = Collections.min(progressValues) + "%";
			System.out.println("Lowest progress: " + lowest);

			// \" escapes the quote inside the Java string
			String xpath = "//td[normalize-space()=\"" + lowest + "\"]/following-sibling::td[1]/input";
			driver.findElement(By.xpath(xpath)).click();
			System.out.println("Ticked the row with " + lowest + " progress");
		} finally {
			driver.quit();
		}
	}
}
