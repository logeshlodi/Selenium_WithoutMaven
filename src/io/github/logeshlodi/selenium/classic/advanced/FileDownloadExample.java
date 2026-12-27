package io.github.logeshlodi.selenium.classic.advanced;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Downloading files and checking that they arrived.
 *
 * Changes from the first version:
 * - Dec 2026: the old practice page is gone, so this uses the download page the Selenium project
 *   keeps for its own documentation (www.selenium.dev/selenium/web/downloads/download.html), live,
 *   instead of only a local copy. Local copy: practice-pages/seleniumdev/download.html.
 * - Chrome is told where to save files (output/downloads) instead of reading a personal Downloads folder.
 * - A wait polls for the file instead of a fixed Thread.sleep.
 */
public class FileDownloadExample {

	public static void main(String[] args) {
		File downloadFolder = new File("output/downloads").getAbsoluteFile();
		downloadFolder.mkdirs();
		String[] expectedFiles = { "file_1.txt", "file_2.jpg" };
		for (String name : expectedFiles) {
			new File(downloadFolder, name).delete(); // so an old run's file does not count
		}

		// Chrome preferences: save to our folder and never ask where to save.
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadFolder.getPath());
		prefs.put("download.prompt_for_download", false);
		// Chrome asks before a page downloads a second file; 1 = allow without asking.
		prefs.put("profile.default_content_setting_values.automatic_downloads", 1);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("seleniumdev/download.html",
					"https://www.selenium.dev/selenium/web/downloads/download.html"));

			driver.findElement(By.linkText("File 1")).click();
			driver.findElement(By.linkText("File 2")).click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			for (String name : expectedFiles) {
				File file = new File(downloadFolder, name);
				wait.until(webDriver -> file.isFile() && file.length() > 0);
				System.out.println("File is present: " + file);
				Check.check(file.isFile() && file.length() > 0, "the download arrived: " + file);
			}
		} finally {
			driver.quit();
		}
	}
}
