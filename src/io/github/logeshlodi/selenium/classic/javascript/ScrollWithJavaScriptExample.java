package io.github.logeshlodi.selenium.classic.javascript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Five ways to scroll with JavaScript: to a position, by an amount, to the bottom, to the top and to an element.
 *
 * Dec 2026: runs on the live forms tutorial page it was written for (www.echoecho.com/htmlforms11.htm)
 * instead of only a local long page. The 3-second sleeps between the steps became a print and a
 * check of window.scrollY after each one. Local copy: practice-pages/echoecho/htmlforms11.html.
 */
public class ScrollWithJavaScriptExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("echoecho/htmlforms11.html", "http://www.echoecho.com/htmlforms11.htm"));
			JavascriptExecutor executor = (JavascriptExecutor) driver;

			// Scroll to some position, both scroll & scrollTo work the same: x,y here y is 450
			executor.executeScript("window.scroll(0,450)");
			Check.check(position(executor, "scroll(0,450)") == 450, "scroll(0,450) went to 450");

			// scrollBy moves by an amount; negative is used to scroll up
			executor.executeScript("window.scrollBy(0,-450)");
			Check.check(position(executor, "scrollBy(0,-450)") == 0, "scrollBy(0,-450) went back up to 0");

			// Scrolling to the bottom of the page
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight)");
			long bottom = position(executor, "bottom");
			Check.check(bottom > 450, "scrollTo the bottom went past 450 (" + bottom + ")");

			// Scrolling to the top of the page
			executor.executeScript("window.scroll(0,0)");
			Check.check(position(executor, "top") == 0, "scroll(0,0) went to the top");

			// Scroll to where an element is
			WebElement link = driver.findElement(By.linkText("online tool"));
			executor.executeScript("arguments[0].scrollIntoView(true)", link);
			Check.check(position(executor, "scrollIntoView") > 0, "scrollIntoView scrolled down to the link");
		} finally {
			driver.quit();
		}
	}

	private static long position(JavascriptExecutor executor, String step) {
		long scrollY = Math.round(((Number) executor.executeScript("return window.scrollY")).doubleValue());
		System.out.println(step + ": window.scrollY = " + scrollY);
		return scrollY;
	}
}
