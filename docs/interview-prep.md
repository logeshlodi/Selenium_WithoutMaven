# Interview preparation

Questions are grouped by topic, from beginner to advanced, each with a short answer and the example in this
repository that shows it. Every topic ends with an enterprise scenario, common mistakes, best practice,
trade-offs and the official documentation.

Official references used throughout: [Selenium documentation](https://www.selenium.dev/documentation/),
[W3C WebDriver specification](https://www.w3.org/TR/webdriver2/), [Selenium Java API](https://www.selenium.dev/selenium/docs/api/java/).

---

## 1. Selenium architecture and setup

**Beginner**
- *What is Selenium WebDriver?* A library that drives real browsers through each browser's driver (chromedriver, geckodriver, msedgedriver) using the W3C WebDriver protocol.
- *Do you still need `System.setProperty("webdriver.chrome.driver", ...)`?* No. Since Selenium 4.6, Selenium Manager finds or downloads the right driver (and, if needed, the browser). See any example in this repo.
- *What is the difference between `close()` and `quit()`?* `close()` closes the current window; `quit()` ends the session and closes every window. Always `quit()` in a `finally` block.

**Intermediate**
- *What does a build tool do that this repo does by hand?* Resolves transitive dependencies (Selenium needs ~40 jars), downloads them, verifies them and builds the classpath. Here `libraries.txt` + `fetch-libs.sh` do that explicitly.
- *What changed from Selenium 3 to 4?* W3C protocol only, `Duration`-based timeouts, relative locators, `newWindow()`, CDP and BiDi access, Selenium Manager, `DesiredCapabilities` replaced by `*Options`.

**Advanced**
- *What is WebDriver BiDi?* A bidirectional W3C protocol (over WebSocket) for events such as console logs, network interception and authentication, replacing browser-specific CDP over time.
- *Why does `window().maximize()` fail on a CI server?* There is no window manager on a bare virtual screen; CI here runs Xvfb plus Fluxbox (see `.github/workflows/build.yml`), or you run headless and `setSize`.

**Enterprise scenario:** a team pins chromedriver in the repo and tests break after every Chrome auto-update. Remove the pinned driver, let Selenium Manager match versions, or pin the browser itself (Chrome for Testing) in CI.

**Common mistakes:** forgetting `quit()` (leaked browsers on CI agents); committing drivers or jars; absolute paths such as `D:\...` (this repo had them).

**Trade-offs:** Selenium Manager needs internet the first time (or a mirror via `SE_*` settings); offline agents should cache `~/.cache/selenium`.

Docs: [Selenium Manager](https://www.selenium.dev/documentation/selenium_manager/), [Getting started](https://www.selenium.dev/documentation/webdriver/getting_started/).

---

## 2. Locators

**Beginner**
- *Name the locator strategies.* id, name, className, tagName, linkText, partialLinkText, cssSelector, xpath (plus relative locators in Selenium 4).
- *Which is fastest and most stable?* A unique `id` or a dedicated test attribute (`data-testid`) via CSS.

**Intermediate**
- *Absolute vs relative XPath?* Absolute (`/html/body/div[2]/...`) breaks with any layout change; relative (`//button[text()='Go']`) survives. `RadioButtonExample` used to use absolute paths; it now uses ids.
- *`text()` vs `contains()` vs `normalize-space()`?* Exact text node, substring, and text with surrounding spaces collapsed (`WebTableExample`).
- *How do you find a parent?* XPath `/parent::select` or `/ancestor::div` (`SelectDropDownExample`). CSS cannot go up (`:has()` aside).

**Advanced**
- *Why can `//*[contains(text(),'Voila')]` match the wrong element?* `//*` includes `<script>`; if the text also appears in a script, the first match may be invisible. Prefer `//button[text()='Start']` or a CSS selector on the element itself.
- *Relative locators?* `RelativeLocator.with(By.tagName("input")).below(label)` finds by layout, useful when the DOM has no good attributes.

**Enterprise scenario:** 30% of failures are locator changes after each release. Agree on `data-testid` attributes with developers and keep locators in page objects.

**Common mistakes:** copying XPath from DevTools; using dynamic ids (JSF, React) such as `j_idt88:name`.

Docs: [Locators](https://www.selenium.dev/documentation/webdriver/elements/locators/).

---

## 3. Working with elements

**Beginner**
- *How do you type, click and clear?* `sendKeys`, `click`, `clear` (`TextFieldExample`).
- *How do you read a value?* `getText()` for visible text; `getDomProperty("value")` for what is in an input; `getAttribute` for attributes (`InputWithoutSendKeysExample`, `TooltipTitleAttributeExample`).

**Intermediate**
- *How do you select from a drop-down?* `new Select(element)` then `selectByIndex`, `selectByVisibleText`, `selectByValue`; `isMultiple`, `deselectAll` (`SelectDropDownExample`). Custom drop-downs are clicked like lists (`CustomDropDownExample`, Semantic UI part).
- *Check boxes and radios?* `isSelected()` before clicking so the script toggles only when needed (`CheckBoxExample`).

**Advanced**
- *Why might `isEnabled()` on a label always be true?* `isEnabled` applies to form controls; ask the input itself (fixed in `TextFieldExample`).
- *Typing without `sendKeys`?* `JavascriptExecutor` sets `.value`, but skips key events, so frameworks such as React may not notice.

**Common mistakes:** `getText()` on an `<input>` (returns empty); clicking hidden elements (see section 5).

Docs: [Interacting with elements](https://www.selenium.dev/documentation/webdriver/elements/interactions/).

---

## 4. Waits

**Beginner**
- *Why not `Thread.sleep`?* It always waits the full time and still fails when the page is slower. Several examples here replaced sleeps with waits.
- *Implicit wait?* A global timeout for `findElement` (`ImplicitWaitExample`).

**Intermediate**
- *Explicit wait?* `new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(...))` (`ExplicitWait_*`).
- *FluentWait?* Choose timeout, polling interval and ignored exceptions (`FluentWaitExample`). `FluentWaitFunctionExample` had a bug: polling every 30 s with a 30 s timeout means one check.

**Advanced**
- *Why not mix implicit and explicit waits?* The timeouts can add up unpredictably; the Selenium docs advise against mixing.
- *Custom condition?* Any `Function<WebDriver, T>`; the wait ends when it returns non-null or `true` (`FluentWaitPredicateExample`, `FileDownloadExample` waits for a file).

**Enterprise scenario:** a suite takes 40 minutes because of `Thread.sleep(5000)` everywhere. Replace with explicit waits on the real condition; typical savings are large.

**Trade-offs/performance:** shorter polling finds the element sooner but sends more commands; 250–500 ms is common.

Docs: [Waits](https://www.selenium.dev/documentation/webdriver/waits/).

---

## 5. Exceptions

| Exception | Cause | Usual fix | Example |
| --- | --- | --- | --- |
| `NoSuchElementException` | Wrong locator or element not there yet | Fix the locator; wait for it | `NoSuchElementExample` |
| `ElementNotInteractableException` (was `ElementNotVisibleException`) | Element hidden or covered | Wait for visibility; scroll; click what a user clicks | `ElementNotVisibleExample` |
| `StaleElementReferenceException` | Page changed after you found the element | Find it again after the change | `StaleElementReferenceExample` |
| `InvalidElementStateException` | e.g. `clear()` on a read-only field | Check the state first | `InvalidElementStateExample` |
| `NoSuchFrameException` | Wrong frame index or name | Switch by WebElement | `NoSuchFrameExample` |
| `NoSuchSessionException` | Using the driver after `quit()` | Keep the driver's life cycle in one place | `NoSuchSessionExample` |
| `UnhandledAlertException` | A command while an alert is open | Handle the alert first | `UnhandledAlertExample` |
| `SessionNotCreatedException` | Browser or Grid unreachable, version mismatch | Check URL, versions, Grid status | `UnreachableBrowserExample` |
| `TimeoutException` | A wait's condition never became true | Check the condition and the page | — |

**Advanced question:** *Should you catch these in tests?* Rarely. Catch only to add context or retry a known-flaky step; otherwise let the test fail with the real cause. The exception examples catch on purpose to show the exception.

Docs: [Errors](https://www.selenium.dev/documentation/webdriver/troubleshooting/errors/).

---

## 6. Actions (mouse and keyboard)

- *Beginner:* hover with `moveToElement`, right-click with `contextClick` (`MoveToElementExample`, `RightClickExample`).
- *Intermediate:* drag and drop with `dragAndDrop`, `dragAndDropBy`, or `clickAndHold().moveToElement().release()` (`actions.*`). Ctrl+click several items with `keyDown(Keys.CONTROL)` (`KeyDownMultiSelectExample`).
- *Advanced:* *Is `build()` needed?* No; `perform()` builds and runs. *Why does HTML5 drag and drop sometimes not work?* Native HTML5 DnD events are not always triggered by synthetic mouse moves; use the page's own API or a JavaScript helper as a last resort.
- *Common mistake:* forgetting `release()` (fixed in `SortableListExample`).

Docs: [Actions API](https://www.selenium.dev/documentation/webdriver/actions_api/).

---

## 7. Frames, windows and alerts

**Frames:** switch by index, name/id or WebElement; `parentFrame()` goes up one level, `defaultContent()` to the top. *Advanced:* prefer switching by WebElement found by a stable attribute; indexes change when ads or widgets add frames (both frame examples broke this way and now use `iframe[src*=...]`).

**Windows:** `getWindowHandle()` (current) and `getWindowHandles()` (all). *Trap:* the `Set` has no guaranteed order, so remove the parent handle instead of assuming `list.get(1)` (`SwitchToNewWindowExample`). Selenium 4 can open tabs with `switchTo().newWindow(WindowType.TAB)`.

**Alerts:** `switchTo().alert()` then `accept`, `dismiss`, `getText`, `sendKeys`. Wait with `ExpectedConditions.alertIsPresent()`. *Trap:* a "sweet alert" or modal is HTML, not an alert (`AlertExample`). With the default `unhandledPromptBehavior` ("dismiss and notify"), any other command closes the alert for you.

Docs: [Frames](https://www.selenium.dev/documentation/webdriver/interactions/frames/), [Windows](https://www.selenium.dev/documentation/webdriver/interactions/windows/), [Alerts](https://www.selenium.dev/documentation/webdriver/interactions/alerts/).

---

## 8. JavaScriptExecutor

- *When is it right?* Scrolling (`ScrollWithJavaScriptExample`), reading values (`PrintTitleExample`), highlighting for demos (`HighlightElementExample`).
- *When is it wrong?* Clicking hidden things a user cannot click; setting values that skip events. It can make a test pass while the feature is broken.
- *Advanced:* `executeAsyncScript` for callbacks; returning WebElements from JS; `arguments[0]`.
- *Certificate warnings:* page JavaScript cannot bypass modern certificate errors; use `acceptInsecureCerts` (`SafariCertificateWarningExample`).

---

## 9. Tables, files, screenshots and cookies

- **Tables:** `tbody tr` for rows, `td` for cells; find a row by text then act on another cell (`WebTableExample`); compute and compare totals (`ItemsPriceTotalExample`). *Trap:* header rows inside `<tbody>` shift indexes.
- **Upload:** `sendKeys(absolutePath)` on `<input type=file>` works headless and on Grid (with `LocalFileDetector`); Robot needs a desktop (`FileUploadRobotExample`).
- **Download:** set Chrome's `download.default_directory`, allow multiple downloads, then wait for the file (`FileDownloadExample`). On Grid, use the Grid's downloads feature.
- **Screenshots:** `TakesScreenshot` for the viewport, `element.getScreenshotAs` for one element, crop with `BufferedImage`, AShot for full page; Firefox has `getFullPageScreenshotAs`. Robot captures alerts because they are outside the page (`screenshots.*`).
- **Cookies:** `getCookies`, `addCookie`, `deleteAllCookies`. *Trap:* you must open the cookie's domain first, and remove the fresh session cookie before adding the saved one (`UseStoredCookiesExample`).

---

## 10. Options, certificates, authentication and the Robot class

- `ChromeOptions.addArguments("--incognito")`, Edge `-inprivate`, Firefox `-private` (`capabilities`).
- `setAcceptInsecureCerts(true|false)` and `InsecureCertificateException` (`handleUntrustedSSL_*`).
- Attach to a running Chrome with `debuggerAddress` (`AttachToRunningBrowserExample`).
- HTTP Basic authentication: `HasAuthentication.register(...)`, credentials in the URL, or an extension (`HttpBasicAuthenticationExample`).
- Robot: key presses and screen capture at operating-system level; breaks with focus changes, screen scaling and on headless/remote runs.
- *Robot trap seen in this repo:* `keyPress` without `keyRelease` leaves the key held down for the whole computer
  after the program ends. A stuck Enter key here silently answered other programs' dialogs and submitted forms
  twice, which looked like a browser bug until it was traced back. Always pair every press with a release.

---

## 11. Running at scale

- *How do you run tests in parallel?* A test framework (TestNG/JUnit) with one driver per thread (`ThreadLocal<WebDriver>`), or Selenium Grid.
- *Headless?* `--headless=new` in Chrome; good for CI, but some layout and download behaviour differs. This repo's CI uses a virtual screen instead so the examples stay unchanged.
- *Flaky tests?* Find the cause (waits, test data, shared state, environment) before adding retries; retries hide real bugs.
- *Security:* never commit real passwords or API keys; use environment variables or a secret store. The only logins in this repo are public demo logins printed on the practice sites.

Docs: [Selenium Grid](https://www.selenium.dev/documentation/grid/), [Test practices](https://www.selenium.dev/documentation/test_practices/).
