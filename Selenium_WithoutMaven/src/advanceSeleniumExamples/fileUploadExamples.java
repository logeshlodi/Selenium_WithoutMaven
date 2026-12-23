package advanceSeleniumExamples;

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

import support.PracticePages;

/**
 * Uploading a file.
 *
 *   Way 1 (default, recommended): sendKeys the file's full path to the <input type="file">.
 *         No dialog opens, so it works headless, on Selenium Grid and in CI.
 *   Way 2: click the button, then paste the path into the operating system's file dialog with the Robot class.
 *         Only works on a visible desktop and is easily broken by focus changes. Run it with: ... fileUploadExamples 2
 */
public class fileUploadExamples {

	public static void main(String[] args) throws AWTException, InterruptedException {
		int way = args.length > 0 ? Integer.parseInt(args[0]) : 1;
		// A small file kept in this repo, so the example works on every machine.
		String file = new File("testdata/upload-sample.txt").getAbsolutePath();

		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("upload.html"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement fileUpload = driver.findElement(By.name("filename"));

			if (way == 1) {
				fileUpload.sendKeys(file);
			} else {
				new Actions(driver).moveToElement(fileUpload).click().perform();
				Thread.sleep(2000); // the dialog belongs to the operating system, so Selenium cannot wait for it

				// StringSelection holds the text; put it on the clipboard, paste with Ctrl+V and press Enter.
				Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(file), null);
				Robot robot = new Robot();
				robot.keyPress(KeyEvent.VK_CONTROL);
				robot.keyPress(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_V);
				robot.keyRelease(KeyEvent.VK_CONTROL);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.keyRelease(KeyEvent.VK_ENTER);
				Thread.sleep(2000);
			}

			String chosen = driver.findElement(By.id("chosen")).getText();
			System.out.println("Page shows chosen file: " + chosen);
			if (!chosen.equals("upload-sample.txt")) {
				throw new AssertionError("Upload did not pick the file, page shows: '" + chosen + "'");
			}
		} finally {
			driver.quit();
		}
	}
}
