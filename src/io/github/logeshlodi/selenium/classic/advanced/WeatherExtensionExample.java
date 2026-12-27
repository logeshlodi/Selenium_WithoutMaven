package io.github.logeshlodi.selenium.classic.advanced;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/*
 * Loads a third-party Chrome extension (.crx) and drives its pop-up page.
 * Run this one by hand: current Chrome releases may refuse old extensions, and the
 * extension itself depends on its publisher's weather service.
 *
 * Why it stays "manual" in examples.txt (checked December 2026): Google Chrome 137 and newer
 * ignore the --load-extension switch that ChromeDriver uses for addExtensions(), so the extension
 * never loads in the Chrome that CI (and most laptops) have. Chrome for Testing and Chromium still
 * load it: point ChromeOptions.setBinary(...) at one of those to run this lesson.
 */
public class WeatherExtensionExample {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addExtensions(new File("extensions/automate-weather-app.crx"));

		ChromeDriver driver = new ChromeDriver(chromeOptions);
		driver.get("chrome-extension://ngeokhpbgoadbpdpnplcminbjhdecjeb/popup.html");
		//		driver.manage().window().setSize(new Dimension(560, 526));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(5000);
		WebElement location = driver.findElement(By.id("location"));
		String defaultLocation = location.getText();
		System.out.println(defaultLocation);
		driver.findElement(By.id("search_popup_page")).click();
		WebElement search = driver.findElement(By.xpath("//input[@aria-label='Enter the city or ZIP code']"));
		search.sendKeys("Bangalore, Karnataka, India");
		Thread.sleep(5000);
		search.sendKeys(Keys.ENTER, Keys.ENTER);
		Thread.sleep(5000);
		System.out.println(location.getText());
		driver.quit();


	}

}
