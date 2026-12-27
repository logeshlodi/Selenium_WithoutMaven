package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Radio buttons: which one is selected, and clicking one unselects the others in its group.
 *
 * Dec 2026: the old practice page is gone, and LeafGround's new radio buttons are drawn by its page
 * framework (isSelected does not work on them), so this uses the plain radio buttons of the web
 * form the Selenium project keeps for practice (www.selenium.dev/selenium/web/web-form.html), live,
 * instead of only a local copy. Local copy: practice-pages/seleniumdev/web-form.html.
 */
public class RadioButtonExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("seleniumdev/web-form.html", "https://www.selenium.dev/selenium/web/web-form.html"));

			// Which of the two is selected when the page opens?
			WebElement button1 = driver.findElement(By.id("my-radio-1"));
			WebElement button2 = driver.findElement(By.id("my-radio-2"));
			System.out.println("First Radio Button is Selected : " + button1.isSelected());
			System.out.println("Second Radio Button is Selected : " + button2.isSelected());
			Check.check(button1.isSelected() != button2.isSelected(), "exactly one of the two is selected by default");

			// Click by id: the other one in the group is no longer selected
			button2.click();
			Check.check(button2.isSelected() && !button1.isSelected(), "'Default radio' is selected after the click, and only it");

			// Click by name: findElement returns the first button of the group
			WebElement firstRadio = driver.findElement(By.name("my-radio"));
			firstRadio.click();
			Check.check(firstRadio.isSelected() && !button2.isSelected(), "the first button of the group is selected after the click");
		} finally {
			driver.quit();
		}
	}
}
