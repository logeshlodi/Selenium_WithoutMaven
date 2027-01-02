# Selenium cheat sheet (no Maven)

One page of the commands and code this repository uses. On Windows use the PowerShell scripts
(`scripts\fetch-libs.ps1`, `scripts\build.ps1`, `scripts\run.ps1`) instead of the `.sh` ones.
New words are in the [glossary](learning/glossary.md).

## Commands

```bash
./scripts/fetch-libs.sh                          # download the 42 jars in libraries.txt into lib/, check each SHA-256
./scripts/build.sh                               # compile src/ into bin/ with javac --release 21
JAVAC_OPTS=-Werror ./scripts/build.sh            # the same, and any warning fails (what CI does)
./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample           # one example, no browser
./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.CricketScoreboardExample    # the worked example, Chrome
./scripts/run.sh io.github.logeshlodi.selenium.classic.interview.WaysToPressEnterExample 4 # an example with an argument
JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample   # on its local copy
./scripts/run-examples.sh                        # offline examples, and the others on their local copies
./scripts/run-examples.sh live                   # every example on its public practice site
EXAMPLE_TIMEOUT=60 ./scripts/run-examples.sh offline   # a shorter time limit for each example
./scripts/eclipse-classpath.sh                   # keep Eclipse's .classpath in step with libraries.txt
./scripts/check-updates.sh                       # newer Selenium or AShot releases
```

What the scripts run underneath, so you can type it yourself:

```bash
javac --release 21 -encoding UTF-8 -cp "lib/*" -d bin $(find src -name '*.java')
java -cp "bin:lib/*" io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample      # Windows: "bin;lib/*"
```

## Start and stop

```java
WebDriver driver = new ChromeDriver();           // Selenium Manager finds the driver
try {
    driver.get(PracticePages.page("theinternet/tables.html", "https://the-internet.herokuapp.com/tables"));
    driver.getTitle(); driver.getCurrentUrl(); driver.getPageSource();
} finally {
    driver.quit();                               // always, even when a check fails
}
```

## Locators (in order of preference)

```java
By.id("bowl")
By.cssSelector("[data-testid='score']")
By.name("username")
By.cssSelector("#batting tbody tr")
By.linkText("File 1")
By.xpath("//tr[td[1]='Rohan Iyer']/td[3]")       // the runs of one batter
```

## Elements

```java
WebElement e = driver.findElement(locator);      // throws NoSuchElementException if missing
List<WebElement> all = driver.findElements(locator);   // empty list if missing
e.click(); e.sendKeys("text"); e.clear();
e.getText(); e.getDomProperty("value"); e.getDomAttribute("id");
e.isDisplayed(); e.isEnabled(); e.isSelected();
```

## Waits

```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
wait.until(ExpectedConditions.elementToBeClickable(locator));
wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(OVERS, "(32.0 ov)")));
wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
wait.until(ExpectedConditions.alertIsPresent());
wait.until(webDriver -> file.isFile() && file.length() > 0);    // any condition, as a lambda
// Never: Thread.sleep(2000);
```

## Switching

```java
driver.switchTo().frame("name");  driver.switchTo().parentFrame();  driver.switchTo().defaultContent();
driver.switchTo().window(handle); driver.getWindowHandles(); driver.switchTo().newWindow(WindowType.TAB);
Alert a = driver.switchTo().alert(); a.getText(); a.accept(); a.dismiss(); a.sendKeys("text");
SearchContext shadow = host.getShadowRoot(); shadow.findElement(By.cssSelector("input"));
```

## Forms, actions, JavaScript

```java
new Select(element).selectByVisibleText("Mumbai Mavericks");   // also ByValue, ByIndex
fileInput.sendKeys(file.getAbsolutePath());                    // upload: the full path
new Actions(driver).moveToElement(picture).perform();          // hover
new Actions(driver).dragAndDrop(from, to).perform();
((JavascriptExecutor) driver).executeScript("return window.scrollY");
```

## Options, screenshots and cookies

```java
ChromeOptions options = new ChromeOptions();
options.setAcceptInsecureCerts(true);                          // test servers only
options.setExperimentalOption("prefs", Map.of("download.default_directory", folder));
File shot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
FileHandler.copy(shot, new File("screenshots/score.png"));
driver.manage().getCookies(); driver.manage().addCookie(cookie);   // open a page of the site first
driver.manage().deleteAllCookies();
```

## Checks (this repository's tiny stand-in for a test framework)

```java
Check.check(squad.contains("Sanjay Pillai"), "the squad includes Sanjay Pillai");
Check.checkEquals("CHE 182/3", scoreboard.score(), "the score");
// Prints "Check passed: ...", or throws AssertionError "Check failed: ..." and the example exits non-zero.
```

## Where things are

| Looking for | Path |
| --- | --- |
| The examples | `src/io/github/logeshlodi/selenium/classic/<topic>/` |
| The worked example | `src/io/github/logeshlodi/selenium/classic/cricket/` |
| Local practice pages | `practice-pages/` (list: `index.html`), the cricket scoreboard in `practice-pages/cricket/` |
| Test data | `testdata/` (the batters: `testdata/cricket-batters.csv`) |
| Every example and its kind | `examples.txt` |
| The jars and their checksums | `libraries.txt`, downloaded into `lib/` |
| Compiled classes | `bin/` |
| Example report and logs | `output/example-results.md`, `output/example-logs/` |
| Screenshots | `screenshots/` |
