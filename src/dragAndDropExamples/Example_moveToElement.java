package dragAndDropExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import support.PracticePages;

/**
 * Hovers over a menu so its sub-menu appears, then clicks a sub-menu link.
 * The first version used an electronics store's menu, which has since changed;
 * the local practice-pages/menu.html has the same "MOBILES & TABLETS" menu.
 */
public class Example_moveToElement {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.url("menu.html"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement mobilesMenu = driver.findElement(By.xpath("//*[.='MOBILES & TABLETS']"));

			// Actions handles keyboard and mouse interactions. perform() runs them (build() is optional since Selenium 3).
			new Actions(driver).moveToElement(mobilesMenu).perform();

			driver.findElement(By.linkText("Mobile Accessories")).click();
			System.out.println("Clicked sub-menu, page title is now: " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
