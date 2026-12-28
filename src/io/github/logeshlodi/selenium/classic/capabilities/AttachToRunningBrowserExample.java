package io.github.logeshlodi.selenium.classic.capabilities;

import java.io.IOException;
import java.net.ServerSocket;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Attaches Selenium to a Chrome window that is already open, for example to continue
 * after logging in by hand.
 *
 * With your own Chrome:
 * 1. Close Chrome, then start it with a debugging port and a separate profile folder:
 *      chrome --remote-debugging-port=9222 --user-data-dir=/tmp/chrome-debug
 *    (Windows: "C:\Program Files\Google\Chrome\Application\chrome.exe" --remote-debugging-port=9222 --user-data-dir=C:\chrome-debug)
 * 2. Run this example with that port: ./scripts/run.sh io.github.logeshlodi.selenium.classic.capabilities.AttachToRunningBrowserExample 9222
 *    Your Chrome stays open afterwards: it was yours before the example started.
 *
 * With no port, the example first starts a Chrome with a debugging port itself (the stand-in for
 * the one you would start by hand), attaches a second driver to it, and checks that what the second
 * driver typed shows in the first. Then it closes that Chrome.
 *
 * Fixed: the options were created but never passed to ChromeDriver, so a new browser opened every time.
 * Dec 2026: was "manual" (it needed your Chrome); the stand-in browser lets CI run it. It types into
 * LeafGround's live input page (www.leafground.com/input.xhtml), which replaced the old Edit page;
 * that page's ids are made up by its framework, so each field is found from the heading above it.
 * Local copy: practice-pages/leafground/input.html.
 */
public class AttachToRunningBrowserExample {

	/** The first field after the h5 heading that starts with the given words. */
	static By fieldAfter(String heading) {
		return By.xpath("//h5[starts-with(normalize-space(),'" + heading + "')]/following::input[1]");
	}

	public static void main(String[] args) throws IOException {
		ChromeDriver running = null;
		String port;
		if (args.length > 0) {
			port = args[0];
		} else {
			try (ServerSocket socket = new ServerSocket(0)) {
				port = String.valueOf(socket.getLocalPort()); // a free port
			}
			ChromeOptions firstBrowserOptions = new ChromeOptions();
			firstBrowserOptions.addArguments("--remote-debugging-port=" + port);
			running = new ChromeDriver(firstBrowserOptions);
			System.out.println("Started a Chrome with its debugging port at 127.0.0.1:" + port);
		}

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("debuggerAddress", "127.0.0.1:" + port);
		ChromeDriver driver = new ChromeDriver(options);
		try {
			// The Capabilities interface describes the session (DesiredCapabilities is the Selenium 3 way).
			Capabilities capabilities = driver.getCapabilities();
			Map<String, Object> map = capabilities.asMap();
			map.forEach((key, value) -> System.out.println("Key " + key + " Value " + value));

			driver.get(PracticePages.page("leafground/input.html", "https://www.leafground.com/input.xhtml"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement email = driver.findElement(fieldAfter("Type email and Tab"));
			email.sendKeys("learner@example.com" + Keys.TAB);

			WebElement appendText = driver.findElement(fieldAfter("Append Country to this City"));
			appendText.sendKeys(" India" + Keys.TAB);
			Check.check(String.valueOf(appendText.getDomProperty("value")).endsWith(" India"), "the attached driver typed into the page");

			// The rest of the first version's steps, on the same page (restored from the old version, December 2026)
			WebElement retrieveTextField = driver.findElement(fieldAfter("Retrieve the typed text"));
			System.out.println("Get the Text in Textbox : " + retrieveTextField.getDomProperty("value"));

			WebElement clearTextField = driver.findElement(fieldAfter("Clear the typed text"));
			clearTextField.clear();
			Check.checkEquals("", clearTextField.getDomProperty("value"), "the attached driver cleared the field");

			WebElement disabledTextField = driver.findElement(fieldAfter("Verify if text box is disabled"));
			System.out.println("Text Disable is : " + disabledTextField.isEnabled());

			if (running != null) {
				String seenByFirst = running.findElement(fieldAfter("Type email and Tab")).getDomProperty("value");
				Check.checkEquals("learner@example.com", seenByFirst,
						"the e-mail typed by the attached driver shows in the Chrome that was already running");
			}
		} finally {
			if (running != null) {
				// Our own stand-in browser: close it. Your own Chrome (a port was given) is left open.
				try {
					driver.quit();
				} finally {
					running.quit();
				}
			}
		}
	}
}
