package io.github.logeshlodi.selenium.classic.advanced;

import java.nio.file.Path;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.webextension.WebExtension;

import io.github.logeshlodi.selenium.support.Check;

/*
 * Drives a Chrome extension's pop-up and options pages: look a word up, switch the language on the
 * options page, look it up again.
 *
 * December 2026: this used to load a third-party dictionary extension (now extensions/chrome-dictionary.crx,
 * Google Dictionary 4.1.8) with ChromeOptions.addExtensions(), so it was "manual": that extension is
 * Manifest V2, which Chrome no longer runs, and Google Chrome 137 and newer ignore the
 * --load-extension switch that addExtensions() relies on. It now loads extensions/word-lookup, a tiny
 * Manifest V3 extension written for this repository with the same element ids (query-field,
 * define-btn, headword, language-selector, save-btn), so it runs anywhere and in CI. It also checks
 * that the second lookup is in Hindi.
 *
 * The old way (Chromium or Chrome before 137, and a Manifest V3 extension):
 *   ChromeOptions opt = new ChromeOptions();
 *   opt.addExtensions(new File("extensions/chrome-dictionary.crx"));
 *   ChromeDriver driver = new ChromeDriver(opt);
 *   driver.get("chrome-extension://mgijmajocgfcbeboacabfgobmjgjcoja/browser_action.html");
 *
 * The new way: WebDriver BiDi installs the unpacked folder after the browser has started (see
 * WeatherExtensionExample). Run it from the project folder: ./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.DictionaryExtensionExample
 */
public class DictionaryExtensionExample {

	public static void main(String[] args) {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.enableBiDi();
		chromeOptions.addArguments("--enable-unsafe-extension-debugging", "--remote-debugging-pipe");
		ChromeDriver driver = new ChromeDriver(chromeOptions);
		try {
			WebExtension dictionary = driver.installWebExtension(Path.of("extensions", "word-lookup").toAbsolutePath());
			String extensionBase = "chrome-extension://" + dictionary.getId() + "/";
			System.out.println("Installed the extension at " + extensionBase);

			String english = getData(driver, extensionBase);
			Check.check(english.contains("(English)"), "the first lookup is in English: " + english);

			// options page
			driver.get(extensionBase + "options.html");
			WebElement languageSelector = driver.findElement(By.id("language-selector"));
			new Select(languageSelector).selectByVisibleText("Hindi");
			driver.findElement(By.id("save-btn")).click();
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.textToBePresentInElementLocated(By.id("status"), "Saved"));

			String hindi = getData(driver, extensionBase);
			Check.check(hindi.contains("(Hindi)"), "after saving the option, the lookup is in Hindi: " + hindi);
		} finally {
			driver.quit();
		}
	}

	private static String getData(ChromeDriver driver, String extensionBase) {
		// popup page
		driver.get(extensionBase + "popup.html");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// The pop-up reads the saved language when it opens; wait until it shows it.
		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.id("language"), "")));
		driver.findElement(By.id("query-field")).sendKeys("define");
		driver.findElement(By.id("define-btn")).click();
		String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("headword"))).getText();
		String meaning = driver.findElement(By.className("definition")).getText();
		System.out.println(text + ": " + meaning);
		Check.check(!text.isBlank() && !meaning.isBlank(), "the extension looked up the word: " + text);
		return text;
	}

}
