package io.github.logeshlodi.selenium.classic.capabilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/**
 * Starts Microsoft Edge in InPrivate mode. Fixed: the flag is "-inprivate" (the old "InPrivate" did nothing).
 */
public class EdgeInPrivateExample {

	public static void main(String[] args) {
		EdgeOptions options = new EdgeOptions();
		options.addArguments("-inprivate");

		WebDriver driver = new EdgeDriver(options);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			System.out.println(driver.getTitle());
		} finally {
			driver.quit();
		}
	}
}
