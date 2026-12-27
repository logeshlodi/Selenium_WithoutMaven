package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * CASE 1: a tooltip that is just the element's title attribute: read the attribute, no hovering needed.
 *
 * Dec 2026: the blog page it was written for no longer has its tooltip, so this uses jQuery UI's
 * own live tooltip demo (jqueryui.com/resources/demos/tooltip/default.html), whose tooltips come
 * from title attributes, instead of only a local copy. getAttribute became getDomAttribute.
 * Local copy: practice-pages/jqueryui/tooltip-default.html.
 */
public class TooltipTitleAttributeExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("jqueryui/tooltip-default.html", "https://jqueryui.com/resources/demos/tooltip/default.html"));

			String tooltip = driver.findElement(By.id("age")).getDomAttribute("title");
			System.out.println("Tooltip Present is : " + tooltip);
			Check.checkEquals("We ask for your age only for statistical purposes.", tooltip, "the field's tooltip text is in title");

			String linkTooltip = driver.findElement(By.linkText("Tooltips")).getDomAttribute("title");
			System.out.println("Link tooltip is : " + linkTooltip);
			Check.checkEquals("That's what this widget is", linkTooltip, "the link's tooltip text is in title");
		} finally {
			driver.quit();
		}
	}
}
