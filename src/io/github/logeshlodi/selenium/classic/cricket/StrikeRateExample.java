package io.github.logeshlodi.selenium.classic.cricket;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import io.github.logeshlodi.selenium.support.Check;

/**
 * Step 1 of the worked example: check the scoreboard's arithmetic without a browser. Each line of
 * {@code testdata/cricket-batters.csv} is one batter (name, runs, balls, strike rate), so one loop
 * checks five batters; then three edge cases a scorer knows. No browser and no internet, so it
 * runs anywhere in a fraction of a second ("offline" in examples.txt).
 *
 * <pre>
 *   ./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample
 * </pre>
 *
 * The teams and players are made up. Read it with docs/learning/worked-example-cricket.md.
 */
public class StrikeRateExample {

	static final Path BATTERS = Path.of("testdata", "cricket-batters.csv");

	public static void main(String[] args) throws IOException {
		// Test data from a file: the expected scorecard lives in one place, not in the code.
		List<String> lines = Files.readAllLines(BATTERS);
		int checked = 0;
		for (String line : lines.subList(1, lines.size())) { // line 1 is the header
			if (line.isBlank()) {
				continue;
			}
			String[] cells = line.split(",");
			String batter = cells[0];
			int runs = Integer.parseInt(cells[1]);
			int balls = Integer.parseInt(cells[2]);
			String expected = cells[3];
			Check.checkEquals(expected, StrikeRate.of(runs, balls).toString(),
					batter + ": " + runs + " off " + balls + " is a strike rate of " + expected);
			checked++;
		}
		Check.checkEquals(5, checked, "every batter in " + BATTERS + " was checked");

		// Edge cases
		Check.checkEquals("0.0", StrikeRate.of(0, 0).toString(), "0 off 0 balls is 0.0 (no division by zero)");
		Check.checkEquals("200.0", StrikeRate.of(12, 6).toString(), "two sixes off six balls is 200.0");
		boolean refused = false;
		try {
			StrikeRate.of(-1, 10);
		} catch (IllegalArgumentException e) {
			refused = true;
		}
		Check.check(refused, "negative runs are refused");
	}
}
