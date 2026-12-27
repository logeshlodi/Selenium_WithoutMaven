package io.github.logeshlodi.selenium.classic.waits;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * FluentWait: you choose the timeout, how often to check, and which exceptions to ignore while waiting.
 *
 * Dec 2026: the travel demo site of the first version now blocks automated browsers, so this logs
 * in to the live login page of the-internet.herokuapp.com (kept by Sauce Labs for practice) with
 * the demo login the page itself prints (tomsmith / SuperSecretPassword!), waits for the secure
 * area's Logout link, logs out, and waits for the login form again.
 * Local copy: practice-pages/theinternet/login.html.
 */
public class FluentWaitExample {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		// After a login with a well-known demo password, Chrome's password manager opens its own
		// "Change your password" dialog, which takes the clicks meant for the page. Turn it off here.
		options.setExperimentalOption("prefs", Map.of(
				"credentials_enable_service", false,
				"profile.password_manager_enabled", false,
				"profile.password_manager_leak_detection", false));
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.navigate().to(PracticePages.page("theinternet/login.html", "https://the-internet.herokuapp.com/login"));
			driver.findElement(By.name("username")).sendKeys("tomsmith");
			driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
			driver.findElement(By.xpath("//form[@id='login']//button[@type='submit']")).click();

			// Check every second for up to 30 seconds; a missing element only means "not yet".
			Wait<WebDriver> wait = new FluentWait<>(driver)
					.withTimeout(Duration.ofSeconds(30))
					.pollingEvery(Duration.ofSeconds(1))
					.ignoring(NoSuchElementException.class);
			WebElement logout = wait.until(webDriver -> webDriver.findElement(By.xpath("//a[contains(normalize-space(),'Logout')]")));
			String message = driver.findElement(By.id("flash")).getText();
			System.out.println("Message : " + message);
			Check.check(message.contains("You logged into a secure area!"), "the login worked");

			logout.click();
			// The same fluent wait: the login page loads after the click
			WebElement loginForm = wait.until(webDriver -> webDriver.findElement(By.id("login")));
			Check.check(loginForm.isDisplayed(), "Logout went back to the login page");
		} finally {
			driver.quit();
		}
	}
}
