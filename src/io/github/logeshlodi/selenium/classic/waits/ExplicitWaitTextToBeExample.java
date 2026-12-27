package io.github.logeshlodi.selenium.classic.waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Explicit wait until an element's text becomes a given value (textToBe), then use what it enabled.
 *
 * Dec 2026: the LeafGround page it was written for is gone, so this uses the live dynamic controls
 * page of the-internet.herokuapp.com (kept by Sauce Labs for practice): "Enable" turns on the text
 * field after a delay and changes its own text to "Disable".
 * Local copy: practice-pages/theinternet/dynamic_controls.html.
 */
public class ExplicitWaitTextToBeExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/dynamic_controls.html", "https://the-internet.herokuapp.com/dynamic_controls"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			By button = By.cssSelector("#input-example button");

			driver.findElement(button).click();
			Boolean textVisible = wait.until(ExpectedConditions.textToBe(button, "Disable"));
			System.out.println("Text is Visible : " + textVisible);
			Check.check(textVisible, "the button's text changed to 'Disable'");

			WebElement field = driver.findElement(By.cssSelector("#input-example input"));
			field.sendKeys("enabled now");
			Check.check(field.isEnabled(), "the field next to the button is enabled");
			Check.checkEquals("enabled now", field.getDomProperty("value"), "the field took the text");
		} finally {
			driver.quit();
		}
	}
}
