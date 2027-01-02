# Learning roadmap

Work through the examples in this order. Each step names the classes to read and run, what to look for,
and where the topic continues. Run any example with `./scripts/run.sh <package.Class>` from the
`learn-selenium-java-no-maven` folder (or right-click > Run As > Java Application in Eclipse).

Browser examples open public practice sites, which can change; [live-sites.md](live-sites.md) lists the site
of each one. Most also have a local copy in `practice-pages/` for when you are offline:
`JAVA_OPTS=-Dpages=local ./scripts/run.sh <package.Class>`. `examples.txt` lists every example with its kind.

Brand new to testing? Do the [beginner kit](learning/start-here.md) first: [chapter 0](learning/00-start-from-zero.md)
and the [cricket scoreboard worked example](learning/worked-example-cricket.md) (`cricket.StrikeRateExample`,
`cricket.CricketScoreboardExample`). Each group of steps below has a plain-English chapter in [docs/learning](learning/README.md).

| Step | Topic | Examples (package.Class) | What to notice |
| --- | --- | --- | --- |
| 1 | Installation | — | Install a JDK (21 or newer) and Chrome. No driver download: Selenium Manager does it. See the README. |
| 2 | Project setup without a build tool | `scripts/fetch-libs.sh`, `scripts/build.sh`, `libraries.txt` | Every jar Selenium needs, the classpath, and what `javac` and `java` actually run. |
| 3 | First script | `interview.PrintTitleExample` | Start a browser, open a page, read the title, `quit()`. |
| 4 | Browser options | `capabilities.ChromeIncognitoExample`, `EdgeInPrivateExample`, `FirefoxPrivateExample`, `interview.WaysToMaximizeExample` | `ChromeOptions` and friends replace Selenium 3's `DesiredCapabilities`. |
| 5 | Locators and basic elements | `webelements.TextFieldExample`, `ButtonExample`, `HyperlinkExample`, `CheckBoxExample`, `RadioButtonExample` | `By.id`, `By.name`, XPath, CSS, link text; `isSelected`, `isEnabled`, `getCssValue`, `getLocation`. |
| 6 | Drop-downs, auto-complete and other inputs | `webelements.SelectDropDownExample`, `CustomDropDownExample`, `ReactSelectExample`, `AutoCompleteExample`, `interview.SearchSuggestionsExample`, `TextAreaExample`, `SliderExample` | The `Select` class for `<select>`; clicking list items for custom drop-downs; typing and Enter for a React drop-down; a text area's `value`; a slider moved with keys, a drag or JavaScript. |
| 7 | Exceptions you will meet | `exceptions.*` (8 classes) | What causes each exception and the usual fix. |
| 8 | Waits | `waits.ImplicitWaitExample`, `ExplicitWait_*` (4), `FluentWaitExample`, `FluentWaitFunctionExample`, `FluentWaitPredicateExample`, `DisappearingElementsExample` | Why `Thread.sleep` is a smell; implicit vs explicit vs fluent; lambdas as conditions; `findElements(...).isEmpty()` for an element that may not be there. |
| 9 | Mouse and keyboard (Actions) | `actions.*` (9 classes, with `DoubleClickExample` and `KeyPressesExample`), `interview.TextUnderlinedExample` | Hover, double-click, right-click, drag and drop, click-and-hold, Ctrl+click, special keys, `Keys.chord`, `keyDown`/`keyUp`, `perform()`. |
| 10 | Frames | `frames.NestedFramesExample`, `FramesByIndexExample`, `exceptions.NoSuchFrameExample` | Switch by name, index or WebElement; `parentFrame()` vs `defaultContent()`. |
| 11 | Windows and tabs | `windows.SwitchWindowsByIndexExample`, `CloseChildWindowsExample`, `interview.SwitchToNewWindowExample` | Window handles, why a `Set` has no order, `newWindow(WindowType.TAB)`. |
| 12 | Alerts | `webelements.AlertExample`, `waits.ExplicitWaitAlertIsPresentExample`, `exceptions.UnhandledAlertExample` | alert, confirm and prompt; a page "modal" is not an alert. |
| 13 | JavaScript execution | `javascript.ScrollWithJavaScriptExample`, `InfiniteScrollExample`, `SafariCertificateWarningExample`, `interview.HighlightElementExample`, `InputWithoutSendKeysExample`, `shadowdom.ShadowRootExample`, `advanced.BrokenLinksImagesExample` | When JavaScript helps (scrolling, reading the page) and when it hides real bugs; a page that loads more as you scroll; Shadow DOM with `getShadowRoot()`; broken pictures and link status codes. |
| 14 | Tables | `tables.WebTableExample`, `TableRowCheckboxExample`, `SortableTableExample`, `PaginatedTableExample`, `interview.ItemsPriceTotalExample` | Rows, cells, finding a row by its text, computing values from a table; checking the order after sorting; reading every page of a table in pages. |
| 15 | Calendars and dates | `calendars.*` (4 classes) | Typing into a date field vs clicking a pop-up calendar; computing a future date. |
| 16 | Files | `advanced.FileUploadRobotExample`, `FileDownloadExample`, `ZipFileExample` | `sendKeys(path)` for uploads; telling Chrome where to save downloads; waiting for the file. |
| 17 | Screenshots | `screenshots.*` (5 classes) | Page, element and cropped screenshots; AShot for the full page; Robot for alerts. |
| 18 | Cookies, storage and logins | `cookies.SaveCookiesExample`, `UseStoredCookiesExample`, `advanced.WebStorageExample` | Saving a session and reusing it; you must be on the cookie's site before adding it; local versus session storage. |
| 19 | Certificates, HTTP login pop-ups and other browser questions | `advanced.handleUntrustedSSL_*` (3), `HttpBasicAuthenticationExample`, `GeolocationExample`, `NotificationsExample` | `acceptInsecureCerts`; `HasAuthentication` for Basic auth; a made-up location through `executeCdpCommand`; notifications allowed or blocked with a preference. |
| 20 | The Robot class (operating system input) | `robot.*`, `interview.WaysToRefreshExample`, `WaysToPressEnterExample` | What Robot can do that Selenium cannot, why it is fragile, and why every key press needs a release. |
| 21 | Browser extensions and special setups | `advanced.WeatherExtensionExample`, `DictionaryExtensionExample`, `ClipboardCopyPasteExample`, `capabilities.AttachToRunningBrowserExample`, `OperaPrivateExample` | Loading your own Manifest V3 extension with `installWebExtension` (BiDi) and driving its pages; Opera through ChromeDriver with operadriver; attaching to a running Chrome. CI runs all of them. |
| 22 | Running everything | `scripts/run-examples.sh`, `.github/workflows/` | Running many examples, timeouts, a virtual screen on Linux, CI on every pull request. |
| 23 | Interview questions | `interview.*` and [interview-prep.md](interview-prep.md) | Common "how would you…" questions with working answers. |
| 24 | Next: a build tool and a test framework | [enterprise-notes.md](enterprise-notes.md) | What Maven, TestNG or JUnit, the Page Object Model and Selenium Grid add, and when you need them. |

## After this repository

These examples are plain `main` methods on purpose, so one file shows one idea. Real projects add:

1. **A build tool** (Maven or Gradle) to manage the jars in `libraries.txt` for you.
2. **A test framework** (TestNG or JUnit 5) for assertions, reports, grouping and parallel runs.
3. **The Page Object Model** so locators live in one place.
4. **Configuration and a driver factory** so one setting switches browser, headless mode or Grid.
5. **Selenium Grid or a cloud provider** to run many browsers at once.

[enterprise-notes.md](enterprise-notes.md) explains each step and when it is worth it.
