package io.github.logeshlodi.selenium.classic.capabilities;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.logeshlodi.selenium.support.Check;

/**
 * Opera in a private window.
 *
 * OperaDriver and OperaOptions were removed in Selenium 4.10. Opera is built on Chromium,
 * so the supported way is ChromeDriver with the path to Opera's program file, plus Opera's own
 * driver, operadriver (a chromedriver build that accepts Opera), from
 * github.com/operasoftware/operachromiumdriver/releases. Take the release made for your Opera
 * version (its notes say which); Selenium Manager does not download operadriver.
 *
 * Where it finds them, first match wins:
 *   Opera:       1st argument, -Dopera.binary, OPERA_BINARY, then the usual install folders
 *   operadriver: 2nd argument, -Dopera.driver, OPERA_DRIVER; without one, Selenium looks for a
 *                chromedriver (which must match Opera's Chromium version)
 *   ./scripts/run.sh io.github.logeshlodi.selenium.classic.capabilities.OperaPrivateExample "C:/Users/you/AppData/Local/Programs/Opera/opera.exe" "C:/tools/operadriver.exe"
 *
 * December 2026: was "manual" in examples.txt (CI had no Opera). The live-sites workflow now
 * installs Opera from Opera's apt repository and the matching operadriver
 * (.github/scripts/install-opera.sh) and runs it; the operadriver and the usual install folders
 * were added here for that, and the check that the page opened.
 */
public class OperaPrivateExample {

	public static void main(String[] args) {
		String opera = firstSet(args.length > 0 ? args[0] : null, System.getProperty("opera.binary"), System.getenv("OPERA_BINARY"));
		if (opera == null) {
			opera = installedOpera();
		}
		if (opera == null) {
			System.out.println("Opera not found. Pass the path to Opera's program file, for example \"C:/Program Files/Opera/opera.exe\"");
			System.exit(2);
		}
		ChromeOptions options = new ChromeOptions();
		options.setBinary(opera);
		options.addArguments("--private");
		// operadriver is an older chromedriver build: without this it answers in the old (pre-W3C)
		// protocol and refuses the session with "Missing or invalid capabilities".
		options.setExperimentalOption("w3c", true);

		ChromeDriverService.Builder service = new ChromeDriverService.Builder();
		String operaDriver = firstSet(args.length > 1 ? args[1] : null, System.getProperty("opera.driver"), System.getenv("OPERA_DRIVER"));
		if (operaDriver != null) {
			service.usingDriverExecutable(new File(operaDriver));
		}

		WebDriver driver = new ChromeDriver(service.build(), options);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			System.out.println(driver.getTitle());
			Check.check(!driver.getTitle().isBlank(), "the page opened in Opera: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}

	private static String firstSet(String... values) {
		for (String value : values) {
			if (value != null && !value.isBlank()) {
				return value.strip();
			}
		}
		return null;
	}

	/** Opera's program file in the places its installers use, or null. */
	private static String installedOpera() {
		List<Path> places = new ArrayList<>();
		String localAppData = System.getenv("LOCALAPPDATA");
		if (localAppData != null) {
			places.add(Path.of(localAppData, "Programs", "Opera", "opera.exe"));
		}
		places.add(Path.of("C:/Program Files/Opera/opera.exe"));
		places.add(Path.of("/Applications/Opera.app/Contents/MacOS/Opera"));
		places.add(Path.of("/usr/lib/x86_64-linux-gnu/opera/opera"));
		places.add(Path.of("/usr/bin/opera"));
		for (Path place : places) {
			if (Files.isRegularFile(place)) {
				return place.toString();
			}
		}
		return null;
	}
}
