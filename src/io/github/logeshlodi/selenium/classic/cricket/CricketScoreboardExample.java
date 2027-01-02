package io.github.logeshlodi.selenium.classic.cricket;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.logeshlodi.selenium.support.Check;
import io.github.logeshlodi.selenium.support.PracticePages;

/**
 * Steps 2 to 6 of the worked example: the live cricket scoreboard in a real browser. Chennai
 * Chargers are 182 for 3 after 32 overs, chasing 251; each press of "Bowl next ball" plays the next
 * ball of over 33 (4, 1, 0, 6, 2, 1) after a short delay, like a real score app.
 *
 * <ul>
 * <li>step 2: read the score with locators ({@code data-testid});</li>
 * <li>step 3: bowl a ball and wait for the page, then check that a single swaps the batters;</li>
 * <li>step 4: read the batting card by column name and compare it with {@code testdata/cricket-batters.csv};</li>
 * <li>step 5: choose the other team in a drop-down;</li>
 * <li>step 6: every locator is in the page object {@link ScoreboardPage}.</li>
 * </ul>
 *
 * The page is {@code practice-pages/cricket/scoreboard.html}. It has no live site, so this example
 * always opens the local copy ("offline" in examples.txt, like FlightSearchDatePickerExample).
 * Each scenario opens a fresh copy of the page, so it does not depend on the balls of another.
 * The teams and players are made up. Read it with docs/learning/worked-example-cricket.md.
 *
 * <pre>
 *   ./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.CricketScoreboardExample
 * </pre>
 */
public class CricketScoreboardExample {

	public static void main(String[] args) throws IOException {
		// No System.setProperty needed: Selenium Manager (built into Selenium 4.6+) finds or downloads the right driver.
		WebDriver driver = new ChromeDriver();
		try {
			String url = PracticePages.url("cricket/scoreboard.html");
			ScoreboardPage scoreboard = new ScoreboardPage(driver);

			// Step 2: the score, the overs and what the chase needs
			scoreboard.open(url);
			Check.checkEquals("CHE 182/3", scoreboard.score(), "step 2: the score");
			Check.checkEquals("(32.0 ov)", scoreboard.overs(), "step 2: the overs");
			Check.checkEquals("Need 69 runs from 108 balls", scoreboard.need(), "step 2: what the chase needs");

			// Step 3: a FOUR off the next ball, shown after a wait
			scoreboard.bowlNextBall();
			Check.checkEquals("CHE 186/3", scoreboard.score(), "step 3: the score after a FOUR");
			Check.checkEquals("(32.1 ov)", scoreboard.overs(), "step 3: one ball of the over is gone");
			Check.checkEquals("Need 65 runs from 107 balls", scoreboard.need(), "step 3: what the chase needs now");
			Check.checkEquals("32.1 Pillai to Iyer, FOUR", scoreboard.latestCommentary(), "step 3: the commentary");
			Check.checkEquals("68", scoreboard.battingCell("Rohan Iyer", "R"), "step 3: Rohan Iyer's runs");
			Check.checkEquals("8", scoreboard.battingCell("Rohan Iyer", "4s"), "step 3: Rohan Iyer's fours");

			// Step 3: a single swaps the batters, so the third ball is bowled to Kabir Nair
			scoreboard.open(url).bowlNextBall().bowlNextBall().bowlNextBall();
			Check.checkEquals("CHE 187/3", scoreboard.score(), "step 3: the score after 4, 1 and 0");
			Check.checkEquals("32.3 Pillai to Nair, no run", scoreboard.latestCommentary(),
					"step 3: after the single, Nair faces the next ball");
			Check.checkEquals("38", scoreboard.battingCell("Kabir Nair", "B"), "step 3: Kabir Nair's balls");

			// Step 4: every batter on the card matches the test data (the same file as StrikeRateExample)
			scoreboard.open(url);
			List<String> lines = Files.readAllLines(StrikeRateExample.BATTERS);
			for (String line : lines.subList(1, lines.size())) { // line 1 is the header
				if (line.isBlank()) {
					continue;
				}
				String[] cells = line.split(",");
				String batter = cells[0];
				Check.checkEquals(cells[1], scoreboard.battingCell(batter, "R"), "step 4: " + batter + "'s runs");
				Check.checkEquals(cells[2], scoreboard.battingCell(batter, "B"), "step 4: " + batter + "'s balls");
				Check.checkEquals(cells[3], scoreboard.battingCell(batter, "SR"), "step 4: " + batter + "'s strike rate");
			}

			// Step 5: the drop-down shows the other team's squad
			List<String> squad = scoreboard.squadOf("Mumbai Mavericks");
			System.out.println("Mumbai Mavericks: " + squad);
			Check.checkEquals(5, squad.size(), "step 5: the squad has five players");
			Check.check(squad.contains("Sanjay Pillai"), "step 5: the squad includes Sanjay Pillai");
			Check.check(!squad.contains("Rohan Iyer"), "step 5: the squad does not include Rohan Iyer");
		} finally {
			driver.quit();
		}
	}
}
