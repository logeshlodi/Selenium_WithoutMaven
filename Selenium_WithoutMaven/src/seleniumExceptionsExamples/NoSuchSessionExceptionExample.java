package seleniumExceptionsExamples;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class NoSuchSessionExceptionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		
		WebDriver driver= new ChromeDriver();
		
		driver.navigate().to("http://www.google.co.in");
		
		driver.quit();
		driver.findElement(By.name("q"));
		
	}

}
