package cookiesExamples;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import support.PracticePages;

/**
 * Reuses the cookies that ReadCookieDetails saved, to open a logged-in page without the login form.
 * Run ReadCookieDetails first.
 *
 * Two bugs from the first version are fixed:
 * - Cookies were added before opening the site. Browsers only accept a cookie for the site you are on,
 *   so you must open the domain first, add the cookies, then go to the page.
 * - Every cookie got "now" as its expiry date, which made it expire straight away.
 */
public class useStoredCookie {

	public static void main(String[] args) throws IOException {
		File file = new File("output/Cookies.data");
		if (!file.isFile()) {
			throw new IllegalStateException("Run cookiesExamples.ReadCookieDetails first, it creates " + file);
		}

		WebDriver driver = new ChromeDriver();
		try {
			// 1. Open the site so the browser is on the cookies' domain.
			driver.get(PracticePages.url("login.html"));

			// 2. Remove the fresh cookies the site just gave this new browser, then add each saved cookie.
			//    Otherwise the site sees two session cookies and may read the new, logged-out one.
			driver.manage().deleteAllCookies();
			try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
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
			driver.get(PracticePages.url("secure.html"));
			String heading = driver.findElement(By.tagName("h2")).getText();
			System.out.println("Page heading: " + heading);
			if (!heading.contains("Secure Area")) {
				throw new AssertionError("Stored cookies did not log us in; page heading is " + heading);
			}
		} finally {
			driver.quit();
		}
	}
}
