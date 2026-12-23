package seleniumWebElementExamples;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * The three kinds of JavaScript dialog (alert, confirm, prompt) and a page "modal" that only looks like one.
 * Local practice page: practice-pages/alerts.html (the public practice page it was written for has changed).
 *
 * Good habit: wait for the alert with ExpectedConditions.alertIsPresent() rather than switching straight away,
 * and handle it at once. While an alert is open, any other command makes the browser close it for you.

 * This example uses Firefox. On Linux CI, Chrome 159's driver sometimes still reports a dialog as open (or
 * closed) for a moment after accept() or dismiss(), which made a script with several dialogs in a row fail
 * at random. The WebDriver code is the same for every browser: swap FirefoxDriver for ChromeDriver to try Chrome.
 */
public class alertExamples {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("alerts.html"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// 1. Simple alert: only OK
			driver.findElement(By.id("alertBox")).click();
			Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("Alert says: " + simpleAlert.getText());
			simpleAlert.accept();
			waitUntilClosed(wait);

			// 2. Confirm: OK or Cancel. dismiss() presses Cancel.
			driver.findElement(By.id("confirmBox")).click();
			wait.until(ExpectedConditions.alertIsPresent()).dismiss();
			waitUntilClosed(wait);
			wait.until(ExpectedConditions.textToBe(By.id("result"), "You pressed Cancel"));
			System.out.println(driver.findElement(By.id("result")).getText());

			// 3. Prompt: type an answer, then OK
			driver.findElement(By.id("promptBox")).click();
			Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
			prompt.sendKeys("Hi");
			prompt.accept();
			waitUntilClosed(wait);
			wait.until(ExpectedConditions.textToBe(By.id("result"), "Hello Hi"));
			System.out.println(driver.findElement(By.id("result")).getText());

			// 4. Alert with a line break in its text
			driver.findElement(By.id("lineBreaks")).click();
			Alert lineBreak = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("Alert says: " + lineBreak.getText().replace("\n", " / "));
			lineBreak.accept();
			waitUntilClosed(wait);

			// 5. "Sweet alert": HTML on the page, not a browser dialog, so switchTo().alert() would fail.
			//    Click its button like any other element.
			driver.findElement(By.id("sweetAlert")).click();
			driver.findElement(By.xpath("//*[text()='OK']")).click();
			System.out.println("Closed the page modal");
		} finally {
			driver.quit();
		}
	}

	/**
	 * accept() and dismiss() return as soon as the browser has been told to close the dialog; closing can
	 * take a moment. Waiting until no alert is present stops the next step from finding the old dialog.
	 */
	private static void waitUntilClosed(WebDriverWait wait) {
		wait.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));
	}
}
