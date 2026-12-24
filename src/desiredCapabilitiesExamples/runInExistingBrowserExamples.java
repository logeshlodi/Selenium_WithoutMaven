package desiredCapabilitiesExamples;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import support.PracticePages;

/**
 * Attaches Selenium to a Chrome window that is already open, for example to continue
 * after logging in by hand.
 *
 * 1. Close Chrome, then start it with a debugging port and a separate profile folder:
 *      chrome --remote-debugging-port=9222 --user-data-dir=/tmp/chrome-debug
 *    (Windows: "C:\Program Files\Google\Chrome\Application\chrome.exe" --remote-debugging-port=9222 --user-data-dir=C:\chrome-debug)
 * 2. Run this example. Pass a different port as the first argument if you used one.
 *
 * Fixed: the options were created but never passed to ChromeDriver, so a new browser opened every time.
 */
public class runInExistingBrowserExamples {

	public static void main(String[] args) {
		String port = args.length > 0 ? args[0] : "9222";
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("debuggerAddress", "localhost:" + port);
		ChromeDriver driver = new ChromeDriver(options);

		// The Capabilities interface describes the session (DesiredCapabilities is the Selenium 3 way).
		Capabilities capabilities = driver.getCapabilities();
		Map<String, Object> map = capabilities.asMap();
		map.forEach((key, value) -> System.out.println("Key " + key + " Value " + value));

		driver.get(PracticePages.url("edit.html"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("learner@example.com");

		WebElement appendText = driver.findElement(By.xpath("//input[contains(@value,'Append')]"));
		appendText.sendKeys("Text" + Keys.TAB);

		// Not calling driver.quit(): the browser was yours before the example started, so it stays open.
	}
}
