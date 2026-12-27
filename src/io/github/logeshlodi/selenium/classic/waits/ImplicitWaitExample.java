package io.github.logeshlodi.selenium.classic.waits;

import java.time.Duration;
import java.time.LocalTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Implicit wait: every findElement keeps looking for up to this long before it gives up.
 * Also the page load timeout and the script timeout. Do not mix an implicit wait with explicit waits.
 *
 * Dec 2026: the bus booking site of the first version changed its search box, so this uses the
 * live dynamic loading page 2 of the-internet.herokuapp.com (kept by Sauce Labs for practice):
 * after Start, "Hello World!" is added to the page a few seconds later, and findElement waits for
 * it. The program checks that it found it and that it really waited.
 * Local copy: practice-pages/theinternet/dynamic_loading/2.html.
 */
public class ImplicitWaitExample {

	public static void main(String[] args) {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(100));
			driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(100));
			Check.checkEquals(Duration.ofSeconds(30), driver.manage().timeouts().getImplicitWaitTimeout(), "the implicit wait");

			driver.get(PracticePages.page("theinternet/dynamic_loading/2.html", "https://the-internet.herokuapp.com/dynamic_loading/2"));
			driver.findElement(By.xpath("//div[@id='start']/button")).click();

			LocalTime start = LocalTime.now();
			System.out.println("Wait starts at : " + start);
			// "Hello World!" is added a few seconds after Start; the implicit wait covers that gap
			WebElement hello = driver.findElement(By.cssSelector("#finish h4"));
			LocalTime end = LocalTime.now();
			System.out.println("Wait ends at : " + end);

			Check.checkEquals("Hello World!", hello.getText(), "the implicit wait found the element that came later");
			long waited = Duration.between(start, end).toMillis();
			Check.check(waited >= 1000, "findElement waited (" + waited + " ms)");
		} finally {
			driver.quit();
		}
	}
}
