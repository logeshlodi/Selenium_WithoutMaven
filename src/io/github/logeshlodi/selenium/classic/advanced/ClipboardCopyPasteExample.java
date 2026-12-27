package io.github.logeshlodi.selenium.classic.advanced;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/*
 * Clicks a page's "copy" button, then reads the operating system clipboard with java.awt and opens
 * the copied address in a new window.
 * Needs a desktop session with a clipboard and a visible browser: your own computer, or a virtual
 * screen (Xvfb) as in CI.
 *
 * Dec 2026: was "manual" (not run by CI). It now runs in the live run on clipboardjs.com, on the
 * virtual screen CI already gives the browser examples. The copy reaches the clipboard a moment
 * after the click, so the program waits for the clipboard to change instead of reading it at once,
 * and checks that the copied address opened. Local copy: practice-pages/clipboardjs/index.html.
 */
public class ClipboardCopyPasteExample {

	public static void main(String[] args) throws UnsupportedFlavorException, IOException {
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.get(PracticePages.page("clipboardjs/index.html", "https://clipboardjs.com/"));
			WebElement button = driver.findElement(By.cssSelector("#example-target button"));
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			String before = clipboardText(clipboard);
			button.click();

			try {
				new FluentWait<>(clipboard)
						.withTimeout(Duration.ofSeconds(10))
						.pollingEvery(Duration.ofMillis(200))
						.until(board -> {
							String clipboardNow = clipboardText(board);
							return clipboardNow != null && !clipboardNow.isBlank() && !clipboardNow.equals(before);
						});
			} catch (TimeoutException e) {
				System.out.println("The clipboard did not change within 10 seconds");
			}
			Object clipboardData = clipboard.getData(DataFlavor.stringFlavor);
			System.out.println("Clipboard holds: " + clipboardData);
			String copied = String.valueOf(clipboardData).strip();
			Check.check(copied.startsWith("http"), "the clipboard holds the address the button copied");

			// Pass the text as an argument instead of building JavaScript from it
			driver.executeScript("window.open(arguments[0])", copied);
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.numberOfWindowsToBe(2));
			List<String> windows = new ArrayList<>(driver.getWindowHandles());
			windows.remove(driver.getWindowHandle());
			driver.switchTo().window(windows.get(0));
			System.out.println("New window: " + driver.getCurrentUrl());
			Check.check(driver.getCurrentUrl().startsWith("http"), "the new window opened the copied address");
		} finally {
			driver.quit();
		}
	}

	/** What the clipboard holds as text, or null when it holds no text (or is busy). */
	private static String clipboardText(Clipboard clipboard) {
		try {
			return (String) clipboard.getData(DataFlavor.stringFlavor);
		} catch (UnsupportedFlavorException | IOException | IllegalStateException e) {
			return null;
		}
	}
}
