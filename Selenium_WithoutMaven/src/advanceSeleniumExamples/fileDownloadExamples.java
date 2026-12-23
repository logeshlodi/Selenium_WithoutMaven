package advanceSeleniumExamples;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.PracticePages;

/**
 * Downloading files and checking that they arrived.
 *
 * Changes from the first version:
 * - The old practice page is gone, so this uses the local practice-pages/downloads.html.
 * - Chrome is told where to save files (output/downloads) instead of reading a personal Downloads folder.
 * - A wait polls for the file instead of a fixed Thread.sleep.
 */
public class fileDownloadExamples {

	public static void main(String[] args) {
		File downloadFolder = new File("output/downloads").getAbsoluteFile();
		downloadFolder.mkdirs();
		new File(downloadFolder, "practice.csv").delete();
		new File(downloadFolder, "practice.txt").delete();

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
			driver.get(PracticePages.url("downloads.html"));

			driver.findElement(By.partialLinkText("Download Excel")).click();
			driver.findElement(By.partialLinkText("Download Text")).click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			for (String name : new String[] { "practice.csv", "practice.txt" }) {
				File file = new File(downloadFolder, name);
				wait.until(d -> file.isFile() && file.length() > 0);
				System.out.println("File is present: " + file);
			}
		} finally {
			driver.quit();
		}
	}
}
