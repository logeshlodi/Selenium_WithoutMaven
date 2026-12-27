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
 * Explicit waits for an element to disappear (invisibilityOf) and for a text to appear.
 *
 * Dec 2026: the LeafGround page it was written for is gone, so this uses the live dynamic controls
 * page of the-internet.herokuapp.com (kept by Sauce Labs for practice): "Remove" takes the check
 * box away after a delay and then shows "It's gone!". Local copy: practice-pages/theinternet/dynamic_controls.html.
 */
public class ExplicitWaitInvisibilityOfExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/dynamic_controls.html", "https://the-internet.herokuapp.com/dynamic_controls"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			WebElement checkbox = driver.findElement(By.id("checkbox"));
			driver.findElement(By.xpath("//form[@id='checkbox-example']/button[text()='Remove']")).click();
			Boolean gone = wait.until(ExpectedConditions.invisibilityOf(checkbox));
			System.out.println("Check box disappeared : " + gone);
			Check.check(gone, "the check box disappeared");

			String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message"))).getText();
			System.out.println("Text that appeared : " + text);
			Check.checkEquals("It's gone!", text, "the text that appeared");
		} finally {
			driver.quit();
		}
	}
}
