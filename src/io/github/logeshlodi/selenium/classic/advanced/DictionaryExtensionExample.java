package io.github.logeshlodi.selenium.classic.advanced;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

/*
 * Loads a third-party Chrome extension (.crx) and drives its options and pop-up pages.
 * Run this one by hand: current Chrome releases may refuse old extensions.
 *
 * Why it stays "manual" in examples.txt (checked December 2026): this extension (Google Dictionary
 * 4.1.8) is a Manifest V2 extension, and Chrome no longer runs Manifest V2 extensions; Google
 * Chrome 137 and newer also ignore the --load-extension switch that ChromeDriver uses for
 * addExtensions(). It keeps the lesson (driving an extension's own pages by their
 * chrome-extension:// address) for an older Chromium, or for a Manifest V3 extension of your own.
 */
public class DictionaryExtensionExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addExtensions(new File("extensions/chrome-dictionary.crx"));
        ChromeDriver driver = new ChromeDriver(chromeOptions);
        getData(driver);
        // option
        driver.get("chrome-extension://mgijmajocgfcbeboacabfgobmjgjcoja/options.html");
        WebElement languageSelector = driver.findElement(By.id("language-selector"));
        new Select(languageSelector).selectByVisibleText("Hindi");
        driver.findElement(By.id("save-btn")).click();
        getData(driver);
        driver.quit();
    }

    private static void getData(ChromeDriver driver) throws InterruptedException {
        // popup page
        driver.get("chrome-extension://mgijmajocgfcbeboacabfgobmjgjcoja/browser_action.html");
        driver.findElement(By.id("query-field")).sendKeys("define");
        driver.findElement(By.id("define-btn")).click();
        Thread.sleep(5000);
        String text = driver.findElement(By.className("headword")).getText();
        System.out.println(text);

	}

}
