package io.github.logeshlodi.selenium.classic.frames;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class NestedFramesExample {

	public static void main(String[] args) {

		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();

		// Maximize browser
		driver.manage().window().maximize();

		// Navigate to URL
		driver.get("https://letcode.in/frame");

		//To find all Frames count
		List<WebElement> totalFrames = driver.findElements(By.tagName("iframe")); 
		int allFrames = totalFrames.size();
		System.out.println("No of Frames : "+allFrames);

		//Switch to first frame
		driver.switchTo().frame("firstFr");

		WebElement firstName = driver.findElement(By.name("fname"));
		firstName.sendKeys("Logesh");

		WebElement secondName = driver.findElement(By.name("lname"));
		secondName.sendKeys("V");

		//Switch to Inner Frame
		// Switch by WebElement: the inner frame is found by its src (its index changed when the site was rebuilt).
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[src*='innerframe']")));
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("log@gmail.com");

		//driver.switchTo().defaultContent();//Stale exception occurs,because before have one frame but it goes to defaultContent()

		//Switching back form the Inner Frame append the data
		driver.switchTo().parentFrame();
		firstName.sendKeys("Lodi");

		driver.switchTo().defaultContent();

		driver.quit();

	}

}
