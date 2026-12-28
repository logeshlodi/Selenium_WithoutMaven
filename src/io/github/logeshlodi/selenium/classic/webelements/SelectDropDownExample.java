package io.github.logeshlodi.selenium.classic.webelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Drop-downs with the Select class: choose by value, by visible text, by index and by typing,
 * count the options, and a multi-select (select, deselect, read what is selected).
 *
 * Dec 2026: the old practice page is gone, and LeafGround's new drop-downs are drawn by its page
 * framework (Select does not work on them), so this uses two live pages the Selenium project keeps
 * for practice: the web form (www.selenium.dev/selenium/web/web-form.html) for the single
 * drop-down and formPage.html for the multi-select. The program checks each step.
 * Local copies: practice-pages/seleniumdev/web-form.html and formPage.html.
 */
public class SelectDropDownExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(PracticePages.page("seleniumdev/web-form.html", "https://www.selenium.dev/selenium/web/web-form.html"));
			Select dropDown = new Select(driver.findElement(By.name("my-select")));

			// By value
			dropDown.selectByValue("2");
			Check.checkEquals("Two", dropDown.getFirstSelectedOption().getText(), "selectByValue(\"2\")");

			// By visible text
			dropDown.selectByVisibleText("Three");
			Check.checkEquals("Three", dropDown.getFirstSelectedOption().getText(), "selectByVisibleText(\"Three\")");

			// By index: indexes start at zero, so 1 is the second option
			dropDown.selectByIndex(1);
			Check.checkEquals("One", dropDown.getFirstSelectedOption().getText(), "selectByIndex(1)");

			// Count and print the options
			List<WebElement> allOptions = dropDown.getOptions();
			System.out.println("No of Dropdown List : " + allOptions.size());
			for (WebElement option : allOptions) {
				System.out.println("Available Options are :  " + option.getText());
			}
			Check.checkEquals(4, allOptions.size(), "the drop-down has a prompt and three options");

			// Choose by typing, as a user would with the keyboard
			WebElement typedDropDown = driver.findElement(By.name("my-select"));
			typedDropDown.sendKeys("Two");
			Check.checkEquals("Two", new Select(typedDropDown).getFirstSelectedOption().getText(), "sendKeys(\"Two\") chose Two");

			// Multi-select, on the second page
			driver.get(PracticePages.page("seleniumdev/formPage.html", "https://www.selenium.dev/selenium/web/formPage.html"));
			Select select = new Select(driver.findElement(By.id("multi")));
			for (WebElement option : select.getOptions()) {
				System.out.println("Multi-Select DropDownList Options are : " + option.getText());
			}
			// isMultiple(): only a multi-select allows the steps below
			Check.check(select.isMultiple(), "#multi is a multi-select");
			Check.checkEquals(List.of("Eggs", "Sausages"), texts(select), "selected when the page opens");

			select.deselectAll();
			select.selectByIndex(1); // Ham
			select.selectByValue("sausages");
			select.selectByVisibleText("Onion gravy");
			// getWrappedElement() gives back the <select> element itself (from the first version)
			WebElement wrappedElement = select.getWrappedElement();
			System.out.println("Wrapped element : <" + wrappedElement.getTagName() + "> with " + wrappedElement.findElements(By.tagName("option")).size() + " options");
			Check.checkEquals("select", wrappedElement.getTagName(), "getWrappedElement() is the <select> element");
			System.out.println("First Selected Option is : " + select.getFirstSelectedOption().getText());
			System.out.println("The selected values in the dropdown options are: " + texts(select));
			Check.checkEquals(List.of("Ham", "Sausages", "Onion gravy"), texts(select), "three options selected");

			select.deselectByIndex(2); // Sausages
			select.deselectByVisibleText("Ham");
			System.out.println("The selected values after deselect are: " + texts(select));
			Check.checkEquals(List.of("Onion gravy"), texts(select), "after deselecting Sausages and Ham");

			select.deselectAll();
			Check.check(select.getAllSelectedOptions().isEmpty(), "deselectAll() left nothing selected");
		} finally {
			driver.quit();
		}
	}

	private static List<String> texts(Select select) {
		return select.getAllSelectedOptions().stream().map(WebElement::getText).toList();
	}
}
