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
 * Check boxes: is one ticked, tick one, untick the ticked ones, tick all.
 *
 * Dec 2026: the old practice page is gone, and LeafGround's new check boxes are drawn by its page
 * framework (isSelected does not work on them), so this uses the plain check boxes of the web form
 * the Selenium project keeps for practice (www.selenium.dev/selenium/web/web-form.html), live,
 * instead of only a local copy. The program checks each step. Local copy: practice-pages/seleniumdev/web-form.html.
 */
public class CheckBoxExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("seleniumdev/web-form.html", "https://www.selenium.dev/selenium/web/web-form.html"));

			// Is the check box ticked when the page opens?
			WebElement checked = driver.findElement(By.id("my-check-1"));
			System.out.println("Checkbox is Selected or not : " + checked.isSelected());
			Check.check(checked.isSelected(), "'Checked checkbox' is ticked when the page opens");

			// Tick one
			WebElement unchecked = driver.findElement(By.id("my-check-2"));
			Check.check(!unchecked.isSelected(), "'Default checkbox' is not ticked when the page opens");
			unchecked.click();
			Check.check(unchecked.isSelected(), "'Default checkbox' is ticked after the click");

			// Untick the ticked ones
			List<WebElement> group = driver.findElements(By.name("my-check"));
			for (WebElement checkbox : group) {
				if (checkbox.isSelected()) {
					checkbox.click();
				}
			}
			Check.check(group.stream().noneMatch(WebElement::isSelected), "no box in the group is ticked");

			// Tick all
			for (WebElement checkbox : group) {
				checkbox.click();
			}
			Check.check(group.size() == 2 && group.stream().allMatch(WebElement::isSelected), "all " + group.size() + " boxes are ticked");
		} finally {
			driver.quit();
		}
	}
}
