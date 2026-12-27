package io.github.logeshlodi.selenium.classic.actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Hovers over an element so a hidden part appears, then clicks a link in that part.
 *
 * Dec 2026: the electronics store's menu of the first version has changed, so this uses the live
 * hovers page of the-internet.herokuapp.com (kept by Sauce Labs for practice): hovering over a
 * picture shows its caption with a "View profile" link. The program checks the caption is hidden
 * before and shown after hovering, and that the link opened the profile page.
 * Local copy: practice-pages/theinternet/hovers.html.
 */
public class MoveToElementExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get(PracticePages.page("theinternet/hovers.html", "https://the-internet.herokuapp.com/hovers"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebElement firstPicture = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
			// By.linkText only finds a link once it shows; this XPath finds it while it is still hidden.
			WebElement profileLink = firstPicture.findElement(By.xpath(".//a[normalize-space()='View profile']"));
			Check.check(!profileLink.isDisplayed(), "the caption is hidden before hovering");

			// Actions handles keyboard and mouse interactions. perform() runs them (build() is optional since Selenium 3).
			new Actions(driver).moveToElement(firstPicture).perform();

			WebElement caption = firstPicture.findElement(By.tagName("h5"));
			Check.check(caption.isDisplayed() && profileLink.isDisplayed(), "hovering showed the caption: " + caption.getText());

			profileLink.click();
			System.out.println("Clicked the caption's link, now on: " + driver.getCurrentUrl());
			Check.check(driver.getCurrentUrl().endsWith("/users/1"), "the link opened the first profile page");
		} finally {
			driver.quit();
		}
	}
}
