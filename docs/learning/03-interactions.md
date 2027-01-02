# Chapter 3: interactions (roadmap steps 9 to 13)

## About this chapter

- **Read time:** 25 minutes
- **Level:** Beginner to intermediate
- **You need first:** [Chapter 2](02-elements-and-waits.md)
- **By the end you can:** hover and drag, work inside frames and other windows, answer alerts, and run JavaScript

## The big picture

```mermaid
flowchart TB
  P[The page you opened] -->|"new Actions(driver)"| A[Mouse and keyboard<br/>step 9]
  P -->|"switchTo().frame"| F[A page inside the page<br/>step 10]
  F -->|"parentFrame(), defaultContent()"| P
  P -->|"switchTo().window"| W[Another window or tab<br/>step 11]
  P -->|"switchTo().alert"| AL[The browser's pop-up<br/>step 12]
  P -->|"executeScript"| JS[JavaScript in the page<br/>step 13]
  JS --> SH["Shadow DOM<br/>getShadowRoot()"]
```

## Idea: mouse and keyboard with Actions (step 9)

### What it is

The `Actions` class builds a chain of low-level moves: hover, double-click, right-click, drag and drop,
hold a key. `perform()` sends the whole chain to the browser.

### Why we need it

`click()` and `sendKeys()` cover most things. Menus that open on hover, drag-and-drop lists and
Ctrl+click need the finer control that `Actions` gives.

### Cricket comparison

A plain `click()` is a straight drive. `Actions` is the batter's footwork: step forward, get to the
pitch of the ball, then play the shot. Several small moves, one stroke.

### In this repository

[`actions/MoveToElementExample.java`](../../src/io/github/logeshlodi/selenium/classic/actions/MoveToElementExample.java)
hovers over a picture so its caption appears, then clicks the caption's link:

```java
new Actions(driver).moveToElement(firstPicture).perform();
```

The [`actions`](../../src/io/github/logeshlodi/selenium/classic/actions) package has nine more:
`DragAndDropExample`, `RightClickExample`, `DoubleClickExample`, `KeyPressesExample` and others.
Run one offline: `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.actions.MoveToElementExample`.

### Common mistake

Forgetting `perform()`. The chain is built but never sent, so nothing happens and no error appears.

## Idea: frames (step 10)

### What it is

A **frame** (an `iframe`) is a whole web page shown inside another page. Selenium only sees one page
at a time, so you **switch** into the frame first, and switch back out afterwards.

### Why we need it

Payment forms, adverts, editors and embedded videos often live in frames. Without the switch,
every locator inside them throws `NoSuchElementException`, even when you can see the element.

### Cricket comparison

The dressing room inside the stadium. You can see it from the stands, but to talk to the players you
have to walk in. `parentFrame()` steps back out one door; `defaultContent()` walks straight back to
the stands.

### In this repository

[`frames/NestedFramesExample.java`](../../src/io/github/logeshlodi/selenium/classic/frames/NestedFramesExample.java)
types in a frame, then in a frame inside it, then goes back:

```java
driver.switchTo().frame("firstFr");
driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[src*='innerframe']")));
driver.switchTo().parentFrame();
driver.switchTo().defaultContent();
```

[`frames/FramesByIndexExample.java`](../../src/io/github/logeshlodi/selenium/classic/frames/FramesByIndexExample.java)
switches by number, and its comment explains why numbers break.

### Common mistake

Switching by index (`frame(1)`) because it is quick. When the site adds a frame, index 1 is a
different frame. Switch by name, id or a `WebElement` found by a stable attribute.

## Idea: windows and tabs (step 11)

### What it is

Each window or tab has a **handle**, a unique id. `getWindowHandles()` returns all of them;
`switchTo().window(handle)` moves Selenium to one.

### Why we need it

Links with `target="_blank"` and "open in a new tab" buttons leave Selenium looking at the old window.
You must switch to see the new one.

### Cricket comparison

Two matches on at once, one on each screen. The handle is the channel number. You can only commentate
on one screen at a time, so you change channel on purpose.

### In this repository

[`windows/SwitchWindowsByIndexExample.java`](../../src/io/github/logeshlodi/selenium/classic/windows/SwitchWindowsByIndexExample.java)
waits for the second window, switches to it, comes back, closes the first and carries on.
[`windows/CloseChildWindowsExample.java`](../../src/io/github/logeshlodi/selenium/classic/windows/CloseChildWindowsExample.java)
closes every window except the first.

