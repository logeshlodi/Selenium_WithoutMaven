package io.github.logeshlodi.selenium.classic.capabilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Opera in a private window.
 *
 * OperaDriver and OperaOptions were removed in Selenium 4.10. Opera is built on Chromium,
 * so the supported way is ChromeDriver with the path to Opera's program file. This needs Opera
 * installed and a chromedriver that matches Opera's Chromium version, so run it by hand:
 *   ./scripts/run.sh io.github.logeshlodi.selenium.classic.capabilities.OperaPrivateExample "C:/Program Files/Opera/opera.exe"
 */
public class OperaPrivateExample {

	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("Pass the path to Opera's program file, for example \"C:/Program Files/Opera/opera.exe\"");
			return;
		}
		ChromeOptions options = new ChromeOptions();
		options.setBinary(args[0]);
		options.addArguments("--private");

		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			System.out.println(driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
