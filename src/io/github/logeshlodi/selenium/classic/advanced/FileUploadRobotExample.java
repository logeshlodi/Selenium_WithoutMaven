package io.github.logeshlodi.selenium.classic.advanced;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Uploading a file.
 *
 *   Way 1 (default, recommended): sendKeys the file's full path to the <input type="file">.
 *         No dialog opens, so it works headless, on Selenium Grid and in CI.
 *   Way 2: click the button, then paste the path into the operating system's file dialog with the Robot class.
 *         Only works on a visible desktop and is easily broken by focus changes. Run it with: ... FileUploadRobotExample 2
 *
 * Dec 2026: uses the live upload page of the-internet.herokuapp.com (kept by Sauce Labs for
 * practice) instead of only a local copy. The program chooses the file but does not press Upload,
 * so nothing of yours is sent to a public site; it checks the file field's value instead.
 * On Linux (GTK) way 2 first presses Ctrl+L to get the dialog's "type a file name" box.
 * Local copy: practice-pages/theinternet/upload.html.
 */
public class FileUploadRobotExample {

	public static void main(String[] args) throws AWTException, InterruptedException {
		int way = args.length > 0 ? Integer.parseInt(args[0]) : 1;
		// A small file kept in this repo, so the example works on every machine.
		String file = new File("testdata/upload-sample.txt").getAbsolutePath();

		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/upload.html", "https://the-internet.herokuapp.com/upload"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement fileUpload = driver.findElement(By.id("file-upload"));

			if (way == 1) {
				fileUpload.sendKeys(file);
			} else {
				new Actions(driver).moveToElement(fileUpload).click().perform();
				Thread.sleep(2000); // the dialog belongs to the operating system, so Selenium cannot wait for it

				// StringSelection holds the text; put it on the clipboard, paste with Ctrl+V and press Enter.
				Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(file), null);
				Robot robot = new Robot();
				if (System.getProperty("os.name").toLowerCase().contains("linux")) {
					robot.keyPress(KeyEvent.VK_CONTROL); // GTK file dialog: Ctrl+L opens the "type a file name" box
					robot.keyPress(KeyEvent.VK_L);
					robot.keyRelease(KeyEvent.VK_L);
					robot.keyRelease(KeyEvent.VK_CONTROL);
					Thread.sleep(500);
				}
				robot.keyPress(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_CONTROL);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.keyRelease(KeyEvent.VK_ENTER);
				Thread.sleep(2000);
			}

			// Browsers show the chosen file as C:\fakepath\<name>, whatever the real folder is
			String chosen = String.valueOf(fileUpload.getDomProperty("value"));
			System.out.println("File field holds: " + chosen);
			Check.check(chosen.endsWith("upload-sample.txt"), "the file field received upload-sample.txt");
		} finally {
			driver.quit();
		}
	}
}
