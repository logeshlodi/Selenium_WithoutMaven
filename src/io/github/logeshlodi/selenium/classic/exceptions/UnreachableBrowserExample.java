package io.github.logeshlodi.selenium.classic.exceptions;

import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * What happens when Selenium cannot reach the browser or the Grid.
 *
 * The first version started Internet Explorer without its driver. Internet Explorer is retired, and
 * Selenium 4 reports "cannot reach" problems as SessionNotCreatedException when the session starts
 * (UnreachableBrowserException is now only seen if the browser disappears mid-test).
 * This example points RemoteWebDriver at a Grid address where nothing is running.
 * It needs no browser, so it runs anywhere.
 */
public class UnreachableBrowserExample {

	public static void main(String[] args) throws MalformedURLException {
		try {
			WebDriver driver = new RemoteWebDriver(URI.create("http://localhost:4499").toURL(), new ChromeOptions());
			driver.quit();
			throw new AssertionError("Expected SessionNotCreatedException, but a session started");
		} catch (SessionNotCreatedException e) {
			System.out.println("Got the expected " + e.getClass().getSimpleName() + ": " + e.getRawMessage());
		}
	}
}
