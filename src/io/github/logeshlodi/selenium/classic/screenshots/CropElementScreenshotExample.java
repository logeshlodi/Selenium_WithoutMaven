package io.github.logeshlodi.selenium.classic.screenshots;

import java.io.File;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.io.FileHandler;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.time.Duration;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CropElementScreenshotExample {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();

		//navigate to url
		driver.get("https://demoqa.com");

		driver.manage().window().maximize();

		// Locate the element on the web page
		// demoqa.com changed its layout; the banner image is a stable element on the home page.
		WebElement logo = driver.findElement(By.cssSelector("img.banner-image"));
		// An image has width 0 until it has loaded, and getSubimage cannot crop 0 pixels, so wait for its size.
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> logo.getSize().getWidth() > 0);

		// Get screenshot of the visible part of the web page
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		// Convert the screenshot into BufferedImage
		BufferedImage fullScreen = ImageIO.read(screenshot);

		//Find location of the webelement logo on the page
		Point location = logo.getLocation();

		//Find width and height of the located element logo
		int width = logo.getSize().getWidth();
		int height = logo.getSize().getHeight();

		//cropping the full image to get only the logo screenshot
		BufferedImage logoImage = fullScreen.getSubimage(location.getX(), location.getY(),
				width, height);
		ImageIO.write(logoImage, "png", screenshot);

		// Open the current date and time
		String timestamp = new SimpleDateFormat("dd_MMM_yyyy__hh_mm_ss").format(new Date());
		String extension = ".png";

		//Save cropped Image at destination location physically.
		//FileUtils class comes from common.io need to include separately for this feature
		FileHandler.copy(screenshot, new File("screenshots/CropParticularElement_"+timestamp+extension));

		driver.quit();


	}

}
