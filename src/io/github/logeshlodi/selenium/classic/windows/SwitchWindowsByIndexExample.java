package io.github.logeshlodi.selenium.classic.windows;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Opens a link in a new window, switches between the windows, closes one and carries on.
 *
 * The LetCode windows page this was written for is no longer online, so it now uses
 * the-internet.herokuapp.com/windows ("Click Here" opens a new window). The class name is kept
 * so the learning order stays the same.
 */
public class SwitchWindowsByIndexExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.manage().window().maximize();
			driver.get("https://the-internet.herokuapp.com/windows");

			String firstWindow = driver.getWindowHandle();
			System.out.println("first Window: " + firstWindow);

			driver.findElement(By.linkText("Click Here")).click();
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> webDriver.getWindowHandles().size() == 2);

			Set<String> windowHandles = driver.getWindowHandles();
			System.out.println(windowHandles);
			List<String> windowList = new ArrayList<>(windowHandles);
			windowList.remove(firstWindow);

			driver.switchTo().window(windowList.get(0));
			System.out.println("New window: " + driver.getCurrentUrl());

			driver.switchTo().window(firstWindow);
			System.out.println("Back on first: " + driver.getCurrentUrl());
			driver.close();

			// After close() the driver points at a closed window; switch to one that is still open.
			driver.switchTo().window(windowList.get(0));
			System.out.println("Still open: " + driver.getCurrentUrl());

			// Selenium 4 can also open a fresh tab itself:
			driver.switchTo().newWindow(WindowType.TAB);
			driver.get("https://the-internet.herokuapp.com/");
			System.out.println("New tab: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
