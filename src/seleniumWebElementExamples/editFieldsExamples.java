package seleniumWebElementExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

public class editFieldsExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();

		// Maximize browser
		driver.manage().window().maximize();

		// Load app
		// Local practice page (the public practice page it was written for has changed).
		driver.get(PracticePages.url("edit.html"));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("learner@example.com");
		
		WebElement appendText = driver.findElement(By.xpath("//input[contains(@value,'Append')]"));
		appendText.sendKeys("Text"+Keys.TAB);
		
		WebElement getText = driver.findElement(By.xpath("//input[contains(@value,'TestLeaf')]"));
		String text = getText.getAttribute("value");
		System.out.println("Get the Text in Textbox : "+text);
		
		WebElement clearText = driver.findElement(By.xpath("//input[contains(@value,'Clear')]"));
		clearText.clear();
		
		// Fixed: isEnabled() must be asked of the input box itself, not of its label (a label is always "enabled").
		WebElement disabledText = driver.findElement(By.id("disabledField"));
		boolean textBoxDisable = disabledText.isEnabled();
		System.out.println("Text Disable is : "+textBoxDisable);
		
		driver.quit();


	}
	
	

}
