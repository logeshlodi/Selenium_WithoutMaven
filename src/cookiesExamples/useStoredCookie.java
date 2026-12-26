package cookiesExamples;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.Check;

/**
 * Reuses the cookies that ReadCookieDetails saved, to open a logged-in page without the login form.
 * When there are no saved cookies yet, or they have expired, it runs ReadCookieDetails first.
 *
 * Two bugs from the first version are fixed:
 * - Cookies were added before opening the site. Browsers only accept a cookie for the site you are on,
 *   so you must open the domain first, add the cookies, then go to the page.
 * - Every cookie got "now" as its expiry date, which made it expire straight away.
 *
 * Dec 2026: runs on the live Sauce Demo shop (www.saucedemo.com) instead of only a local page.
 * Its products page opens only with the "session-username" cookie, so the check shows that the
 * stored cookie logged the new browser in. Sauce Demo's cookie lasts 10 minutes.
 * Local copy: practice-pages/saucedemo/.
 */
public class useStoredCookie {

	public static void main(String[] args) throws IOException {
		if (!savedCookiesStillValid()) {
			System.out.println("No saved cookies that are still valid in " + ReadCookieDetails.COOKIE_FILE
					+ ". Running ReadCookieDetails first.");
			ReadCookieDetails.main(args);
		}

		WebDriver driver = new ChromeDriver(ReadCookieDetails.withoutPasswordManager());
		try {
			// 1. Open the site so the browser is on the cookies' domain.
			driver.get(ReadCookieDetails.shop(""));

			// 2. Remove the fresh cookies the site just gave this new browser, then add each saved cookie.
			//    Otherwise the site sees two session cookies and may read the new, logged-out one.
			driver.manage().deleteAllCookies();
			try (BufferedReader reader = new BufferedReader(new FileReader(ReadCookieDetails.COOKIE_FILE))) {
				String line;
				while ((line = reader.readLine()) != null) {
					String[] parts = line.split(";", -1);
					String name = parts[0];
					String value = parts[1];
					String domain = parts[2];
					String path = parts[3];
					Date expiry = parts[4].equals("null") ? null : new Date(Long.parseLong(parts[4]));
					boolean isSecure = Boolean.parseBoolean(parts[5]);

					Cookie ck = new Cookie(name, value, domain, path, expiry, isSecure);
					driver.manage().addCookie(ck);
					System.out.println("Added cookie " + name);
				}
			}

			// 3. Open the logged-in page directly.
			driver.get(ReadCookieDetails.shop("inventory.html"));
			String heading = new WebDriverWait(driver, Duration.ofSeconds(15))
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='title']"))).getText();
			System.out.println("Page heading: " + heading);
			Check.checkEquals("Products", heading, "the stored cookies opened the products page without the login form");
		} finally {
			driver.quit();
		}
	}

	/** True when the file exists and none of its cookies has expired. */
	private static boolean savedCookiesStillValid() throws IOException {
		if (!ReadCookieDetails.COOKIE_FILE.isFile()) {
			return false;
		}
		long now = System.currentTimeMillis() + 60_000; // a minute to spare
		return Files.readAllLines(ReadCookieDetails.COOKIE_FILE.toPath()).stream()
				.map(line -> line.split(";", -1)[4])
				.allMatch(expiry -> expiry.equals("null") || Long.parseLong(expiry) > now);
	}
}
