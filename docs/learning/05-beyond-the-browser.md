# Chapter 5: beyond the browser (roadmap steps 20 to 24)

## About this chapter

- **Read time:** 25 minutes
- **Level:** Intermediate
- **You need first:** [Chapter 4](04-real-pages.md) and the [worked example](worked-example-cricket.md)
- **By the end you can:** use the Robot class, load a browser extension, run every example with one
  command, read a CI run, and explain what a page object, test data and a test framework add

## The big picture

```mermaid
flowchart LR
  EX[examples.txt<br/>every example and its kind] --> RE[run-examples.sh<br/>step 22]
  RE --> J["java -cp bin:lib/* one example"]
  J --> B[Browser]
  J --> R[Robot: the real keyboard and mouse<br/>step 20]
  B --> X[Extensions and special setups<br/>step 21]
  RE --> MD[output/example-results.md]
  MD --> CI[GitHub Actions run summary]
  J --> PO[Page object and test data<br/>worked example, step 24]
  PO --> FW[Next: Maven and JUnit<br/>learn-selenium-java]
```

## Idea: the Robot class (step 20)

### What it is

`java.awt.Robot` is part of Java itself, not Selenium. It presses real keys and moves the real mouse
of the computer, outside the browser.

### Why we need it

Some things are not part of any web page: the operating system's file dialog, a print box, a key the
browser does not pass to the page. Selenium cannot see them; Robot can press keys there.

### Cricket comparison

Selenium is the batter, who can only play balls that come down the pitch. Robot is the groundsman,
who can move things the batter cannot touch, like the sight screen. Useful, but you would not ask
the groundsman to bat.

### In this repository

[`robot/RobotScrollExample.java`](../../src/io/github/logeshlodi/selenium/classic/robot/RobotScrollExample.java)
presses Page Down and Page Up on the real keyboard, then checks the page really scrolled:

```java
robot.keyPress(KeyEvent.VK_PAGE_DOWN);
robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
wait.until(webDriver -> scrollY(js) > 0);
```

Run it offline: `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.robot.RobotScrollExample`.
[`robot/RobotMouseClickExample.java`](../../src/io/github/logeshlodi/selenium/classic/robot/RobotMouseClickExample.java)
works out where a field is on the screen and clicks it with the real mouse.

### Common mistake

Pressing a key and forgetting to release it. The key stays "held down" for the whole computer, not
just the browser. Every `keyPress` needs a `keyRelease`. And do not touch the mouse or keyboard while
a Robot example runs: Robot does not know you are there.

## Idea: extensions and special setups (step 21)

### What it is

A **browser extension** is a small add-on that changes the browser, such as a weather panel.
Selenium 4 can install one from a folder with `installWebExtension`, over **WebDriver BiDi** (a newer,
two-way connection to the browser).

### Why we need it

Some companies build extensions, and some tests need one loaded. Other setups in this step attach to a
Chrome that is already open, or drive Opera through ChromeDriver.

### Cricket comparison

Fitting a helmet camera to a player before the match. The match is the same, but you have to set the
extra kit up before the first ball, not halfway through an over.

### In this repository

[`advanced/WeatherExtensionExample.java`](../../src/io/github/logeshlodi/selenium/classic/advanced/WeatherExtensionExample.java)
installs the small extension in [`extensions/weather-panel`](../../extensions/weather-panel), written for this
repository, and drives its page:

```java
chromeOptions.enableBiDi();
WebExtension weather = driver.installWebExtension(Path.of("extensions", "weather-panel").toAbsolutePath());
driver.get("chrome-extension://" + weather.getId() + "/popup.html");
```

Run it: `./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.WeatherExtensionExample`.
[`capabilities/AttachToRunningBrowserExample.java`](../../src/io/github/logeshlodi/selenium/classic/capabilities/AttachToRunningBrowserExample.java)
attaches to a Chrome you started yourself.

### Common mistake

Following an old tutorial that uses `addExtensions()` with a `.crx` file. Google Chrome 137 and newer
ignore it, so the extension never loads and no error says why. The class comment explains both ways.

## Idea: running everything, and CI (step 22)

### What it is

[`scripts/run-examples.sh`](../../scripts/run-examples.sh) reads [`examples.txt`](../../examples.txt),
runs every example of the kinds you ask for, each with a time limit, and writes a pass or fail table
to `output/example-results.md`. **CI** (GitHub Actions) runs the same script on every pull request.

### Why we need it

A hundred examples are too many to run by hand after each change. One command runs them all, and the
exit code tells CI whether anything failed.

### Cricket comparison

The full scorecard at the end of the innings. You do not watch every ball again; you read one table
that says who scored what, and the result at the bottom.

### In this repository

```bash
./scripts/run-examples.sh offline local    # what the pull-request build runs: no internet needed
./scripts/run-examples.sh live             # every example on its public practice site
```

