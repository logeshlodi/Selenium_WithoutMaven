package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * CASE 2: a tooltip that the page draws when you hover: move the mouse there with the Actions class.
 *
 * Dec 2026: runs on the live demoqa.com tool-tips page it was written for, instead of only a local
 * copy. Adverts load around the page and can move the field just as the mouse arrives, so the
 * program puts the field in the middle of the window and, if no tooltip appears, moves away and
 * hovers again. It checks the tooltip text (it only printed Pass or Fail before), and quit()
 * replaces close(). Local copy: practice-pages/demoqa/tool-tips.html.
 */
public class TooltipHoverExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("demoqa/tool-tips.html", "https://demoqa.com/tool-tips"));
			System.out.println("Tooltip page displayed");

			// Maximise browser window
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			JavascriptExecutor js = (JavascriptExecutor) driver;

			// Retrieve WebElement and put it in the middle of the window
			WebElement element = driver.findElement(By.id("toolTipTextField"));
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
			By toolTipLocator = By.xpath("//*[text()='You hovered over the text field']");

			// Use action class to mouse hover
			WebElement toolTip;
			try {
				new Actions(driver).moveToElement(element).perform();
				toolTip = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(toolTipLocator));
			} catch (TimeoutException missed) {
				System.out.println("No tooltip yet (something moved the field), hovering again");
				new Actions(driver).moveToElement(driver.findElement(By.tagName("h1"))).perform();
				js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
				new Actions(driver).moveToElement(element).perform();
				toolTip = wait.until(ExpectedConditions.visibilityOfElementLocated(toolTipLocator));
			}

			// To get the tool tip text and assert
			String toolTipText = toolTip.getText();
			System.out.println("toolTipText-->" + toolTipText);
			Check.check(toolTipText.equalsIgnoreCase("You hovered over the text field"), "the tooltip says 'You hovered over the text field'");
		} finally {
			driver.quit();
		}
	}
}
