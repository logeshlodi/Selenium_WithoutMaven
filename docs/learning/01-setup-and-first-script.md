# Chapter 1: setup and first script (roadmap steps 1 to 4)

## About this chapter

- **Read time:** 25 minutes
- **Level:** Beginner
- **You need first:** [Chapter 0](00-start-from-zero.md) and the [worked example](worked-example-cricket.md)
- **By the end you can:** set the project up with no build tool, write a first script, and start a browser with options

## The big picture

```mermaid
flowchart LR
  LT[libraries.txt<br/>the kit list] -->|fetch-libs.sh| LIB[lib/*.jar]
  SRC[src/**/*.java] --> JC[javac<br/>build.sh]
  LIB --> JC
  JC --> BIN[bin/*.class]
  BIN --> RUN[java<br/>run.sh]
  LIB --> RUN
  RUN --> CH[ChromeDriver<br/>with options]
  CH --> SM[Selenium Manager<br/>finds the driver]
```

## Idea: installing Java and a browser (step 1)

### What it is

You install two things: a **JDK** (Java Development Kit, which has `javac` and `java`) version 21 or
newer, and a normal browser such as Chrome. You do not download a browser driver.

### Why we need it

The JDK compiles and runs the examples. The browser is what Selenium controls. The driver used to be
a manual download that broke each time the browser updated; Selenium Manager now does it for you.

### Cricket comparison

Before a match you need two things of your own: fitness and a ground. The ground staff (Selenium
Manager) prepare the pitch for whichever ground you play at, so you do not roll it yourself.

### In this repository

[Setup](../setup-and-troubleshooting.md) has a table of what to install and how to check it:
`java -version` and `javac -version`. No example calls `System.setProperty("webdriver.chrome.driver", ...)`
any more; the comment in
[`tables/WebTableExample.java`](../../src/io/github/logeshlodi/selenium/classic/tables/WebTableExample.java)
says why.

### Common mistake

Installing a JRE (only `java`) instead of a JDK. Then `javac` is missing and `build.sh` fails. Check
with `javac -version`.

## Idea: jars and libraries.txt (step 2)

### What it is

Selenium is not one file: it is 42 jars, each with a name, a version and a **checksum** (a long
fingerprint of the file). [`libraries.txt`](../../libraries.txt) lists them all, one per line.

### Why we need it

Without a list, everyone copies jars from someone's laptop and nobody knows which versions they have.
With a list and a checksum, every computer gets exactly the same files, and a broken or changed
download is caught at once.

### Cricket comparison

The team's kit list: every bat, pad and helmet by make and size. The kit manager ticks each item off
when it arrives. The checksum is checking the serial number, not just "a bat of some kind".

### In this repository

```bash
./scripts/fetch-libs.sh     # downloads each jar from Maven Central into lib/ and checks its SHA-256
```

[`scripts/fetch-libs.sh`](../../scripts/fetch-libs.sh) is about 80 lines with comments: read it once.
`lib/` is in `.gitignore`, so jars are never committed.

### Common mistake

Downloading a newer jar by hand and dropping it in `lib/`. Its checksum is not in the list, and two
versions of the same library on the classpath give strange errors. Change `libraries.txt` the way
[CONTRIBUTING.md](../../CONTRIBUTING.md) describes.

## Idea: compiling and running without a build tool (step 2)

### What it is

`javac` compiles every `.java` file in `src/` into `bin/`, with the jars on the **classpath**. `java`
then runs one class by its full name, with `bin/` and the jars on the classpath.

### Why we need it

This is exactly what Maven does for you later. Seeing it once means a "class not found" error never
scares you again: you know the class is missing from the classpath.

### Cricket comparison

`javac` is the nets: it finds mistakes before the match (a typo, a missing class). `java` is the
match itself. You cannot skip the nets and still expect to bat well.

### In this repository

```bash
./scripts/build.sh      # javac --release 21 -encoding UTF-8 -cp "lib/*" -d bin @bin/sources.txt
./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.ZipFileExample
                        # java -cp "bin:lib/*" io.github.logeshlodi.selenium.classic.advanced.ZipFileExample
```

`--release 21` compiles for Java 21 even on a newer JDK. On Windows the classpath separator is `;`
instead of `:`, which is why there are `.ps1` versions of the scripts.

