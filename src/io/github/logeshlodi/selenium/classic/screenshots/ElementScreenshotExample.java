package io.github.logeshlodi.selenium.classic.screenshots;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class ElementScreenshotExample {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();

		//navigate to url
		driver.get("https://demoqa.com");
		
		driver.manage().window().maximize();

		// Locate the element on the web page
		// demoqa.com changed its layout; the "Elements" card title is a stable element on the home page.
		// (An element screenshot needs a visible element with a size; an image that is still loading has width 0.)
		WebElement logo = driver.findElement(By.xpath("//h5[text()='Elements']"));

		// Get screenshot of logo
		File screenshot = ((TakesScreenshot) logo).getScreenshotAs(OutputType.FILE);
		
		// Open the current date and time
		String timestamp = new SimpleDateFormat("dd_MMM_yyyy HH_mm_ss").format(new Date());
		String extension = ".png";


		//Save cropped Image at destination location physically.
		//FileHandler class is inbuilt in Selenium WebDriver
		FileHandler.copy(screenshot, new File("screenshots/TakesParticularElementScreenshot_"+timestamp+extension));

		driver.quit();

	}

}
