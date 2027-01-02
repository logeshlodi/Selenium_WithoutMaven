# Worked example: the live cricket scoreboard

Your first real example, one step at a time, on a page you already know how to read: a live cricket
score. About 30 minutes. The teams and players are made up.

- **Page:** [`practice-pages/cricket/scoreboard.html`](../../practice-pages/cricket/scoreboard.html)
- **Test data:** [`testdata/cricket-batters.csv`](../../testdata/cricket-batters.csv)
- **Code:** [`classic/cricket`](../../src/io/github/logeshlodi/selenium/classic/cricket)
- **Run it all:**

```bash
./scripts/build.sh
./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample          # step 1, no browser
./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.CricketScoreboardExample   # steps 2 to 6, Chrome
```

The page has no live site, so both examples always use the local copy, with no internet.
`examples.txt` lists them as `offline`, and the pull-request build runs them on every change.

## The match

Chennai Chargers are chasing 251 against Mumbai Mavericks. After 32 overs they are 182 for 3.
Rohan Iyer (64 off 58 balls) and Kabir Nair (31 off 37) are batting. Sanjay Pillai is about to bowl
over 33. Each press of **Bowl next ball** plays the next ball of that over: 4, 1, 0, 6, 2, 1.

```mermaid
sequenceDiagram
  participant E as CricketScoreboardExample
  participant P as ScoreboardPage (page object)
  participant B as Chrome
  participant S as Scoreboard page
  E->>P: bowlNextBall()
  P->>B: click "Bowl next ball"
  B->>S: click event
  Note over S: 0.8 seconds: "Ball in progress..."
  S-->>B: score 186/3, overs 32.1, commentary "FOUR"
  P->>B: wait until the overs change
  B-->>P: "(32.1 ov)"
  E->>P: score()
  P-->>E: "CHE 186/3"
  E->>E: Check.checkEquals("CHE 186/3", score, ...)
```

## Step 0: test it by hand first

Open the page in a browser (double-click `practice-pages/cricket/scoreboard.html`). Write down what
you expect before you click:

| You do | You expect |
| --- | --- |
| Nothing | `CHE 182/3`, `(32.0 ov)`, `Need 69 runs from 108 balls` |
| Press **Bowl next ball** once | A FOUR: `CHE 186/3`, `(32.1 ov)`, Iyer 68 with 8 fours |
| Press it twice more | A single, then a dot ball to Nair: `CHE 187/3` |
| Choose Mumbai Mavericks | Their five players, with Sanjay Pillai |

This table is a set of **test cases**: what to do and what should happen. The rest of this page
turns each row into code.

## Step 1: check the arithmetic without a browser

A strike rate is runs for every 100 balls: 64 off 58 is `64 × 100 ÷ 58 = 110.3`. That is a rule, not
something only a browser can show, so it gets a plain Java check that runs in a fraction of a second.

[`StrikeRate.java`](../../src/io/github/logeshlodi/selenium/classic/cricket/StrikeRate.java):

```java
return BigDecimal.valueOf(runs * 100L).divide(BigDecimal.valueOf(balls), 1, RoundingMode.HALF_UP);
```

[`StrikeRateExample.java`](../../src/io/github/logeshlodi/selenium/classic/cricket/StrikeRateExample.java)
reads every batter from the CSV file and checks each one, then checks three edge cases a scorer
knows: 0 off 0 balls, two sixes off six balls, and negative runs.

```java
String[] cells = line.split(",");
Check.checkEquals(expected, StrikeRate.of(runs, balls).toString(),
        batter + ": " + runs + " off " + balls + " is a strike rate of " + expected);
```

Run it with no browser at all:
`./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample`.

**Why first:** the fastest, most stable checks are on the rules. Keep the browser for what only a
browser can show.

## Step 2: find things on the page (locators)

A **locator** tells Selenium how to find an element. The score has a `data-testid` attribute that
exists only for tests, so it will not change when someone restyles the page:

```java
private static final By SCORE = By.cssSelector("[data-testid='score']");
```

The example reads it and checks it:

```java
Check.checkEquals("CHE 182/3", scoreboard.score(), "step 2: the score");
```

## Step 3: wait for the next ball (explicit waits)

After the click, the page takes 0.8 seconds to show the ball, like a real score app waiting for the
next update. If the program reads the score at once, it reads the old one and fails. So the page
object waits until the overs change:

```java
driver.findElement(BOWL).click();
wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(OVERS, oversBefore)));
```

The wait checks every half second and moves on the moment the page is ready. Never use
`Thread.sleep(1000)`: it always waits the full second, and fails when the page is slower than that.

Cricket rule inside the example: an odd number of runs swaps the batters' ends. After a FOUR and a
single, the third ball is bowled to Nair, not Iyer. The example opens a fresh page, bowls three
balls and checks the commentary says `32.3 Pillai to Nair, no run`.

## Step 4: read the batting card by column name (tables and test data)

The batting card is an HTML table. `battingCell("Rohan Iyer", "R")` finds the row whose first cell
is the batter's name, and the column whose heading is `R`. If someone adds a column, the example still
works, because it never counts to "the third cell".

The same CSV file as step 1 feeds the browser check, so one file holds the expected scorecard:

```csv
batter,runs,balls,strikeRate
Rohan Iyer,64,58,110.3
```

This is **data-driven testing**: one loop, many rows of data, one `Check passed` line per value.

## Step 5: choose from a drop-down

```java
new Select(driver.findElement(TEAM)).selectByVisibleText(team);
```

`Select` works with a real HTML `<select>`. The example then checks that the squad list has five
players, includes Sanjay Pillai and does not include Rohan Iyer.

## Step 6: hide the locators in a page object

All the locators live in one class,
[`ScoreboardPage.java`](../../src/io/github/logeshlodi/selenium/classic/cricket/ScoreboardPage.java).
The example speaks cricket, not HTML:

```java
scoreboard.open(url).bowlNextBall().bowlNextBall().bowlNextBall();
Check.checkEquals("CHE 187/3", scoreboard.score(), "step 3: the score after 4, 1 and 0");
```

If the page's HTML changes, one class changes, not every example. That is the **page object**
pattern, the base of almost every Selenium framework. It is the one place in this repository where
a helper class is worth it: the other examples keep everything in `main` so one file shows one idea.

## Break it on purpose

Each change below makes a check fail. Make it, run `./scripts/build.sh` if you
changed Java, run the example, read the `Check failed` line, then put it back.

1. In the CSV file, change Rohan Iyer's runs from 64 to 65. Both examples fail: `StrikeRateExample`
   on that strike rate, and `CricketScoreboardExample` at step 4, on the runs.
2. In `ScoreboardPage`, delete the two `wait.until` lines in `bowlNextBall()`. Step 3 reads the old score.
3. In the page's script, change the first ball of the over from `4` to `6`. Step 3's score check fails.

## What you used, and where it is taught

| Step | Idea | Chapter |
| --- | --- | --- |
| 1 | A check without a browser, test data from a file | [Chapter 0](00-start-from-zero.md), [Chapter 5](05-beyond-the-browser.md) |
| 2 | Locators | [Chapter 2](02-elements-and-waits.md) |
| 3 | Explicit waits | [Chapter 2](02-elements-and-waits.md) |
| 4 | Tables, data-driven checks | [Chapter 4](04-real-pages.md) |
| 5 | Drop-downs | [Chapter 2](02-elements-and-waits.md) |
| 6 | Page objects | [Chapter 5](05-beyond-the-browser.md) and the [enterprise notes](../enterprise-notes.md) |
