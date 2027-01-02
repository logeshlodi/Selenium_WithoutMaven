# Chapter 0: start from zero

## About this chapter

- **Read time:** 20 minutes
- **Level:** Beginner, no testing or programming needed
- **You need first:** nothing. A computer with this repository on it helps, see [Setup](../setup-and-troubleshooting.md).
- **By the end you can:** explain what testing and Selenium are, and build and run your first example

## The big picture

```mermaid
flowchart LR
  E[Your example in Java] -->|commands| S[Selenium WebDriver]
  S -->|WebDriver protocol| D[Browser driver]
  D --> B[Chrome, Firefox or Edge]
  B -->|the page| W[A web page]
  B -->|what it sees| E
  E --> R{Check passed?}
```

Your program tells Selenium what to do. Selenium tells the browser. The browser shows the page and
reports back what is on it. Your program then checks whether that is what it should be.

## Idea: software testing

### What it is

Testing means checking that software does what it should. You try it, you compare what happens
with what should happen, and you report any difference.

### Why we need it

Software is written by people, and people make mistakes. A bug found by a tester costs a little.
The same bug found by a customer costs money, time and trust.

### Cricket comparison

Think of the third umpire. The on-field umpire gives a decision, and the third umpire checks it
against the replay before it counts. A tester is the third umpire for software: nothing goes out
until someone has checked it against what should happen.

The comparison stops here: an umpire checks one decision, while a tester checks the same things
again and again, every time the software changes.

### In this repository

Every class ending in `Example` under `src/io/github/logeshlodi/selenium/classic` does something in a
browser and then checks the result. Open
[`cricket/StrikeRateExample.java`](../../src/io/github/logeshlodi/selenium/classic/cricket/StrikeRateExample.java):
it checks five batters' strike rates against a scorecard.

### Common mistake

Believing that "no bugs found" means "no bugs". Testing shows that bugs are there. It can never
prove that none are left. Good testers choose their checks so that the important bugs are found first.

## Idea: manual and automated testing

### What it is

In manual testing a person clicks through the app. In automated testing a program does the clicks
and the checks, and a person reads the result.

### Why we need it

A person gets tired and bored doing the same 200 checks before every release. A program runs them
in minutes, the same way every time, even at 3 AM.

### Cricket comparison

Ball-tracking follows every ball the same way, every time, all day. A commentator's eye is better
at noticing something new and odd. Teams use both, and so do testers: automation for the repeated
checks, people for exploring.

### In this repository

Every example here is an automated check. `./scripts/run-examples.sh` runs all the ones that need no
internet and prints a pass or fail line for each. The [worked example](worked-example-cricket.md)
shows the same checks done by hand first, then by a program.

### Common mistake

Automating everything. Automate the checks that repeat and matter. Explore the rest by hand.

## Idea: Selenium WebDriver

### What it is

Selenium WebDriver is a free library that lets a program control a web browser: open a page,
click, type and read what the page shows.

### Why we need it

Without it, a program cannot use a website the way a person does. With it, your Java code can be
the person at the keyboard.

### Cricket comparison

A captain does not bowl every ball. The captain tells the bowler what to bowl and where to put the
fielders. Your program is the captain, Selenium passes the instructions on, and the browser is the
bowler who actually does it.

### In this repository

`new ChromeDriver()` starts Chrome in every browser example, for example in
[`interview/PrintTitleExample.java`](../../src/io/github/logeshlodi/selenium/classic/interview/PrintTitleExample.java).
Selenium Manager, which comes inside Selenium, finds or downloads the right browser driver for you.

### Common mistake

Forgetting to close the browser. Every example ends with `driver.quit()` inside a `finally` block, so
the browser closes even when something goes wrong. Without it, old browsers pile up and slow the
computer down.

## Idea: a check and a report

### What it is

An example has three parts: **arrange** (open the page), **act** (click or type) and **check** (compare
the result with what it should be). A report lists every example with a pass or a fail.

### Why we need it

Three clear parts make a program easy to read. A report lets anyone see in a minute what works and
what broke.

### Cricket comparison

A scorecard. Each ball is recorded the same way (bowler, batter, runs), so anyone can read the
match afterwards. `output/example-results.md` is the scorecard of a run.

