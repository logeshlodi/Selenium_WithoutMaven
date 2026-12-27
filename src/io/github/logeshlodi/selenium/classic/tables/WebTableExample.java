package io.github.logeshlodi.selenium.classic.tables;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Reads a web table: headers, rows, cells, an action in the row found by its text, and the rows
 * with the highest and lowest value.
 *
 * Dec 2026: the original TestLeaf table page is no longer online, so this uses the live tables
 * page of the-internet.herokuapp.com (kept by Sauce Labs for practice), table #table1: it has
 * people, the amount each is due, and an "edit" link in every row. The program now checks the
 * counts and the answers. Local copy: practice-pages/theinternet/tables.html.
 */
public class WebTableExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/tables.html", "https://the-internet.herokuapp.com/tables"));

			WebElement table = driver.findElement(By.id("table1"));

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
			Check.check(tableHeader.size() == 6 && rowSize == 4 && allCells.size() == 24, "the table has 6 headers, 4 rows and 24 cells");

			// Click "edit" in the row whose first cell (Last Name) has this text
			String wantedName = "Bach"; // could come from a test data file
			boolean clicked = false;
			for (int i = 1; i <= rowSize; i++) {
				String name = table.findElement(By.xpath("tbody/tr[" + i + "]/td[1]")).getText();
				if (name.equalsIgnoreCase(wantedName)) {
					table.findElement(By.xpath("tbody/tr[" + i + "]/td[6]/a[text()='edit']")).click();
					System.out.println("Clicked edit in the row of: " + name);
					clicked = true;
					break;
				}
			}
			Check.check(clicked && driver.getCurrentUrl().endsWith("#edit"), "'edit' in the row of " + wantedName + " was clicked");

			// The amount each person is due (column 4), as numbers
			List<Double> dueValues = new ArrayList<>();
			for (WebElement row : allRows) {
				String due = row.findElements(By.tagName("td")).get(3).getText().replace("$", "");
				dueValues.add(Double.parseDouble(due.strip()));
			}
			System.out.println("Amounts due: " + dueValues);

			// The row with the highest amount: build the XPath from the value. \" escapes the quote inside the Java string.
			String highest = String.format(Locale.ENGLISH, "$%.2f", Collections.max(dueValues));
			String xpath = "//table[@id='table1']//td[normalize-space()=\"" + highest + "\"]/preceding-sibling::td[last()]";
			String highestName = driver.findElement(By.xpath(xpath)).getText();
			System.out.println("Highest due: " + highest + " by " + highestName);
			Check.checkEquals("Doe", highestName, "the person with the highest amount due");

			// The lowest amount: two rows have it, so findElements returns both
			String lowest = String.format(Locale.ENGLISH, "$%.2f", Collections.min(dueValues));
			List<String> lowestNames = driver.findElements(By.xpath(
					"//table[@id='table1']//td[normalize-space()=\"" + lowest + "\"]/preceding-sibling::td[last()]"))
					.stream().map(WebElement::getText).toList();
			System.out.println("Lowest due: " + lowest + " by " + lowestNames);
			Check.checkEquals(List.of("Smith", "Conway"), lowestNames, "the people with the lowest amount due");
		} finally {
			driver.quit();
		}
	}
}
