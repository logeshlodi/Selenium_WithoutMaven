package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Buttons: click one, and read whether it is enabled, where it is, its colour and its size.
 *
 * Dec 2026: LeafGround replaced its old Button page with www.leafground.com/button.xhtml, which has
 * the same tasks; this now uses that live page instead of only a local copy. Its ids are made up by
 * the page's framework, so each button is found from the heading above it. The program checks
 * every answer. Local copy: practice-pages/leafground/button.html.
 */
public class ButtonExample {

	/** The first button after the h5 heading that starts with the given words. */
	static By buttonAfter(String heading) {
		return By.xpath("//h5[starts-with(normalize-space(),'" + heading + "')]/following::button[1]");
	}

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("leafground/button.html", "https://www.leafground.com/button.xhtml"));

			// Click Button: it opens the dashboard, so the title changes
			String titleBefore = driver.getTitle();
			driver.findElement(buttonAfter("Click and Confirm title")).click();
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> !titleBefore.equals(webDriver.getTitle()));
			System.out.println("Title after the click : " + driver.getTitle());
			Check.check(!driver.getTitle().equals(titleBefore), "the button opened another page (" + driver.getTitle() + ")");
			driver.navigate().back();

			// Enabled or not
			WebElement disabled = driver.findElement(buttonAfter("Confirm if the button is disabled"));
			System.out.println("Button is enabled : " + disabled.isEnabled());
			Check.check(!disabled.isEnabled(), "the 'Disabled' button is disabled");

			// Get Position
			Point position = driver.findElement(buttonAfter("Find the position of the Submit button")).getLocation();
			System.out.printf("X Value is : %d  Y Value is : %d%n", position.getX(), position.getY());
			Check.check(position.getX() >= 0 && position.getY() >= 0, "the button has a place on the page");

			// Get Color: the browser always answers in rgb() or rgba()
			String color = driver.findElement(buttonAfter("Find the Save button color")).getCssValue("background-color");
			System.out.println("Color of the Button : " + color);
			Check.check(color.matches("rgba?\\(.*\\)"), "the button's background colour is a CSS colour: " + color);

			// Get Size; getRect() gives the place and the size in one call
			WebElement buttonSize = driver.findElement(buttonAfter("Find the height and width of this button"));
			Dimension size = buttonSize.getSize();
			System.out.printf("Height is : %d  Width is : %d%n", size.getHeight(), size.getWidth());
			Check.check(size.getWidth() > 0 && size.getHeight() > 0, "the button has a size: " + size);
			Check.check(buttonSize.getRect().getDimension().equals(size), "getRect() has the same size as getSize()");
		} finally {
			driver.quit();
		}
	}
}
