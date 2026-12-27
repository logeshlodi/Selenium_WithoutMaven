package io.github.logeshlodi.selenium.classic.interview;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Interview question: "Name different ways to maximize or size the browser window."
 * Fixed: the options were created but never passed to ChromeDriver, and the flag was misspelt "==start-maximized".
 */
public class WaysToMaximizeExample {

	public static void main(String[] args) {
		// Way 1: a Chrome command-line flag, set before the browser starts
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get("https://www.leafground.com");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			System.out.println("Started maximized: " + driver.manage().window().getSize());

			// Way 2: the WebDriver window API
			driver.manage().window().maximize();

			// Way 3: an exact size, useful for testing responsive layouts
			driver.manage().window().setSize(new Dimension(800, 500));
			System.out.println("After setSize: " + driver.manage().window().getSize());
		} finally {
			driver.quit();
		}
	}
}