### Common mistake

Taking "the second handle" from the set and assuming it is the new window. A `Set` has no order.
Remember the first handle, then pick the one that is not it.

## Idea: alerts (step 12)

### What it is

An **alert** is the browser's own pop-up: `alert` (OK), `confirm` (OK or Cancel) or `prompt` (type,
then OK). It is not part of the page, so you switch to it and answer it.

### Why we need it

While an alert is open the page is blocked. Any other command fails with `UnhandledAlertException`.

### Cricket comparison

The umpire signalling for a review. Play stops until the decision comes back. You cannot bowl the
next ball until someone answers.

### In this repository

[`webelements/AlertExample.java`](../../src/io/github/logeshlodi/selenium/classic/webelements/AlertExample.java):

```java
Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
simpleAlert.accept();                                              // OK
wait.until(ExpectedConditions.alertIsPresent()).dismiss();         // Cancel
```

It also shows a prompt and a page "modal" that only looks like an alert. Run:
`JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample`.

### Common mistake

Treating an HTML modal (a box drawn by the page) as an alert. `switchTo().alert()` fails with
`NoAlertPresentException`. If you can right-click and inspect it, it is HTML: click its Close button.

## Idea: JavaScript and Shadow DOM (step 13)

### What it is

`executeScript("...")` runs JavaScript inside the page and can return a value. **Shadow DOM** is a
hidden inside part of a web component; `getShadowRoot()` lets you search inside it.

### Why we need it

JavaScript helps when Selenium has no command for something: scrolling, reading a value the page
keeps, or checking where an element is. Shadow DOM is common in modern sites and normal locators
cannot see into it.

### Cricket comparison

JavaScript is the stump microphone: it hears things the TV picture cannot show. Use it to find out,
not to play the shot for the batter. The shadow root is the kit bag with a zip: you have to open it
before you can see what is inside.

### In this repository

- [`javascript/ScrollWithJavaScriptExample.java`](../../src/io/github/logeshlodi/selenium/classic/javascript/ScrollWithJavaScriptExample.java)
  scrolls five ways (`window.scroll(0,450)`, `scrollBy`, to an element) and checks `window.scrollY`.
- [`shadowdom/ShadowRootExample.java`](../../src/io/github/logeshlodi/selenium/classic/shadowdom/ShadowRootExample.java)
  ticks a check box that exists only inside a shadow root, and shows `driver.findElements` cannot see it.

### Common mistake

Clicking with JavaScript (`arguments[0].click()`) whenever a normal click fails. A real user cannot
click a hidden or covered button, so a JavaScript click can hide a real bug. Find out why the normal
click failed first.

## Try it yourself

1. In `AlertExample`, delete `simpleAlert.accept();`. Build, run with `-Dpages=local`, and read the error
   on the next line. Put it back.
2. In `MoveToElementExample`, hover over the second picture instead of the first. What caption appears?
3. Open `practice-pages/theinternet/windows.html` in a browser and find the link that opens a new window.

## Quiz

1. What happens if you forget `perform()` on an `Actions` chain?
   <details><summary>Answer</summary>Nothing: the chain is built but never sent to the browser, and no error is shown.</details>
2. What is the difference between `parentFrame()` and `defaultContent()`?
   <details><summary>Answer</summary><code>parentFrame()</code> goes out one level; <code>defaultContent()</code> goes straight back to the top page.</details>
3. Why not take "the second window handle" from `getWindowHandles()`?
   <details><summary>Answer</summary>It is a <code>Set</code>, which has no order. Remember the first handle and choose the one that is not it.</details>
4. How do you tell a browser alert from an HTML modal?
   <details><summary>Answer</summary>An alert is the browser's own box and cannot be inspected; an HTML modal is part of the page, has locators and is closed like any element.</details>

## Summary

- `Actions` for hover, drag and keys; always `perform()`.
- Switch into frames by name or element, and back out.
- Remember the first window handle before you open another.
- Wait for an alert, then `accept()` or `dismiss()` at once.
- JavaScript to find out, not to hide a click that should work.

## Next

[Chapter 4: real pages](04-real-pages.md). Interview questions: actions, frames, windows, alerts and
JavaScript in [interview-prep.md](../interview-prep.md).