### In this repository

[`support/Check.java`](../../src/io/github/logeshlodi/selenium/support/Check.java) has two checks:
`check(condition, what)` and `checkEquals(expected, actual, what)`. A passed check prints
`Check passed: ...`. A failed one throws an `AssertionError`, the program stops with an error, and
`scripts/run-examples.sh` marks it `FAIL`. A test framework such as JUnit gives you the same thing
with `assertEquals`; here it is plain Java on purpose.

### Common mistake

An example with no check. It clicks and types but checks nothing, so it "passes" even when the
page is broken. Every example needs at least one `Check.check(...)`.

## Idea: Java, javac, jars and the classpath

### What it is

- **Java** is the programming language the examples are written in.
- **`javac`** is the Java compiler. It turns the `.java` files you read into `.class` files the
  computer runs. `java` is the program that runs them.
- A **jar** is a zip file of ready-made classes. Selenium is 42 jars, listed in `libraries.txt`.
- The **classpath** is the list of places where `javac` and `java` look for classes: here `bin/`
  (your classes) and `lib/*` (the jars).

### Why we need it

Selenium only controls the browser. You still need a language to write steps in, and a way to
compile and run them with Selenium's jars. Most projects hide this inside Maven or Gradle. This
repository shows it, so you know what those tools do for you later.

### Cricket comparison

The jars are the kit bag: bats, pads and gloves made by someone else. `libraries.txt` is the kit
list. `javac` is the net session that gets you ready, and `java` is walking out to play. The
classpath is telling the team where the kit bag is.

### In this repository

```bash
./scripts/fetch-libs.sh   # reads libraries.txt, downloads each jar into lib/, checks its SHA-256
./scripts/build.sh        # javac --release 21 -cp "lib/*" -d bin (every file in src/)
./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.ZipFileExample   # java -cp "bin:lib/*" ...
```

Open [`scripts/build.sh`](../../scripts/build.sh) and [`scripts/run.sh`](../../scripts/run.sh): each is a few
lines, with comments.

### Common mistake

Editing a `.java` file and running it again without building. `run.sh` runs the old `.class` files
in `bin/`, so nothing changes. Run `./scripts/build.sh` after every change.

## Try it yourself

1. Run `./scripts/fetch-libs.sh` and `./scripts/build.sh`. How many classes did `build.sh` compile?
2. Run `./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample` and count the
   `Check passed` lines.
3. Open [`testdata/cricket-batters.csv`](../../testdata/cricket-batters.csv), change Kabir Nair's
   strike rate from `83.8` to `84.0`, and run the example again. Read the `Check failed` message,
   then put it back. (The CSV is read when the program runs, so this change needs no build.)

## Quiz

1. What are the three parts of an example here?
   <details><summary>Answer</summary>Arrange (open the page), act (click or type), check (compare the result with what it should be).</details>
2. Who talks to the browser directly: your program or the browser driver?
   <details><summary>Answer</summary>The browser driver. Your program talks to Selenium, Selenium talks to the driver, and the driver controls the browser.</details>
3. What does `javac` do, and what does `java` do?
   <details><summary>Answer</summary><code>javac</code> compiles the <code>.java</code> files into <code>.class</code> files in <code>bin/</code>. <code>java</code> runs a class, with the jars in <code>lib/</code> on the classpath.</details>
4. How does a failed check stop the run?
   <details><summary>Answer</summary><code>Check.check</code> throws an <code>AssertionError</code>. The program ends with an error code, and <code>run-examples.sh</code> marks it FAIL.</details>
5. Does "every example passed" mean the website has no bugs?
   <details><summary>Answer</summary>No. It means the things the examples check work. Bugs can hide where no check looks.</details>

## Summary

- Testing compares what happens with what should happen.
- Automation repeats checks quickly and the same way every time.
- Selenium lets Java code control a real browser.
- An example arranges, acts and checks; `Check` fails it loudly.
- `fetch-libs.sh` gets the jars, `build.sh` compiles, `run.sh` runs.

## Next

[Worked example: the live cricket scoreboard](worked-example-cricket.md), then
[Chapter 1: setup and first script](01-setup-and-first-script.md).
