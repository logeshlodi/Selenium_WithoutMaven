package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CustomDropDownExample {

	public static void main(String[] args) {
		
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// driver.findElementById("fruits")
		WebElement fruitsElement = driver.findElement(By.cssSelector("#fruits"));
		Select fruitsDropDown = new Select(fruitsElement);
		fruitsDropDown.selectByVisibleText("Apple");
		fruitsDropDown.selectByVisibleText("Banana");
		System.out.println(fruitsDropDown.isMultiple());
		List<WebElement> allFruits = fruitsDropDown.getOptions();
		allFruits.forEach(i -> System.out.println(i.getText()));

		WebElement countryElement = driver.findElement(By.id("country"));
		Select countryDropDown = new Select(countryElement);
		countryDropDown.selectByValue("India");
		WebElement selectedCountry = countryDropDown.getFirstSelectedOption();
		System.out.println(selectedCountry.getText());

		WebElement heroesElement = driver.findElement(By.id("superheros"));
		Select heroesDropDown = new Select(heroesElement);
		boolean heroesAllowMultiple = heroesDropDown.isMultiple();
		System.out.println("Is Multiple? " + heroesAllowMultiple);
		heroesDropDown.selectByIndex(1);
		heroesDropDown.selectByValue("bt");
		// TODO: loops
		List<WebElement> selectedHeroes = heroesDropDown.getAllSelectedOptions();
		for (WebElement hero : selectedHeroes) {
			System.out.println(hero.getText());
		}

		heroesDropDown.deselectByIndex(1);

		// myFruits.deselectByVisibleText("Banana");

		// bootStrap dd

		driver.get("https://semantic-ui.com/modules/dropdown.html");
		driver.findElement(By.xpath("(//div[contains(@class,'ui selection')])[1]")).click();
		driver.findElement(By.xpath("(//div[text()='Male'])[1]")).click();
		driver.quit();
	}

}
