package io.github.logeshlodi.selenium.classic.screenshots;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * A practice screenshot of LambdaTest's Selenium Playground, saved with a time stamp in the file
 * name ("img20261228 101500.png"), using Selenium's own FileHandler.copy.
 *
 * Restored from the old version (December 2026): this program was practiceSelenium.SeleniumScreenShot
 * in Selenium_Maven's laptop copy, and learn-selenium-java has it as
 * screenshots.TimestampedScreenshotExample; this repository mirrors that one file for file, so it is
 * here too. The picture goes to screenshots/ (ignored by git) instead of a snaps folder, and the saved
 * file is checked. Live site: lambdatest.com; -Dpages=local opens the copy in practice-pages/lambdatest.
 */
public class TimestampedScreenshotExample {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("lambdatest/selenium-playground.html", "https://www.lambdatest.com/selenium-playground/"));

			File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			String datetime = new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date());
			String extension = ".png";
			File savedFile = new File("screenshots/img" + datetime + extension);

			FileHandler.copy(screenshotFile, savedFile);
			System.out.println("Saved " + savedFile.getAbsolutePath());
			Check.check(savedFile.isFile() && savedFile.length() > 0, "the screenshot was saved: " + savedFile);
		} finally {
			driver.quit();
		}
	}

}
