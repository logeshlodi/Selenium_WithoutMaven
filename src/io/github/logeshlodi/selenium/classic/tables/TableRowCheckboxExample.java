package io.github.logeshlodi.selenium.classic.tables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableRowCheckboxExample {
	public static void main(String[] args) {
		ChromeDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/table");
		WebElement table = driver.findElement(By.id("simpletable"));
		List<WebElement> headers = table.findElements(By.tagName("th"));
		for (WebElement header : headers) {
			String text = header.getText();
			System.out.println(text);
		}
		List<WebElement> allRows = table.findElements(By.cssSelector("tbody tr"));
		int rowCount = allRows.size();
		System.out.println("Rows size: "+rowCount);
		if(rowCount == 3) {
			System.out.println("Pass");
		} else {
			throw new AssertionError("fail: expected 3 rows but found " + rowCount);
		}
		/*for (WebElement row : allrows) {
			List<WebElement> colums = row.findElements(By.tagName("td"));
			WebElement firstColumn = colums.get(0);
			System.out.println(firstColumn.getText());
		}				
		 */
		for (int i = 0; i < rowCount; i++) {
			List<WebElement> rowCells = allRows.get(i).findElements(By.tagName("td"));
			WebElement lastNameCell = rowCells.get(1);
			String text = lastNameCell.getText();
			System.out.println(text);
			if(text.equals("Chatterjee")) {
				WebElement input = rowCells.get(3).findElement(By.tagName("input"));
				// The page draws its own styled checkbox and hides the real <input>, so a normal click fails with
				// ElementNotInteractableException. A JavaScript click works on hidden elements; use it only when
				// a real user would click something else (here, the styled box) to get the same result.
				driver.executeScript("arguments[0].click();", input);
				break;
			}
			
		}
		
		
		
		driver.quit();
	}
	
}
