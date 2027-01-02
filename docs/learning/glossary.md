# Glossary

Every word the chapters use that a beginner may not know, in plain English. Cricket comparisons
where they help.

| Word | What it means |
| --- | --- |
| **Actions** | Selenium's class for hover, drag and drop, double-click and held keys. `perform()` sends the moves to the browser. |
| **Alert** | A pop-up box from the browser (OK, or OK and Cancel). The page waits until someone answers it, like play stopping for a review. |
| **Arrange, act, check** | The three parts of a check: set things up, do the action, check the result. |
| **AssertionError** | The Java error `Check.check` throws when a check fails. The example stops and exits with a non-zero code. |
| **Attribute** | A value written in the HTML, such as `id="score"`. It shows how the page started. |
| **BiDi (WebDriver BiDi)** | A newer two-way connection to the browser: the browser can send events back, and Selenium can install extensions. |
| **Bin folder (`bin/`)** | Where `scripts/build.sh` writes the compiled `.class` files. `run.sh` runs them from here. |
| **Browser driver** | A small program (chromedriver, geckodriver, msedgedriver) that takes Selenium's commands and controls one browser. |
| **Build tool** | A program such as Maven or Gradle that downloads jars, compiles and runs tests for you. This repository has none, on purpose. |
| **Certificate** | A website's proof of who it is, checked by the browser. A broken one shows a warning page. |
| **Check** | One line that compares what happened with what should happen, such as `Check.checkEquals("CHE 182/3", score, ...)`. It prints `Check passed:` or stops the example. |
| **Checksum (SHA-256)** | A fingerprint of a file. `fetch-libs.sh` compares each downloaded jar with the fingerprint in `libraries.txt`, so a changed jar is refused. |
| **CI (continuous integration)** | A server that builds and runs the examples on every change. Here it is GitHub Actions. |
| **Class, `.class` file** | Java code is written in classes (`.java` files); `javac` turns each into a `.class` file the JVM runs. |
| **Classpath** | The list of places Java looks for classes: `bin` and every jar in `lib`, written `-cp "bin:lib/*"`. Like the team sheet: a player who is not on it cannot play. |
| **Compile** | Turn `.java` source code into `.class` files with `javac`. |
| **Cookie** | A small note a website stores in the browser, such as "this person is logged in". Like an accreditation pass. |
| **CSS selector** | A short way to find elements by tag, id, class or attribute: `#score`, `[data-testid='need']`. |
| **CSV file** | A plain text table: one row per line, values separated by commas. `testdata/cricket-batters.csv` is one. |
| **Data-driven check** | One loop that checks every row of a data file, like a bowling machine working through a list of deliveries. |
| **`data-testid`** | An attribute added to HTML only so tests can find the element. It does not change when the page is restyled. |
| **Drop-down** | A list you open and pick from. A real HTML `<select>` uses Selenium's `Select` class; a custom one is clicked. |
| **Element** | One thing on a page: a button, a field, a heading, a table cell. |
| **Exception** | Java's way of saying something went wrong, such as `NoSuchElementException` when an element is not found. |
| **Explicit wait** | A wait for one condition (`WebDriverWait` with `ExpectedConditions`), checked again and again until it is true or time runs out. |
| **Extension** | A small add-on that changes the browser, such as a weather panel. |
| **Flaky** | Sometimes passes and sometimes fails with no change to the code. Usually a missing wait. |
| **Fluent wait** | An explicit wait where you also choose how often to check and which errors to ignore. |
| **Frame (iframe)** | A web page inside another web page. Selenium must switch into it first, like walking into the dressing room. |
| **Grid (Selenium Grid)** | Machines that run browsers for tests: a hub sends each request to a free node. |
| **Handle (window handle)** | The id of one tab or window, like a TV channel number. |
| **HTML** | The language web pages are written in: tags such as `<table>`, `<button>`, `<input>`. |
| **HTTP Basic login** | The browser's own user name and password box, drawn by the browser, not the page. |
| **Implicit wait** | A setting that makes every `findElement` retry for a while. Never mixed with explicit waits. |
| **Jar** | A zip file of compiled Java classes, such as `selenium-java-4.55.0.jar`. Selenium is 42 of them, listed in `libraries.txt`. |
| **Java, JDK, JVM** | The language; the kit that has `javac` and `java`; and the program that runs `.class` files. |
| **`javac`** | The Java compiler. `scripts/build.sh` calls it with `--release 21`. |
| **JavaScript** | The language inside web pages. `executeScript` runs it from Selenium. |
| **JUnit, TestNG** | Java test frameworks: they find tests, run them and write reports. This repository uses `Check.java` instead, to show what they do. |
| **Local copy** | A copy of a practice page in `practice-pages/`, opened with `-Dpages=local`, so no internet is needed. |
| **Locator** | How Selenium finds an element: by id, name, CSS selector, XPath or text. Like a named fielding position. |
| **Maven** | A build tool that downloads libraries and runs tests. The next repository, `learn-selenium-java`, uses it. |
| **Offline, live** | The kinds in `examples.txt`: `offline` needs no internet; `live` opens a public practice site. |
| **Options (ChromeOptions)** | Settings for the browser before it starts: private mode, download folder, extensions. |
| **Page object** | A class for one page that holds its locators and offers actions in plain words, like `bowlNextBall()`. |
| **Practice site** | A public website made for people to practise testing on, such as the-internet. |
| **Property** | The value an element has right now, such as a field's `value` after someone typed in it. |
| **Regression** | Something that used to work and is now broken. Running every example on every change catches it. |
| **Robot** | Java's `java.awt.Robot`: presses real keys and moves the real mouse, outside the browser. |
| **Screenshot** | A picture of the browser window or one element, like the third umpire's freeze frame. |
| **Selenium Manager** | The part of Selenium that finds or downloads the right browser driver by itself. |
| **Selenium WebDriver** | The library that lets Java code control a browser. |
| **Shadow DOM, shadow root** | A hidden inside part of a web component. Normal locators cannot see in; `getShadowRoot()` can. |
| **Source code** | The `.java` files you write and read, in `src/`. |
| **Strike rate** | In cricket, runs scored per 100 balls faced, to one decimal place: 64 off 58 is 110.3. The worked example checks it. |
| **Table (web table)** | An HTML `<table>`: header cells (`th`), rows (`tr`) and cells (`td`), like a batting card. |
| **Test case** | One check written down: what to do, and what should happen. |
| **Test data** | The values a check uses, such as the batters in `cricket-batters.csv`. Never real passwords. |
| **Virtual screen (Xvfb)** | A pretend screen on a Linux server, so CI can open real browser windows. |
| **Wait** | Pausing until the page is ready. Explicit waits check a condition; `Thread.sleep` always waits the full time and is avoided. |
| **Workflow** | A GitHub Actions file in `.github/workflows/`, such as `build.yml`, that says what CI runs and when. |
| **XPath** | A way to find elements by walking the page's tree, useful for "the edit link in the row that says Bach". |
