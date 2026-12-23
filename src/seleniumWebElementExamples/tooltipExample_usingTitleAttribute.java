package seleniumWebElementExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

public class tooltipExample_usingTitleAttribute {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();

		// Maximize browser
		driver.manage().window().maximize();

		// Load app
		//driver.get("https://jqueryui.com/tooltip/");
		
		// Local practice page (the public practice page it was written for has changed).
		driver.get(PracticePages.url("tooltip.html"));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.switchTo().frame(0);
		
		String nativeTooltip = driver.findElement(By.id("age")).getAttribute("title"); //Using title attribute
		System.out.println("Native tooltip is : "+nativeTooltip);
		
		String tooltip = driver.findElement(By.linkText("Hover over me")).getAttribute("data-bs-title"); // Bootstrap 5 name; Bootstrap 3 and 4 used data-original-title
		System.out.println("Tooltip Present is : "+tooltip);
		
		
		driver.quit();

	}

}
