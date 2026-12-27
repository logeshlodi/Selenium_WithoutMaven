package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * The three kinds of JavaScript dialog (alert, confirm, prompt), one with a line break, and a page
 * "modal" that only looks like one.
 *
 * Good habit: wait for the alert with ExpectedConditions.alertIsPresent() rather than switching straight away,
 * and handle it at once. While an alert is open, any other command makes the browser close it for you.
 *
 * Dec 2026: the public practice page it was written for has changed, so this uses the live
 * JavaScript alerts page and the "entry ad" modal page of the-internet.herokuapp.com (kept by Sauce
 * Labs for practice) instead of only a local page, and checks each answer the page shows. That page
 * has no multi-line alert, so the program opens one with JavaScript.
 * Local copies: practice-pages/theinternet/javascript_alerts.html and entry_ad.html.
 */
public class AlertExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/javascript_alerts.html", "https://the-internet.herokuapp.com/javascript_alerts"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			By result = By.id("result");

			// 1. Simple alert: only OK
			driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
			Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("Alert says: " + simpleAlert.getText());
			Check.checkEquals("I am a JS Alert", simpleAlert.getText(), "the simple alert's text");
			simpleAlert.accept();
			Check.checkEquals("You successfully clicked an alert", driver.findElement(result).getText(), "accept() pressed OK");

			// 2. Confirm: OK or Cancel. dismiss() presses Cancel.
			driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
			wait.until(ExpectedConditions.alertIsPresent()).dismiss();
			wait.until(ExpectedConditions.textToBe(result, "You clicked: Cancel"));
			System.out.println(driver.findElement(result).getText());

			// 3. Prompt: type an answer, then OK
			driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
			Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
			prompt.sendKeys("Hi");
			prompt.accept();
			wait.until(ExpectedConditions.textToBe(result, "You entered: Hi"));
			System.out.println(driver.findElement(result).getText());

			// 4. Alert with a line break in its text. setTimeout lets executeScript return before the alert blocks the page.
			((JavascriptExecutor) driver).executeScript("setTimeout(() => alert('First line\\nSecond line'), 0);");
			Alert lineBreak = wait.until(ExpectedConditions.alertIsPresent());
			String text = lineBreak.getText();
			System.out.println("Alert says: " + text.replace("\n", " / "));
			lineBreak.accept();
			Check.check(text.contains("\n"), "the alert text has a line break");

			// 5. A modal window in the page: HTML, not a browser dialog, so switchTo().alert() would fail.
			//    Click its Close like any other element.
			driver.get(PracticePages.page("theinternet/entry_ad.html", "https://the-internet.herokuapp.com/entry_ad"));
			WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modal")));
			System.out.println("Modal window: " + modal.findElement(By.tagName("h3")).getText());
			// The window grows in with an animation, so a click right away can miss "Close": try again until it is gone
			By close = By.xpath("//div[@id='modal']//div[@class='modal-footer']/p[text()='Close']");
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.ignoring(ElementClickInterceptedException.class)
					.ignoring(ElementNotInteractableException.class)
					.until(webDriver -> {
						if (!modal.isDisplayed()) {
							return true;
						}
						webDriver.findElement(close).click();
						return !modal.isDisplayed();
					});
			Check.check(!modal.isDisplayed(), "Close closed the page modal");
		} finally {
			driver.quit();
		}
	}
}
