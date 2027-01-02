# Chapter 2: elements and waits (roadmap steps 5 to 8)

## About this chapter

- **Read time:** 25 minutes
- **Level:** Beginner
- **You need first:** [Chapter 1](01-setup-and-first-script.md)
- **By the end you can:** find elements, use drop-downs, read the common exceptions, and wait for a slow page

## The big picture

```mermaid
flowchart LR
  A[Open a page] --> B[Find an element<br/>step 5: locators]
  B --> C{Found?}
  C -->|no| X[NoSuchElementException<br/>step 7]
  C -->|yes| D{Ready yet?<br/>step 8: waits}
  D -->|not yet| D
  D -->|yes| E[Use it<br/>click, type, Select<br/>steps 5 and 6]
  E --> F[Check]
```

## Idea: locators and element state (step 5)

### What it is

A **locator** is the address of an element on the page: by `id`, by `name`, by CSS selector, by
XPath, or by the text of a link. Once you have the element you can ask about its **state**: is it
displayed, enabled, selected? What is its text?

### Why we need it

Selenium cannot click "the blue button". It needs an exact, repeatable way to find it. Most checks
are then about state: "the box is ticked", "the field is disabled".

### Cricket comparison

Fielding positions. "Third man" or "deep square leg" tells every fielder exactly where to stand.
"Over there somewhere" does not. A good locator is a named fielding position. Reading state is
glancing at the scoreboard: it tells you how things stand, it changes nothing.

### In this repository

- [`webelements/TextFieldExample.java`](../../src/io/github/logeshlodi/selenium/classic/webelements/TextFieldExample.java)
  finds each field by the heading above it, with one small XPath:
  `//h5[starts-with(normalize-space(),'...')]/following::input[1]`.
- [`webelements/CheckBoxExample.java`](../../src/io/github/logeshlodi/selenium/classic/webelements/CheckBoxExample.java)
  checks `isSelected()` before and after a click.
- The worked example uses `By.cssSelector("[data-testid='score']")`, an attribute that exists only for tests.

Choose in this order: `id` or a test id such as `data-testid`, then `name`, then a short CSS
selector, then XPath when you must match text or walk up the page.

### Common mistake

Copying the absolute XPath that the browser offers (`/html/body/div[2]/div[1]/form/input[3]`). It
breaks as soon as anyone adds a `div`. Write a short locator that says what the element is.

## Idea: drop-downs (step 6)

### What it is

A drop-down lets the user choose one option from a list. A real HTML `<select>` is driven with
Selenium's `Select` class. A "custom" drop-down made of `div`s is driven by clicking, like a person.

### Why we need it

Forms are full of them: country, team, size. `Select` chooses an option reliably by its value, its
visible text or its position, and reads back what is chosen.

### Cricket comparison

Picking the playing eleven from a squad list. `selectByVisibleText("Three")` is calling a player by
name; `selectByIndex(1)` is "the second name on the sheet", which breaks as soon as the sheet is
reordered.

### In this repository

[`webelements/SelectDropDownExample.java`](../../src/io/github/logeshlodi/selenium/classic/webelements/SelectDropDownExample.java):

```java
Select dropDown = new Select(driver.findElement(By.name("my-select")));
dropDown.selectByValue("2");
dropDown.selectByVisibleText("Three");
dropDown.selectByIndex(1);
```

It also shows a multi-select (`isMultiple()`). For `div` drop-downs see
[`webelements/CustomDropDownExample.java`](../../src/io/github/logeshlodi/selenium/classic/webelements/CustomDropDownExample.java)
and `ReactSelectExample`. Run: `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.SelectDropDownExample`.

### Common mistake

Using `Select` on a drop-down that is not a `<select>`. It throws `UnexpectedTagNameException`.
Look at the HTML first: if it is `div`s, click the box, then click the option.

## Idea: exceptions you will meet (step 7)

### What it is

An **exception** is Java's way of saying "this went wrong", with a name that tells you what. Selenium
has a handful you will see every week: `NoSuchElementException`, `StaleElementReferenceException`,
`ElementNotInteractableException`, `NoSuchFrameException`, `UnhandledAlertException` and more.

### Why we need it

The name of the exception is the first clue to the fix. Knowing them saves hours of guessing.

### Cricket comparison

The umpire's signals. One finger up, a wide, a no-ball: each signal means one thing, and everyone on
the ground knows what to do next. An exception's name is the signal; the message is the replay.

### In this repository

