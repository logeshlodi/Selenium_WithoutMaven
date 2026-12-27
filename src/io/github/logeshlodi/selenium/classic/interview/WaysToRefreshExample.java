package io.github.logeshlodi.selenium.classic.interview;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Interview question: "Name different ways to refresh a page."
 */
public class WaysToRefreshExample {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get("https://www.leafground.com");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			// 1. Refresh command
			driver.navigate().refresh();

			// 2. Load the current URL again
			driver.get(driver.getCurrentUrl());

			// 3. JavaScript (history.go(0) works too)
			((JavascriptExecutor) driver).executeScript("location.reload()");

			// 4. Robot class presses F5 on the operating system (needs a visible desktop)
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_F5);
			robot.keyRelease(KeyEvent.VK_F5);
			Thread.sleep(1000);
			System.out.println("Refreshed 4 ways: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
