package io.github.logeshlodi.selenium.classic.shadowdom;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Shadow DOM the classic way: get a host's shadow root with {@code getShadowRoot()} (Selenium 4),
 * search inside it with CSS, and compare with the light DOM and with JavaScript.
 *
 * <p>Part 1 clicks a check box that exists only inside a custom element's shadow root, and shows
 * that a search from the page ({@code driver.findElements}) does not find it. Part 2 reads a slot:
 * the text a page puts into a component from outside.
 *
 * <p>Checks the check box's state before and after the click, that the page-level search finds
 * nothing, and the slotted text, read two ways.
 *
 * <p>Dec 2026 (control coverage): new program. Live pages (the default):
 * {@code www.selenium.dev/selenium/web/shadowRootPage.html} (Selenium's own test page) and
 * {@code the-internet.herokuapp.com/shadowdom}; local copies ({@code -Dpages=local}) in
 * {@code practice-pages/seleniumdev} and {@code practice-pages/theinternet}. Shadow roots need
 * CSS selectors: XPath does not work inside them.
 */
public class ShadowRootExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;

			// Part 1: a check box inside a shadow root
			driver.get(PracticePages.page("seleniumdev/shadowRootPage.html", "https://www.selenium.dev/selenium/web/shadowRootPage.html"));
			WebElement host = driver.findElement(By.cssSelector("custom-checkbox-element"));
			SearchContext shadowRoot = host.getShadowRoot();
			WebElement shadowBox = shadowRoot.findElement(By.cssSelector("input[type='checkbox']"));
			Check.check(shadowBox.isDisplayed() && !shadowBox.isSelected(), "the check box in the shadow root is shown and not ticked");
			shadowBox.click();
			Check.check(shadowBox.isSelected(), "clicking it ticked it");

			// A normal search from the page does not look inside shadow roots
			List<WebElement> fromPage = driver.findElements(By.cssSelector("custom-checkbox-element input"));
			Check.check(fromPage.isEmpty(), "driver.findElements does not see the check box inside the shadow root");

			// The JavaScript way, from before Selenium 4
			Boolean ticked = (Boolean) js.executeScript(
					"return arguments[0].shadowRoot.querySelector('input').checked;", host);
			Check.check(Boolean.TRUE.equals(ticked), "JavaScript through shadowRoot sees the same ticked box");

			// Part 2: a slot, filled from outside the component
			driver.get(PracticePages.page("theinternet/shadowdom.html", "https://the-internet.herokuapp.com/shadowdom"));
			List<WebElement> paragraphs = driver.findElements(By.tagName("my-paragraph"));
			Check.checkEquals(2, paragraphs.size(), "two my-paragraph components");
			WebElement slot = paragraphs.getFirst().getShadowRoot().findElement(By.cssSelector("slot[name='my-text']"));
			String slotted = (String) js.executeScript(
					"return arguments[0].assignedNodes().map(node => node.textContent.trim()).join(' ');", slot);
			Check.checkEquals("Let's have some different text!", slotted, "the slot shows the text the page put in");
			String fromLightDom = paragraphs.getFirst().findElement(By.cssSelector("[slot='my-text']")).getText();
			Check.checkEquals(slotted, fromLightDom, "the same text, read from the light DOM");
		} finally {
			driver.quit();
		}
	}
}
