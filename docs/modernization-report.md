# Modernization and validation report

> **Update, December 2026:** the 44 "local-page" examples below (and two "manual" ones) now open live practice
> sites by default, with the local copies kept for the fast build. [LIVE-SITES.md](LIVE-SITES.md) has the current
> site of every example; the tables below describe the first modernization.

Repository: `logeshlodi/Selenium_WithoutMaven` · Modernized December 2026 in three pull requests
(build and tooling, runnable examples, documentation).

## Executive summary

The repository was a rich set of Selenium examples that only ran on its author's laptop: Eclipse pointed at
jars on a `D:\` drive, one example did not compile against current Selenium, many examples opened demo pages
that no longer exist, and build output and a copyrighted book were committed. It now builds anywhere with plain
`javac` (still no Maven), uses Selenium 4.55 on Java 21+, and **every example that can run unattended is run in
CI**: 2 offline, 44 local-page and 31 live-site examples pass on Chrome, Firefox and Edge.

| Measure | Before | After | Notes |
| --- | --- | --- | --- |
| **Overall** | **38 / 100** | **85 / 100** | |
| Learning quality | 70 | 90 | Same topics and order; every example runs and explains why |
| Enterprise readiness | 15 | 60 | CI, checksums, no secrets; deliberately no framework or POM (see ENTERPRISE-NOTES) |
| Interview readiness | 55 | 88 | Interview guide per topic, linked to working code |
| Code quality | 45 | 80 | Bugs fixed, waits instead of sleeps, quit in finally; original class names kept |
| Maintainability | 25 | 85 | Reproducible build, example catalogue, weekly update and live-site checks |
| Documentation | 5 | 90 | There was no README; now README plus five guides |

Scores are a judgement against the goals in the modernization brief (learning, interview and portfolio
reference), not an automated metric.

## Validation results

| Check | Result |
| --- | --- |
| Compile, Ubuntu + Windows, Java 21 + 25, warnings as errors | 4 of 4 pass |
| Jars downloaded and checksum-verified from an empty `lib/` | 42 of 42 |
| Offline examples (no browser) | 2 of 2 pass |
| Local-page examples (Chrome and Firefox, no internet) | 44 of 44 pass |
| Live-site examples (Chrome, Firefox, Edge) | 31 of 31 pass |
| Manual examples (extensions, clipboard, Opera, attach to running Chrome) | 5, not run in CI (each explains why and how to run it) |

**Could not be validated automatically, and why**
- `AutomateWeatherApp`, `ChromeExtDictionary`: depend on third-party Chrome extensions; current Chrome releases
  may refuse old extensions, and one depends on its publisher's weather service.
- `clipBoardCopyPasteExamples`: needs a desktop session with a system clipboard.
- `operaIncognitoExamples`: needs Opera installed and a matching driver.
- `runInExistingBrowserExamples`: needs a Chrome you started yourself with a debugging port.
- `httpWindowAuthenicationExamples` way 3 (the extension) and `fileUploadExamples` way 2 (Robot and the file
  dialog) are optional paths; their default paths are validated.

## File-by-file review

Every changed source file. Five examples needed no change: `handleUntrustedSSL_Chrome`, `handleUntrustedSSL_Edge`,
`draggableExample_dragAndDropBy`, `droppableExample_dragAndDrop`, `selectableExample_keyDown` (they compile and pass as they were).
"Runs offline" means the example now uses `practice-pages/` and passes in CI; "Live, passes" means it uses a public
site and passed in CI on the final run.

| File (src/...) | Purpose | Problems found | Changes made | Result |
| --- | --- | --- | --- | --- |
| `InterviewQuestions/GetGoogleSuggestions` | Click an auto-suggestion | Google shows bot checks; Thread.sleep(5000) | Local search page; explicit wait; quit() | Runs offline |
| `InterviewQuestions/HighLight` | Highlight an element with JS | Google btnK hidden/bot checks; commented driver path | Local search page; try/finally quit | Runs offline |
| `InterviewQuestions/ItemsPrice` | Sum a table column | Footer XPath assumed no <tr>; printed Fail only | CSS `tfoot td`; AssertionError on mismatch; quit in finally | Live, passes |
| `InterviewQuestions/PrintTitle` | Title via JavaScript | Never quit the browser | Compare with getTitle(); quit() | Live, passes |
| `InterviewQuestions/SearchResultLinks` | Print result links | Google bot checks; sleep | Local search page; wait for results | Runs offline |
| `InterviewQuestions/TextUnderlinedOrNot` | CSS before/after hover | Google page changed | Local page with hover underline | Runs offline |
| `InterviewQuestions/UST_AutomationQuestion` | New window round trip | Hard-coded driver path; retailer site changed; assumed Set order | Local windows page; remove parent handle instead of get(1) | Runs offline |
| `InterviewQuestions/activeElementExamples` | activeElement and PageFactory | Google page; field without @FindBy | Local page; @FindBy(name = "q") | Runs offline |
| `InterviewQuestions/differentWays_GoogleSearch` | Four ways to submit | Only way 4 ran; Google | Pick the way by argument; local page | Runs offline |
| `InterviewQuestions/differentWays_Maximize` | Ways to size the window | Options never passed; flag misspelt `==start-maximized` | Pass options; `--start-maximized`; quit | Live, passes |
| `InterviewQuestions/differentWays_Refresh` | Four ways to refresh | Old leafground path | Leafground home; quit in finally | Live, passes |
| `InterviewQuestions/inputWithoutSendKeysExample` | Type with JavaScript | Google; never showed the result | Local page; read back with getDomProperty | Runs offline |
| `advanceSeleniumExamples/AutomateWeatherApp` | Drive a Chrome extension | No quit; extension may be refused by current Chrome | quit(); marked manual with a note | Manual |
| `advanceSeleniumExamples/ChromeExtDictionary` | Drive a Chrome extension | No quit | quit(); marked manual | Manual |
| `advanceSeleniumExamples/clipBoardCopyPasteExamples` | Read the OS clipboard | No quit | quit in finally; marked manual | Manual |
| `advanceSeleniumExamples/fileDownloadExamples` | Download and check files | Dead page; personal Downloads path; sleep | Local page; Chrome download prefs; wait for each file | Runs offline |
| `advanceSeleniumExamples/fileUploadExamples` | Upload a file | Dead page; personal file path; Robot only | sendKeys(path) by default, Robot as way 2; repo sample file | Runs offline |
| `advanceSeleniumExamples/handleUntrustedSSL_Firefox` | Certificate errors in Firefox | Crashed with InsecureCertificateException (by design, unexplained) | Shows both false (exception) and true | Live, passes |
| `advanceSeleniumExamples/httpWindowAuthenicationExamples` | HTTP Basic login | Extension-only; browser left open | HasAuthentication (default), URL credentials, extension as way 3; check result | Live, passes |
| `advanceSeleniumExamples/zipFileExamples` | Selenium Zip helper | Unzipped a committed copyrighted book | Zips and unzips testdata/zip-sample into output/ | Offline, passes |
| `calendarExamples/handleCalendar_clickDatePicker` | Navigate a pop-up calendar | Airline page and ids gone; date in 2019; unbounded recursion | jQuery UI demo; date 40 days ahead; bounded loop; check value | Live, passes |
| `calendarExamples/handleCalendar_usingList` | Pick a day by looping | Blog page; no wait | jQuery UI demo in its iframe; quit | Live, passes |
| `calendarExamples/handleCalendar_usingXpath` | Pick a day by XPath | Blog page | jQuery UI demo | Live, passes |
| `calendarExamples/handleCalendar_usingSendKeys` | Type a date and time | Demo page changed; digits did not match the comment | Local datetime page; consistent mm/dd/yyyy; read back | Runs offline |
| `cookiesExamples/ReadCookieDetails` | Save cookies after login | Writers not closed on error; file in project root; demo site changed | Local login page (the-internet only accepts its session on the connection that made it); try-with-resources; output/Cookies.data; wait for login | Runs offline |
| `cookiesExamples/useStoredCookie` | Reuse saved cookies | Added cookies before opening the site; every expiry set to now; `new Boolean` | Open site, clear fresh cookies, add saved ones, verify Secure Area | Runs offline |
| `desiredCapabilitiesExamples/chromeIncognitoExamples` | Incognito | No quit | quit; stable site | Live, passes |
| `desiredCapabilitiesExamples/edgeIncognitoExamples` | InPrivate | Flag `InPrivate` did nothing; no quit | `-inprivate`; quit | Live, passes |
| `desiredCapabilitiesExamples/firefoxIncognitoExamples` | Private window | Personal profile path in comment | Fresh profile with private browsing; quit | Live, passes |
| `desiredCapabilitiesExamples/operaIncognitoExamples` | Opera | Entire file commented out (OperaDriver removed in 4.10) | ChromeDriver with Opera binary path | Manual |
| `desiredCapabilitiesExamples/runInExistingBrowserExamples` | Attach to running Chrome | Options never passed; dead page; random port | Pass options; port 9222 or argument; steps in Javadoc | Manual |
| `dragAndDropExamples/Example_moveToElement` | Hover menu | Store menu changed | Local hover menu page | Runs offline |
| `dragAndDropExamples/RightClick` | Right-click | Hard-coded driver path; playground page gone | the-internet context menu; quit | Live, passes |
| `dragAndDropExamples/droppableExample_clickAndHold` | Drag with clickAndHold | Never quit; misleading comment | quit; comment corrected | Live, passes |
| `dragAndDropExamples/sortableExample` | Sort a list | No release(): item left under the mouse | release() added | Live, passes |
| `dynamicTablesExamples/dynamicTable_TestLeaf` | Read a table | Dead page; hard-coded driver path; index loops tied to old layout | Local table page; loops start at tbody/tr[1]; following-sibling XPath | Runs offline |
| `dynamicTablesExamples/dynamicTable_letCode` | Find a row and tick it | Hidden styled checkbox not clickable; printed fail; never quit | JavaScript click explained; AssertionError; quit | Live, passes |
| `framesHandlingExamples/handlingIFrames_LetCode` | Frames and nested frames | Inner frame index changed | Inner frame found by src | Live, passes |
| `framesHandlingExamples/handlingIFrames_TestLeaf` | Frames and nested frames | Frame indexes and names changed | frameToBeAvailableAndSwitchToIt by src and name | Live, passes |
| `javascriptExecutorExamples/handleSSLExamples` | JS and certificate pages | Used an Internet Explorer-only script | acceptInsecureCerts, then read the page with JS | Live, passes |
| `javascriptExecutorExamples/scrollDownExamples` | Scrolling with JS | Tutorial site | Local long page | Runs offline |
| `robotClassExamples/RobotMouseEvent` | Robot mouse | Dead page; close() instead of quit(); Enter pressed but never released (the key stayed down for the whole machine and answered other programs' dialogs) | Local edit page; keyRelease; quit() | Runs offline (virtual screen) |
| `robotClassExamples/scrollDownExamples_usingRobot` | Robot keys | Tutorial site | Local long page | Runs offline (virtual screen) |
| `seleniumExceptionsExamples/* (7 browser classes)` | One exception each | Pages on a personal C: drive or Google; programs crashed on purpose and left browsers open | Local pages; catch and print the expected exception; quit in finally; Selenium 4 names (ElementNotInteractableException) | Run offline |
| `seleniumExceptionsExamples/UnreachableBrowserExample` | Unreachable browser | Needed Internet Explorer (retired) | RemoteWebDriver to an unused Grid port: SessionNotCreatedException | Offline, passes |
| `seleniumWebElementExamples/alertExamples` | alert, confirm, prompt, page modal | Dead page; no waits | Local page with ids; wait for each dialog; check the result text | Runs offline |
| `seleniumWebElementExamples/autoCompletionExamples` | Auto-complete list | Dead page | Local page | Runs offline |
| `seleniumWebElementExamples/buttonExamples` | Button position, colour, size | Locators for the old site | Local page with the same ids | Runs offline |
| `seleniumWebElementExamples/checkBoxExample` | Check boxes | Locators for the old site | Local page | Runs offline |
| `seleniumWebElementExamples/editFieldsExamples` | Text boxes | Dead page; personal email; isEnabled() asked of a label | Local page; example.com address; ask the input | Runs offline |
| `seleniumWebElementExamples/handleDropDown_TestLeaf` | Select class | Ids from the old site | Local page | Runs offline |
| `seleniumWebElementExamples/handleDropDown_letCode` | Select and custom drop-downs | Never quit | quit | Live, passes |
| `seleniumWebElementExamples/hyperLinkExamples` | Links and broken links | Locators for the old site | Local page with a 404 page | Runs offline |
| `seleniumWebElementExamples/radioButtonExampes` | Radio buttons | Absolute XPaths | Local page; ids | Runs offline |
| `seleniumWebElementExamples/tooltipExample_usingActionClass` | Hover tooltip | demoqa rebuilt its tooltip page | Local page with a script-drawn tooltip | Runs offline |
| `seleniumWebElementExamples/tooltipExample_usingTitleAttribute` | Tooltip attributes | Blog page; Bootstrap 3 attribute only | Local page; title and data-bs-title | Runs offline |
| `takesScreenShotExamples/* (5 classes)` | Screenshots | Saved to D:\Java Workplace; demoqa logo XPath gone | ScreenShots/ relative path; stable elements | Live, passes |
| `waitConceptExamples/ExplicitWait_* (4 classes)` | Explicit waits | Dead pages; sleep before accept | Local waits page; wait for the alert | Runs offline |
| `waitConceptExamples/FluentWaitExample` | FluentWait | Travel site blocks bots; anonymous class | Local page; lambda | Runs offline |
| `waitConceptExamples/Fluent_Wait_Function` | FluentWait with a Function | Polling 30 s with a 30 s timeout (one check) | Poll every second; local page | Runs offline |
| `waitConceptExamples/Fluent_Wait_Predicate` | FluentWait with a condition | Guava Predicate never used (until(Predicate) removed) | Lambda returning Boolean, actually waited on | Runs offline |
| `waitConceptExamples/ImplicitWait` | Implicit wait | setScriptTimeout removed (did not compile); 300 s wait; bus site | scriptTimeout; 30 s; local page | Runs offline |
| `windowHandlingExamples/windowHandling_LearnAutomation` | Close pop-ups | Hard-coded driver path; job site no longer opens pop-ups | Local page opens two pop-ups; wait for them | Runs offline |
| `windowHandlingExamples/windowHandling_letCode` | Switch windows | LetCode windows page removed (404) | the-internet windows page; newWindow(TAB) | Live, passes |
| `support/PracticePages (new)` | Serve local pages | - | JDK HttpServer on loopback, only practice-pages/ and testdata/ | - |

**Other files**

| File | Change | Reason |
| --- | --- | --- |
| `.classpath`, `.settings/*` | Generated from `libraries.txt`; JavaSE-21; UTF-8 project encoding | Absolute `D:\` jar paths and Java 15 |
| `bin/` (84 files) | Removed, ignored | Compiled output |
| `Books/`, `Books.zip` | Removed | A commercial book (not redistributable) used only to demo unzipping |
| `Cookies.data` | Removed, now written to `output/` | Generated file holding tracking cookies |
| `Extension/.crx` | Removed | Byte-for-byte duplicate of `ChromeExtDictionary.crx` with no name |
| `ScreenShots/*.png` (5) | Removed, folder kept with `.gitkeep` | 2021 run output |
| `libraries.txt`, `scripts/*` | New | The no-Maven build |
| `examples.txt`, `scripts/run-examples.sh` | New | Catalogue and runner for every example |
| `practice-pages/*` (25), `testdata/*` | New | Replacements for dead or bot-blocking sites |
| `.github/workflows/*`, `dependabot.yml` | New | CI, live-site checks, weekly library check |
| `.gitignore`, `.gitattributes`, `.editorconfig`, `.vscode/` | New | Hygiene and IDE support |
| `README.md`, `docs/*`, community files | New | Documentation |

**Breaking changes:** run `scripts/fetch-libs` once after pulling; Eclipse needs a Java 21+ JRE; run examples
from the `Selenium_WithoutMaven` folder (the IDE default). Class names and packages are unchanged.

## Dependency report

| Library | Before | After | Note |
| --- | --- | --- | --- |
| selenium-java (and its modules) | 4.19.1 | 4.55.0 | Latest stable |
| devtools | v85, v121–v123 | v157–v159 + latest | Follow Selenium |
| guava | 33.1.0 | 33.8.0 | via Selenium |
| opentelemetry | 1.36.0 | 1.68.0 | via Selenium |
| byte-buddy | 1.14.12 | 1.18.17 | via Selenium |
| ashot | 1.5.4 | 1.5.4 | Last release (2019); unmaintained but works |
| commons-io (for AShot) | 2.5 (old, has a known path-traversal CVE) | 2.22.0 | Overridden |
| gson (for AShot) | 2.6.2 | 2.15.0 | Overridden |
| webdrivermanager | 5.7.0 | removed | Unused in code; Selenium Manager replaces it |
| GitHub Actions | none | checkout v7, setup-java v6, upload-artifact v7 | Dependabot keeps them current |

**Deprecated or removed APIs replaced:** `setScriptTimeout` (removed), `new Boolean(String)` (marked for
removal), `DesiredCapabilities.chrome()` (removed; already commented), `OperaDriver` (removed in 4.10),
Guava `Predicate` waits (removed), `ElementNotVisibleException` (now `ElementNotInteractableException`),
Internet Explorer driver usage (browser retired), Bootstrap 3 `data-original-title` (now `data-bs-title`).

**Recommended next:** move to a maintained full-page screenshot approach (Firefox's `getFullPageScreenshotAs`,
or Chrome DevTools `Page.captureScreenshot` with `captureBeyondViewport`) and drop AShot.

## Code quality report

- **Duplicate code:** each example repeats browser start-up on purpose (one file, one idea). The only shared
  helper is `PracticePages`.
- **Complexity:** low; the longest examples (`handleDropDown_TestLeaf`, `dynamicTable_TestLeaf`) are linear scripts.
- **Naming:** many classes do not follow Java's `UpperCamelCase` (`alertExamples`, `radioButtonExampes`) and one
  package is capitalised (`InterviewQuestions`). They are kept so links, notes and bookmarks to the original
  lessons still work; renaming is listed under future improvements.
- **Test quality:** examples that check something now throw `AssertionError` on failure; exception examples assert
  that the expected exception happened.
- **Coverage:** every example is exercised in CI except the five manual ones.
- **Removed:** dead commented-out driver paths, personal paths and emails, unused imports where touched.
  Educational commented alternatives were kept.

## Compatibility report

| Item | Supported | Tested in CI |
| --- | --- | --- |
| Java | 21 and newer (`--release 21`) | Temurin 21 and 25 |
| Maven / Gradle | not used (maintainers' `resolve-libraries.sh` borrows Maven 3 or its Docker image) | resolver run locally |
| Node | not used | — |
| Operating system | Windows, macOS, Linux | Ubuntu and Windows (compile); Ubuntu (browsers) |
| Browsers | Chrome, Edge, Firefox; Safari possible on macOS | Chrome 159, Firefox, Edge 159 |

## Risk report

| Level | Risk | Mitigation |
| --- | --- | --- |
| High | Public practice sites change without notice (several did during this work) | Local pages for the most fragile ones; weekly live-site run shows breakage early |
| Medium | Third-party `.crx` extensions in `Extension/` (licence and safety unknown) | Examples are manual and documented; consider removing them or linking to the publisher instead |
| Medium | AShot is unmaintained | Pinned with current commons-io and gson; replacement noted above |
| Medium | Dependabot cannot update `libraries.txt` | Weekly `library-updates` job and documented upgrade steps |
| Low | Robot-class examples depend on screen layout and focus | Marked in comments; run on a virtual screen in CI |
| Low | Selenium Manager needs internet on first run | Documented mirror and proxy settings |

## Future improvements

**High priority**
- Decide whether to keep the third-party `.crx` files.

**Medium priority**
- Add Selenium 4 relative locators, Shadow DOM and WebDriver BiDi (console logs, network) examples.
- Rename classes and the `InterviewQuestions` package to Java conventions, with a note mapping old names.
- Replace AShot.

**Nice to have**
- A Selenium Grid example with Docker Compose.
- A short "same example with Maven and TestNG" comparison pointing to the `Selenium_Maven` and `TestNG_Maven` repositories.

## Migration notes

1. Pull the changes, then run `scripts/fetch-libs` (jars now live in `lib/`, not on `D:\`).
2. In Eclipse, refresh the project and make sure a Java 21+ JRE is configured.
3. Old screenshots, the book and the generated cookie file are gone from the repository; your local copies are untouched.
4. Run examples from the project folder; local-page examples start their own small web server.
