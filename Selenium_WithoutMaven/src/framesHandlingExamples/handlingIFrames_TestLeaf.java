package framesHandlingExamples;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class handlingIFrames_TestLeaf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		
		
		// Maximize browser
		driver.manage().window().maximize();

		// Navigate to URL
		driver.get("https://www.leafground.com/frame.xhtml");
		
		//Switching to single frame
		driver.switchTo().frame(0); //Switching to first frame using frame(0) if Id or Name is not available lets go with index and it starts from zero
		
		WebElement clickCheckboxinFirstFrame = driver.findElement(By.id("Click"));
		clickCheckboxinFirstFrame.click();
		
		String firstClickText = clickCheckboxinFirstFrame.getText();
		System.out.println(firstClickText);
		
		driver.switchTo().parentFrame(); //Come out from the frame. ParentFrame() moves one step backward not fully
		
		
		//Switching to Nested Frames
		// Switch by WebElement: find the outer frame by its src, then the inner frame by its name.
		// (Indexes change whenever the site adds a frame; the first version used frame(1) and broke.)
		// frameToBeAvailableAndSwitchToIt waits until the frame has loaded, then switches into it.
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		// The outer frame loads page.xhtml, which holds the inner frame named "frame2".
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[src*='page.xhtml']")));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame2"));
		
		WebElement clickCheckboxinNestedFrame = driver.findElement(By.tagName("button"));
		clickCheckboxinNestedFrame.click();
		String secondClickText = clickCheckboxinNestedFrame.getText();
		System.out.println(secondClickText);
		
		driver.switchTo().defaultContent(); //defaultContent() will entirely comes back, if multiple frames we already switched in
		
		//To find all Frames count
		List<WebElement> totalFrames = driver.findElements(By.tagName("iframe")); 
		int allFrames = totalFrames.size();
		System.out.println("No of Frames : "+allFrames);
		
		driver.quit();
		

	}

}
