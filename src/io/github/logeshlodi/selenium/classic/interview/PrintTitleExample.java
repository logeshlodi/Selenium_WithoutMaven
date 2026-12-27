package io.github.logeshlodi.selenium.classic.interview;

import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Interview question: "Get the page title without driver.getTitle()." Answer: JavaScript.
 * Live site: letcode.in.
 */
public class PrintTitleExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		try {
			driver.get("https://letcode.in/");
			Object title = driver.executeScript("return document.title");
			System.out.println("Title from JavaScript: " + title);
			System.out.println("Title from getTitle(): " + driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