[`.github/workflows/build.yml`](../../.github/workflows/build.yml) compiles on Ubuntu and Windows with
Java 21 and 25, then runs `./scripts/run-examples.sh offline local` on a virtual screen and adds
`output/example-results.md` to the run's summary page. [`live-sites.yml`](../../.github/workflows/live-sites.yml)
runs the live ones. The [architecture page](../architecture.md) draws all of it.

### Common mistake

Calling an example "passed" because it printed something. An example passes only when every
`Check passed:` line appears and it exits with code 0. A `Check failed:` line means the
`AssertionError` stopped it, and `run-examples.sh` marks it FAIL.

## Idea: page objects and test data (the worked example)

### What it is

A **page object** is one class that knows the locators of one page and offers actions in plain words,
like `bowlNextBall()`. **Test data** is the expected values kept in a file, such as a CSV, instead of
written into the code.

### Why we need it

When a page changes, only its page object changes, not every program that uses the page. When the
expected scorecard changes, only the CSV changes. Almost every Selenium framework is built on these two ideas.

### Cricket comparison

The page object is the team's scorer: the captain asks "what is the score?", and only the scorer
knows which board to look at. The CSV is the printed scorecard the scorer checks against.

### In this repository

[`cricket/ScoreboardPage.java`](../../src/io/github/logeshlodi/selenium/classic/cricket/ScoreboardPage.java)
is the page object, and [`testdata/cricket-batters.csv`](../../testdata/cricket-batters.csv) is the data
that both [`StrikeRateExample`](../../src/io/github/logeshlodi/selenium/classic/cricket/StrikeRateExample.java)
and [`CricketScoreboardExample`](../../src/io/github/logeshlodi/selenium/classic/cricket/CricketScoreboardExample.java) read:

```java
scoreboard.open(url).bowlNextBall().bowlNextBall().bowlNextBall();
Check.checkEquals("CHE 187/3", scoreboard.score(), "step 3: the score after 4, 1 and 0");
```

The other examples keep everything in `main` on purpose, so one file shows one idea.

### Common mistake

Putting checks inside the page object. Then it can only be used for one kind of check. The page
object reads and clicks; the example (or test) decides what to check.

## Idea: next, a build tool and a test framework (steps 23 and 24)

### What it is

**Maven** (a build tool) downloads the jars and compiles for you. **JUnit** or **TestNG** (test
frameworks) find and run your checks, and write reports. `Check.checkEquals` here does by hand what
`assertEquals` does in JUnit.

### Why we need it

Plain `javac` is perfect for learning what happens. A team with hundreds of tests needs reports,
parallel runs and one command that every laptop and CI server runs the same way.

### Cricket comparison

Net practice against a bowling machine you load yourself, then a real match with umpires and a scorer.
You learnt the shots in the nets; the match adds the rules and the scoreboard.

### In this repository

[`support/Check.java`](../../src/io/github/logeshlodi/selenium/support/Check.java) is the tiny
stand-in for a framework. [`docs/enterprise-notes.md`](../enterprise-notes.md) explains what Maven,
JUnit, page objects and Grid add, and when you need them. The next repository, `learn-selenium-java`,
has the same cricket scoreboard as a JUnit test, so you can compare the two side by side.

### Common mistake

Jumping to a framework before you can explain the classpath. When a Maven build fails with "class not
found", this repository is where you learnt what that means.

## Try it yourself

1. Run `./scripts/run-examples.sh offline`, then open `output/example-results.md`. Which example was slowest?
2. In `RobotScrollExample`, change both `VK_PAGE_DOWN` to `VK_END`. Predict which check fails, then
   build and run it with `-Dpages=local`. Put it back.
3. Add a sixth batter to `testdata/cricket-batters.csv`. Which check fails first, and why?

## Quiz

1. What can Robot do that Selenium cannot?
   <details><summary>Answer</summary>Press keys and move the mouse outside the web page, for example in the operating system's file dialog.</details>
2. What does `./scripts/run-examples.sh offline local` run?
   <details><summary>Answer</summary>Every <code>offline</code> example, and every example with a <code>local-copy</code> on its copy in <code>practice-pages/</code>. No internet needed.</details>
3. Why keep the checks out of the page object?
   <details><summary>Answer</summary>So the page object can serve any check. It reads and clicks; the example decides what is right.</details>
4. What does a test framework add over `Check.java`?
   <details><summary>Answer</summary>It finds and runs the tests for you, runs them in parallel if you ask, and writes reports.</details>

## Summary

- Robot for the operating system, never for what Selenium can do.
- Extensions with `installWebExtension` over BiDi, not `addExtensions()`.
- `run-examples.sh` runs everything and writes one report; CI runs the same command.
- Page objects hold the locators; a CSV holds the expected data.
- Next: the same ideas with Maven and JUnit in `learn-selenium-java`.

## Next

[Interview prep](../interview-prep.md), then the [enterprise notes](../enterprise-notes.md). Back to the
[learning order](README.md).
