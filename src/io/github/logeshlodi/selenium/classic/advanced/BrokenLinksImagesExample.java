package io.github.logeshlodi.selenium.classic.advanced;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Broken images and broken links, two classic interview tasks. An image is broken when the
 * browser could not draw it: its {@code naturalWidth} is 0. A link is broken when its address
 * answers with an error: ask with Java's {@code HttpClient} and read the status code, because
 * Selenium cannot see status codes.
 *
 * <p>Checks that two of the three pictures are broken (and that their files answer 404), and the
 * status code of each link: 200, 301 (a redirect, not followed), 404 and 500.
 *
 * <p>Dec 2026 (control coverage): new program. It uses {@code the-internet.herokuapp.com/broken_images}
 * and {@code /status_codes} (the default), or their local copies in
 * {@code practice-pages/theinternet} ({@code -Dpages=local}); the local page server answers
 * {@code status_codes/<code>} with that status, like the live one.
 */
public class BrokenLinksImagesExample {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		// Redirects are not followed (the default), so a 301 is seen as a 301
		try (HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20)).build()) {
			// Broken images: the browser drew nothing
			driver.get(PracticePages.page("theinternet/broken_images.html", "https://the-internet.herokuapp.com/broken_images"));
			List<WebElement> images = driver.findElements(By.cssSelector(".example img"));
			List<String> broken = new ArrayList<>();
			for (WebElement image : images) {
				boolean drawn = (Boolean) ((JavascriptExecutor) driver).executeScript(
						"return arguments[0].complete && arguments[0].naturalWidth > 0;", image);
				String src = image.getDomProperty("src");
				System.out.println((drawn ? "OK      " : "BROKEN  ") + src);
				if (!drawn) {
					broken.add(src);
				}
			}
			Check.checkEquals(3, images.size(), "three pictures on the page");
			Check.checkEquals(2, broken.size(), "two of them are broken");
			for (String src : broken) {
				Check.checkEquals(404, status(http, src), "the broken picture's file answers 404: " + src);
			}

			// Broken links: ask each address for its status
			driver.get(PracticePages.page("theinternet/status_codes.html", "https://the-internet.herokuapp.com/status_codes"));
			List<Integer> codes = new ArrayList<>();
			for (WebElement link : driver.findElements(By.cssSelector(".example ul li a"))) {
				String href = link.getDomProperty("href");
				int code = status(http, href);
				System.out.println(code + (code >= 400 ? "  BROKEN  " : "  OK      ") + href);
				codes.add(code);
			}
			Check.checkEquals(List.of(200, 301, 404, 500), codes, "the status code of each link");
		} finally {
			driver.quit();
		}
	}

	private static int status(HttpClient http, String address) throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(URI.create(address)).timeout(Duration.ofSeconds(20)).GET().build();
		return http.send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
	}
}
