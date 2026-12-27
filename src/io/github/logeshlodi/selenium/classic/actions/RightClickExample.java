package io.github.logeshlodi.selenium.classic.actions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/**
 * Right-click (contextClick) on an element.
 * Live site: the-internet.herokuapp.com/context_menu, where a right-click opens an alert.
 * (The first version used a LetCode playground page that is no longer online.)
 */
public class RightClickExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.get("https://the-internet.herokuapp.com/context_menu");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement hotSpot = driver.findElement(By.id("hot-spot"));
			new Actions(driver).contextClick(hotSpot).perform(); // Right click

			Alert alert = driver.switchTo().alert();
			System.out.println(alert.getText());
			alert.accept();
		} finally {
			driver.quit();
		}
	}
}
