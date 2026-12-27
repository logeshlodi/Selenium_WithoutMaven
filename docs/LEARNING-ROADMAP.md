# Learning roadmap

Work through the examples in this order. Each step names the classes to read and run, what to look for,
and where the topic continues. Run any example with `./scripts/run.sh <package.Class>` from the
`Selenium_WithoutMaven` folder (or right-click > Run As > Java Application in Eclipse).

Browser examples open public practice sites, which can change; [LIVE-SITES.md](LIVE-SITES.md) lists the site
of each one. Most also have a local copy in `practice-pages/` for when you are offline:
`JAVA_OPTS=-Dpages=local ./scripts/run.sh <package.Class>`. `examples.txt` lists every example with its kind.

| Step | Topic | Examples (package.Class) | What to notice |
| --- | --- | --- | --- |
| 1 | Installation | — | Install a JDK (21 or newer) and Chrome. No driver download: Selenium Manager does it. See the README. |
| 2 | Project setup without a build tool | `scripts/fetch-libs.sh`, `scripts/build.sh`, `libraries.txt` | Every jar Selenium needs, the classpath, and what `javac` and `java` actually run. |
| 3 | First script | `InterviewQuestions.PrintTitle` | Start a browser, open a page, read the title, `quit()`. |
| 4 | Browser options | `desiredCapabilitiesExamples.chromeIncognitoExamples`, `edgeIncognitoExamples`, `firefoxIncognitoExamples`, `InterviewQuestions.differentWays_Maximize` | `ChromeOptions` and friends replace Selenium 3's `DesiredCapabilities`. |
| 5 | Locators and basic elements | `seleniumWebElementExamples.editFieldsExamples`, `buttonExamples`, `hyperLinkExamples`, `checkBoxExample`, `radioButtonExampes` | `By.id`, `By.name`, XPath, CSS, link text; `isSelected`, `isEnabled`, `getCssValue`, `getLocation`. |
| 6 | Drop-downs and auto-complete | `seleniumWebElementExamples.handleDropDown_TestLeaf`, `handleDropDown_letCode`, `autoCompletionExamples`, `InterviewQuestions.GetGoogleSuggestions` | The `Select` class for `<select>`; clicking list items for custom drop-downs. |
| 7 | Exceptions you will meet | `seleniumExceptionsExamples.*` (8 classes) | What causes each exception and the usual fix. |
| 8 | Waits | `waitConceptExamples.ImplicitWait`, `ExplicitWait_*` (4), `FluentWaitExample`, `Fluent_Wait_Function`, `Fluent_Wait_Predicate` | Why `Thread.sleep` is a smell; implicit vs explicit vs fluent; lambdas as conditions. |
| 9 | Mouse and keyboard (Actions) | `dragAndDropExamples.*` (7 classes), `InterviewQuestions.TextUnderlinedOrNot` | Hover, right-click, drag and drop, click-and-hold, Ctrl+click, `perform()`. |
| 10 | Frames | `framesHandlingExamples.handlingIFrames_LetCode`, `handlingIFrames_TestLeaf`, `seleniumExceptionsExamples.NoSuchFrameExceptionExample` | Switch by name, index or WebElement; `parentFrame()` vs `defaultContent()`. |
| 11 | Windows and tabs | `windowHandlingExamples.windowHandling_letCode`, `windowHandling_LearnAutomation`, `InterviewQuestions.UST_AutomationQuestion` | Window handles, why a `Set` has no order, `newWindow(WindowType.TAB)`. |
| 12 | Alerts | `seleniumWebElementExamples.alertExamples`, `waitConceptExamples.ExplicitWait_alertIsPresent`, `seleniumExceptionsExamples.UnhandledAlertExample` | alert, confirm and prompt; a page "modal" is not an alert. |
| 13 | JavaScript execution | `javascriptExecutorExamples.scrollDownExamples`, `handleSSLExamples`, `InterviewQuestions.HighLight`, `inputWithoutSendKeysExample` | When JavaScript helps (scrolling, reading the page) and when it hides real bugs. |
| 14 | Tables | `dynamicTablesExamples.dynamicTable_TestLeaf`, `dynamicTable_letCode`, `InterviewQuestions.ItemsPrice` | Rows, cells, finding a row by its text, computing values from a table. |
| 15 | Calendars and dates | `calendarExamples.*` (4 classes) | Typing into a date field vs clicking a pop-up calendar; computing a future date. |
| 16 | Files | `advanceSeleniumExamples.fileUploadExamples`, `fileDownloadExamples`, `zipFileExamples` | `sendKeys(path)` for uploads; telling Chrome where to save downloads; waiting for the file. |
| 17 | Screenshots | `takesScreenShotExamples.*` (5 classes) | Page, element and cropped screenshots; AShot for the full page; Robot for alerts. |
| 18 | Cookies and logins | `cookiesExamples.ReadCookieDetails`, `useStoredCookie` | Saving a session and reusing it; you must be on the cookie's site before adding it. |
| 19 | Certificates and HTTP login pop-ups | `advanceSeleniumExamples.handleUntrustedSSL_*` (3), `httpWindowAuthenicationExamples` | `acceptInsecureCerts`; `HasAuthentication` for Basic auth. |
| 20 | The Robot class (operating system input) | `robotClassExamples.*`, `InterviewQuestions.differentWays_Refresh`, `differentWays_GoogleSearch` | What Robot can do that Selenium cannot, why it is fragile, and why every key press needs a release. |
| 21 | Browser extensions and special setups | `advanceSeleniumExamples.AutomateWeatherApp`, `ChromeExtDictionary`, `clipBoardCopyPasteExamples`, `desiredCapabilitiesExamples.runInExistingBrowserExamples`, `operaIncognitoExamples` | Loading your own Manifest V3 extension with `installWebExtension` (BiDi) and driving its pages; Opera through ChromeDriver with operadriver; attaching to a running Chrome. CI runs all of them. |
| 22 | Running everything | `scripts/run-examples.sh`, `.github/workflows/` | Running many examples, timeouts, a virtual screen on Linux, CI on every pull request. |
| 23 | Interview questions | `InterviewQuestions.*` and [INTERVIEW-PREP.md](INTERVIEW-PREP.md) | Common "how would you…" questions with working answers. |
| 24 | Next: a build tool and a test framework | [ENTERPRISE-NOTES.md](ENTERPRISE-NOTES.md) | What Maven, TestNG or JUnit, the Page Object Model and Selenium Grid add, and when you need them. |

## After this repository

These examples are plain `main` methods on purpose, so one file shows one idea. Real projects add:

1. **A build tool** (Maven or Gradle) to manage the jars in `libraries.txt` for you.
2. **A test framework** (TestNG or JUnit 5) for assertions, reports, grouping and parallel runs.
3. **The Page Object Model** so locators live in one place.
4. **Configuration and a driver factory** so one setting switches browser, headless mode or Grid.
5. **Selenium Grid or a cloud provider** to run many browsers at once.

[ENTERPRISE-NOTES.md](ENTERPRISE-NOTES.md) explains each step and when it is worth it.
