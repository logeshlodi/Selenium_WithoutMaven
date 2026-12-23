package seleniumWebElementExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

public class radioButtonExampes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();

		// Maximize browser
		driver.manage().window().maximize();

		// Load app
		// Local practice page (the public practice page it was written for has changed).
		driver.get(PracticePages.url("radio.html"));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement firstRadioButton = driver.findElement(By.id("yes"));
		firstRadioButton.click();
		
		WebElement button1 = driver.findElement(By.id("unchecked"));
		WebElement button2 = driver.findElement(By.id("checked"));
		
		boolean radioButton1 = button1.isSelected();
		boolean radioButton2 = button2.isSelected();
		System.out.println("First Radio Button is Selected : "+radioButton1);
		System.out.println("Second Radio Button is Selected : "+radioButton2);
		
		WebElement selectAge = driver.findElement(By.name("age"));
		selectAge.click();
		
		driver.quit();

	}

}
