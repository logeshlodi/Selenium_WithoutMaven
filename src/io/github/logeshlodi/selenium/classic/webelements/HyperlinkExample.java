package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Links: click one, read where one goes without clicking it, find a broken link, count the links.
 *
 * Dec 2026: LeafGround replaced its old Link page with www.leafground.com/link.xhtml, which has
 * the same tasks; this now uses that live page instead of only a local copy. getAttribute("href")
 * became getDomAttribute("href"), and the program checks each answer.
 * Local copy: practice-pages/leafground/link.html.
 */
public class HyperlinkExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("leafground/link.html", "https://www.leafground.com/link.xhtml"));
			String linksTitle = driver.getTitle();

			WebElement dashboardLink = driver.findElement(By.partialLinkText("Go to Dashboard"));
			dashboardLink.click();
			System.out.println("Opened : " + driver.getTitle());
			Check.check(!driver.getTitle().equals(linksTitle), "'Go to Dashboard' left the links page");
			driver.navigate().back();

			// Where to navigate, without clicking the hyperlink
			WebElement whereToGoLink = driver.findElement(By.partialLinkText("without clicking me"));
			String whereToNavigate = whereToGoLink.getDomAttribute("href");
			System.out.println(whereToNavigate);
			Check.check(whereToNavigate != null && whereToNavigate.contains("grid"), "the link says where it goes: " + whereToNavigate);

			// Verify a broken link using the title of the page it opens
			driver.findElement(By.partialLinkText("Broken")).click();
			boolean broken = driver.getTitle().contains("404");
			System.out.println(broken ? "Link is broken" : "Link is NOT broken");
			Check.check(broken, "the broken link opens a 404 page");
			driver.navigate().back();

			// Clicking dashboardLink again would throw StaleElementReferenceException: the page was reloaded,
			// so find the link again.
			driver.findElement(By.partialLinkText("Go to Dashboard")).click();
			driver.navigate().back();

			// Find No of Links in web page
			List<WebElement> allLinks = driver.findElements(By.tagName("a"));
			System.out.println("Number of HyperLinks : " + allLinks.size());
			Check.check(allLinks.size() >= 6, "the page has at least the 6 links of its tasks (" + allLinks.size() + ")");
		} finally {
			driver.quit();
		}
	}
}
