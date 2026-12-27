package io.github.logeshlodi.selenium.classic.advanced;

import java.nio.file.Path;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.webextension.WebExtension;

import io.github.logeshlodi.selenium.support.Check;

/*
 * Loads a Chrome extension and drives its pop-up page by its chrome-extension://<id>/ address,
 * like any web page.
 *
 * December 2026: this used to load a third-party weather extension (now extensions/automate-weather-app.crx)
 * with ChromeOptions.addExtensions(), so it was "manual": Google Chrome 137 and newer ignore the
 * --load-extension switch that addExtensions() relies on, so the extension never loaded, and it
 * depended on its publisher's weather service. It now loads extensions/weather-panel, a tiny
 * Manifest V3 extension written for this repository (a place, a sample reading, a search box),
 * so it runs anywhere and in CI. The steps are the same; the sleeps became waits and checks.
 *
 * The old way (still works on Chrome for Testing, Chromium, or Chrome before 137):
 *   ChromeOptions op = new ChromeOptions();
 *   op.addExtensions(new File("extensions/automate-weather-app.crx"));
 *   ChromeDriver driver = new ChromeDriver(op);
 *   driver.get("chrome-extension://ngeokhpbgoadbpdpnplcminbjhdecjeb/popup.html"); // id came with the .crx
 *
 * The new way: start the session with WebDriver BiDi, let Chrome accept extension commands
 * (--enable-unsafe-extension-debugging, over a pipe: --remote-debugging-pipe), then install the
 * unpacked folder with driver.installWebExtension(path). Chrome answers with the extension's id.
 * Run it from the project folder (the path is relative): ./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.WeatherExtensionExample
 */
public class WeatherExtensionExample {

	public static void main(String[] args) {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.enableBiDi();
		chromeOptions.addArguments("--enable-unsafe-extension-debugging", "--remote-debugging-pipe");

		ChromeDriver driver = new ChromeDriver(chromeOptions);
		try {
			WebExtension weather = driver.installWebExtension(Path.of("extensions", "weather-panel").toAbsolutePath());
			System.out.println("Installed the extension with id " + weather.getId());
			driver.get("chrome-extension://" + weather.getId() + "/popup.html");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			WebElement location = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("location")));
			String defaultLocation = location.getText();
			System.out.println(defaultLocation);
			driver.findElement(By.id("search_popup_page")).click();
			WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//input[@aria-label='Enter the city or ZIP code']")));
			search.sendKeys("Bangalore, Karnataka, India");
			search.sendKeys(Keys.ENTER);

			// Wait for the place to change instead of sleeping.
			wait.until(ExpectedConditions.not(ExpectedConditions.textToBePresentInElement(location, defaultLocation)));
			String reading = driver.findElement(By.id("reading")).getText();
			System.out.println(location.getText() + ": " + reading);
			Check.check(location.getText().startsWith("Bangalore"), "the extension shows the searched place: " + location.getText());
			Check.check(reading.contains("°C"), "the extension shows a reading for it: " + reading);
		} finally {
			driver.quit();
		}
	}

}
