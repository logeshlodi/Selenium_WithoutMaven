package support;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/** Temporary CI diagnostic: how many click events does one WebElement.click() produce? */
public class ClickProbe {
	public static void main(String[] args) throws Exception {
		for (String browser : new String[] { "chrome", "firefox" }) {
			WebDriver driver = browser.equals("chrome") ? new ChromeDriver() : new FirefoxDriver();
			try {
				driver.get(PracticePages.url("probe.html"));
				driver.findElement(By.id("b")).click();
				Thread.sleep(1500);
				System.out.println("== " + browser + " (no maximize)\n" + driver.findElement(By.id("log")).getText());
				driver.manage().window().maximize();
				driver.get(PracticePages.url("probe.html"));
				driver.findElement(By.id("b")).click();
				Thread.sleep(1500);
				System.out.println("== " + browser + " (maximized)\n" + driver.findElement(By.id("log")).getText());
			} finally {
				driver.quit();
			}
		}
	}
}
