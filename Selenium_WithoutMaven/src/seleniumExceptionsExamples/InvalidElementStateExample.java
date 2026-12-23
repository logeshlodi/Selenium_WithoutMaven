package seleniumExceptionsExamples;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidElementStateExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.

		WebDriver driver= new ChromeDriver();

		// Local practice page in this repo, opened as a file:// URL so it works offline.
		driver.get(new File("practice-pages/HiddenField.html").toURI().toString());
		
		WebElement textBox = driver.findElement(By.id("textID"));
		textBox.clear();
		//textBox.sendKeys("");
	}

}
