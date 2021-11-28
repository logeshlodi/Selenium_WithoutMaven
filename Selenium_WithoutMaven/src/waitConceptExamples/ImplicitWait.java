package waitConceptExamples;

import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Configured the Chrome driver in Environment Variable so not call System.setProperty
		WebDriver driver = new ChromeDriver();

		// Maximize browser
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(300, TimeUnit.SECONDS);

		driver.manage().timeouts().pageLoadTimeout(100, TimeUnit.SECONDS);

		driver.manage().timeouts().setScriptTimeout(100,TimeUnit.SECONDS);

		// Loading a URL
		driver.get("https://www.redbus.in/");

		// Locating and typing in From text box. 
		WebElement fromTextBox= driver.findElement(By.id("src"));
		fromTextBox.sendKeys("Ban");

		System.out.println("Wait starts at :"+new Date());
		// Clicking on first search result
		driver.findElement(By.xpath("//li[@select-id='results[0]']")).click();
		System.out.println("Wait ends at:"+new Date());
		//Closing browser
		driver.quit();

	}

}