The [`exceptions`](../../src/io/github/logeshlodi/selenium/classic/exceptions) package causes each one
on purpose and catches it:

- [`NoSuchElementExample.java`](../../src/io/github/logeshlodi/selenium/classic/exceptions/NoSuchElementExample.java):
  a wrong locator throws, while `findElements` returns an empty list.
- [`StaleElementReferenceExample.java`](../../src/io/github/logeshlodi/selenium/classic/exceptions/StaleElementReferenceExample.java):
  an element found before the page changed no longer points at anything; find it again.
- [`UnreachableBrowserExample.java`](../../src/io/github/logeshlodi/selenium/classic/exceptions/UnreachableBrowserExample.java)
  needs no browser at all, so it runs anywhere.

### Common mistake

Catching every exception and carrying on (`catch (Exception e) {}`). The example then "passes"
while hiding the real problem. Catch only the one you expect, and only when you mean to.

## Idea: waits (step 8)

### What it is

A wait pauses the program until something is true: the element is there, the text has changed, the
button is enabled.

- An **implicit wait** makes every `findElement` keep looking for a while.
- An **explicit wait** (`WebDriverWait`) waits for one condition, checking again and again.
- A **fluent wait** is an explicit wait where you also choose how often to check and which errors to ignore.

### Why we need it

Pages load data in the background. A program that reads too early reads the old page and fails,
even though nothing is broken. That is the most common cause of **flaky** checks, ones that pass and
fail with no code change.

### Cricket comparison

A fielder under a high catch does not close their hands at a fixed moment. They watch the ball and
close them when it arrives. `Thread.sleep` is closing your hands after two seconds, whatever the
ball does. An explicit wait watches the ball.

### In this repository

[`waits/ExplicitWaitTextToBeExample.java`](../../src/io/github/logeshlodi/selenium/classic/waits/ExplicitWaitTextToBeExample.java):

```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
driver.findElement(button).click();
wait.until(ExpectedConditions.textToBe(button, "Disable"));
```

[`waits/FluentWaitExample.java`](../../src/io/github/logeshlodi/selenium/classic/waits/FluentWaitExample.java)
checks every second for up to 30 seconds and ignores `NoSuchElementException` meanwhile.
[`waits/ImplicitWaitExample.java`](../../src/io/github/logeshlodi/selenium/classic/waits/ImplicitWaitExample.java)
shows the implicit wait. The worked example's `bowlNextBall()` is an explicit wait in a page object.

### Common mistake

Fixing a flaky check by adding `Thread.sleep(3000)`. It makes every run 3 seconds slower and still
fails on a slow day. Wait for the thing you need. And never mix implicit and explicit waits in one
check: their timeouts add up in ways that are hard to predict.

## Try it yourself

1. Run `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.waits.ExplicitWaitTextToBeExample`.
2. In that example, change `Duration.ofSeconds(30)` to `Duration.ofSeconds(1)`. Build, run, and read the
   `TimeoutException`: the local page takes 3 seconds. Put it back.
3. In `NoSuchElementExample`, change the name `qb` to the real search box's name (look in
   `practice-pages/wikipedia/index.html`). What happens now?

## Quiz

1. Which locator should you try first, and why?
   <details><summary>Answer</summary>An id or a test id such as <code>data-testid</code>: short, unique and not tied to the page's layout or styling.</details>
2. What does `findElements` return when nothing matches?
   <details><summary>Answer</summary>An empty list. <code>findElement</code> (without the s) throws <code>NoSuchElementException</code> instead.</details>
3. When does `Select` not work?
   <details><summary>Answer</summary>When the drop-down is not an HTML <code>&lt;select&gt;</code>, for example one built from <code>div</code>s. Click it like a person instead.</details>
4. What causes a `StaleElementReferenceException`, and what is the fix?
   <details><summary>Answer</summary>The page changed after you found the element, so your reference points at nothing. Find the element again after the change.</details>
5. Why is `Thread.sleep` a bad wait?
   <details><summary>Answer</summary>It always waits the full time, even when the page is ready, and it still fails when the page is slower than the guess.</details>

## Summary

- Prefer ids and test ids; never copy absolute XPaths.
- `Select` is for real `<select>` elements only.
- An exception's name is the first clue to the fix.
- Wait for a condition, never for a fixed time; do not mix implicit and explicit waits.

## Next

[Chapter 3: interactions](03-interactions.md). Interview questions for these steps are in
[interview-prep.md](../interview-prep.md): locators, working with elements, waits and exceptions.
