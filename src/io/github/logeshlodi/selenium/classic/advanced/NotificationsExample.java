package io.github.logeshlodi.selenium.classic.advanced;

import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * The "Show notifications? Allow / Block" question. It is drawn by the browser, not the page, so
 * Selenium cannot click it; answer it before it is asked, with a Chrome preference
 * ({@code profile.default_content_setting_values.notifications}: 1 allows, 2 blocks). Compare {@code capabilities.ChromeIncognitoExample}.
 *
 * <p>Starts Chrome twice: once blocking notifications, once allowing them, and checks what the
 * page sees ({@code Notification.permission}: "denied", then "granted"), and that with
 * permission a page can show one.
 *
 * <p>Dec 2026 (control coverage): new program. Notifications belong to a site, so it needs one:
 * {@code the-internet.herokuapp.com/login} (the default) or its local copy
 * ({@code -Dpages=local}). It shows one made-up notification and nothing else.
 */
public class NotificationsExample {

	public static void main(String[] args) {
		String page = PracticePages.page("theinternet/login.html", "https://the-internet.herokuapp.com/login");
		Check.checkEquals("denied", permissionWith(2, page, false), "with notifications blocked the page is told 'denied'");
		Check.checkEquals("granted", permissionWith(1, page, true), "with notifications allowed the page is told 'granted'");
	}

	/** Starts Chrome with the notification setting, opens the page and returns what it sees. */
	private static String permissionWith(int setting, String page, boolean showOne) {
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", Map.of("profile.default_content_setting_values.notifications", setting));
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get(page);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			String permission = (String) js.executeScript("return Notification.permission;");
			System.out.println("Setting " + setting + ": Notification.permission is " + permission);
			if (showOne) {
				Object shown = js.executeScript(
						"const note = new Notification('Practice', {body: 'Hello from Selenium'});"
								+ "return note.title;");
				Check.checkEquals("Practice", shown, "the page could show a notification");
			}
			return permission;
		} finally {
			driver.quit();
		}
	}
}