### Common mistake

Running a class by its file name (`run.sh ZipFileExample.java`) or short name. `java` needs the full
class name with its package: `io.github.logeshlodi.selenium.classic.advanced.ZipFileExample`.

## Idea: the first script (step 3)

### What it is

A few lines of Java that start Chrome, open a page, read its title and close the browser.

### Why we need it

Every browser example, however large, starts with these same steps. Get them right once and every
later step builds on them.

### Cricket comparison

Walking out to bat: pads on, take guard, face the first ball, walk back. Every innings starts and
ends the same way, whatever happens in between.

### In this repository

[`interview/PrintTitleExample.java`](../../src/io/github/logeshlodi/selenium/classic/interview/PrintTitleExample.java):

```java
ChromeDriver driver = new ChromeDriver();
try {
    driver.get("https://letcode.in/");
    System.out.println("Title from getTitle(): " + driver.getTitle());
} finally {
    driver.quit();
}
```

Run it with `./scripts/run.sh io.github.logeshlodi.selenium.classic.interview.PrintTitleExample` (it
needs the internet). It also reads the title a second way, with JavaScript.

### Common mistake

Calling `quit()` only at the end of the happy path. If a line before it throws, the browser stays
open. Put `quit()` in a `finally` block, as every example here does.

## Idea: browser options (step 4)

### What it is

An **options** object (`ChromeOptions`, `EdgeOptions`, `FirefoxOptions`) says how the browser should
start: private mode, window size, accept bad certificates, and so on. You pass it to the driver.

### Why we need it

Tests often need a clean browser with no history, or a fixed window size, so every run starts the
same. Selenium 3's `DesiredCapabilities` did this in a harder way; the options classes replace it.

### Cricket comparison

Choosing your kit for the conditions: a white ball or a red one, spikes for grass, a cap or a
helmet. The match is the same; the set-up changes what you walk out with.

### In this repository

[`capabilities/ChromeIncognitoExample.java`](../../src/io/github/logeshlodi/selenium/classic/capabilities/ChromeIncognitoExample.java):

```java
ChromeOptions options = new ChromeOptions();
options.addArguments("--incognito");
WebDriver driver = new ChromeDriver(options);
```

[`interview/WaysToMaximizeExample.java`](../../src/io/github/logeshlodi/selenium/classic/interview/WaysToMaximizeExample.java)
shows `--start-maximized`, `maximize()` and `setSize(...)`.

### Common mistake

Creating the options but starting the driver with `new ChromeDriver()`, so the options are never
used. `WaysToMaximizeExample` had exactly this bug once; its comment says so.

## Try it yourself

1. Run `./scripts/build.sh` and find `bin/io/github/logeshlodi/selenium/classic/interview/PrintTitleExample.class`.
2. In `PrintTitleExample`, add a line that prints `driver.getCurrentUrl()`. Build and run it.
3. In `ChromeIncognitoExample`, add `options.addArguments("--window-size=800,600");`, build, run, and
   watch the window size.

## Quiz

1. What is in `libraries.txt`, and why is there a checksum on each line?
   <details><summary>Answer</summary>Every jar the examples need, with its version. The SHA-256 checksum proves the downloaded file is exactly the one expected.</details>
2. What two folders are on the classpath when `run.sh` runs an example?
   <details><summary>Answer</summary><code>bin</code> (the compiled examples) and <code>lib/*</code> (every jar).</details>
3. Why is `quit()` inside `finally`?
   <details><summary>Answer</summary>So the browser closes even when a line before it throws an error.</details>
4. Who downloads chromedriver?
   <details><summary>Answer</summary>Selenium Manager, which is built into Selenium 4.6 and newer. You download nothing by hand.</details>

## Summary

- Install a JDK 21+ and a browser; Selenium Manager handles the driver.
- `libraries.txt` is the kit list; `fetch-libs.sh` gets and checks the jars.
- `build.sh` runs `javac`, `run.sh` runs `java`, both with a classpath.
- Start, open, read, quit in `finally`.
- Options say how the browser starts; pass them to the driver.

## Next

[Chapter 2: elements and waits](02-elements-and-waits.md). Interview questions on setup are in
[interview-prep.md](../interview-prep.md#1-selenium-architecture-and-setup).
