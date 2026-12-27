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
 * Explicit waits for an element that is added to the page later: textToBe and presenceOfElementLocated.
 *
 * Dec 2026: the LeafGround page it was written for is gone, so this uses the live dynamic loading
 * page 2 of the-internet.herokuapp.com (kept by Sauce Labs for practice): after Start, "Hello World!"
 * is added to the page a few seconds later. Local copy: practice-pages/theinternet/dynamic_loading/2.html.
 */
public class ExplicitWaitPresenceOfElementExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/dynamic_loading/2.html", "https://the-internet.herokuapp.com/dynamic_loading/2"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			By helloWorld = By.cssSelector("#finish h4");
			Check.check(driver.findElements(helloWorld).isEmpty(), "'Hello World!' is not in the page before Start");

			driver.findElement(By.xpath("//div[@id='start']/button")).click();
			Boolean textVisible = wait.until(ExpectedConditions.textToBe(helloWorld, "Hello World!"));
			System.out.println("Text is Visible : " + textVisible);

			WebElement text = wait.until(ExpectedConditions.presenceOfElementLocated(helloWorld));
			System.out.println("Get the Text : " + text.getText());
			Check.checkEquals("Hello World!", text.getText(), "the element that was added later");
		} finally {
			driver.quit();
		}
	}
}
