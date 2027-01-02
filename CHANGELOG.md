# Changelog

## Unreleased

- Beginner kit, the same layout as in the other learning repositories (January 2027):
  - `docs/learning/`: [start here](docs/learning/start-here.md), a [learning order](docs/learning/README.md)
    with Read, Run, Try and Check for each step, chapters 0 to 5 in plain English with a cricket comparison for
    every idea, a [chapter template](docs/learning/chapter-template.md) and a [glossary](docs/learning/glossary.md);
  - a worked example on a live cricket scoreboard: the practice page `practice-pages/cricket/scoreboard.html`,
    the test data `testdata/cricket-batters.csv`, and the package `classic/cricket` (`StrikeRate` and
    `StrikeRateExample`, a check without a browser; `ScoreboardPage`, a page object; `CricketScoreboardExample`,
    locators, waits, a table, test data and a drop-down). Both examples are `offline` in `examples.txt`, so the
    pull-request build runs them. 100 examples now. Teams and players are made up;
  - [cheat sheet](docs/cheat-sheet.md), [architecture](docs/architecture.md) with three Mermaid diagrams, and an
    [enhancement plan](docs/enhancement-plan.md).
- CI: new `docs.yml` (links and anchors, Markdown rules, Mermaid diagrams, actionlint) and `security.yml` (CodeQL for
  Java and the workflows, gitleaks on each change's commits, dependency review). The build already adds the example
  results to every run's page.

- Every common control now has an example (December 2026 coverage audit, aligned with learn-selenium-java's
  classic programs): `webelements.TextAreaExample`, `SliderExample`, `ReactSelectExample`,
  `shadowdom.ShadowRootExample`, `tables.PaginatedTableExample` (DataTables' demo), `SortableTableExample`,
  `actions.DoubleClickExample`, `KeyPressesExample`, `javascript.InfiniteScrollExample`,
  `waits.DisappearingElementsExample`, `advanced.WebStorageExample`, `BrokenLinksImagesExample`,
  `GeolocationExample` and `NotificationsExample`, each on a live practice site with a local copy in
  `practice-pages/`. `PracticePages` answers `theinternet/status_codes/<code>`. 98 examples now (`examples.txt`).
- Restored from the old version (December 2026 audit of the first-version examples and the `laptop-files`
  branch against `main`; details in `docs/migration-notes.md`):
  - `calendars.FlightSearchDatePickerExample`: the whole flight-search flow of `handleCalendar_clickDatePicker`
    (From, To, date, "Find Flights" with JavaScript, the flights table), on `practice-pages/spicejet/flight-search.html`;
  - `javascript.SafariCertificateWarningExample`: way 1 again, Safari's own
    `CertificateWarningController.visitInsecureWebsiteWithTemporaryBypass()` (macOS only); the Chrome way stays;
  - `capabilities.AttachToRunningBrowserExample`: the read, clear and enabled steps after attaching;
  - `webelements.SelectDropDownExample`: `getWrappedElement()`;
  - `screenshots.TimestampedScreenshotExample`, which learn-selenium-java had and this mirror did not.
  84 examples now (`examples.txt`).
- Renamed to the naming convention shared by all the learning repositories (nothing an example does has
  changed; CI runs the same examples):
  - every example is under the base package `io.github.logeshlodi.selenium`, in
    `src/io/github/logeshlodi/selenium/classic/<topic>/`, with the same package and class names as the
    classic programs in `Selenium_Maven`; `support/` is `io.github.logeshlodi.selenium.support`;
  - packages are short lowercase topics (`waitConceptExamples` is `waits`, `seleniumWebElementExamples` is
    `webelements`, ...), and classes are PascalCase names ending in `Example` (`ExplicitWait_alertIsPresent`
    is `ExplicitWaitAlertIsPresentExample`; `UST_AutomationQuestion`, named after a company, is
    `SwitchToNewWindowExample`);
  - unclear variable names (`ele`, `ck`, `list`, `s`, lambda `d`...) say what they hold;
  - `Extension/` is `extensions/` (with kebab-case `.crx` names), `ScreenShots/` is `screenshots/`, and the
    docs are lowercase kebab-case;
  - `examples.txt`, the scripts' examples and the workflows use the full class names.
  Every old and new name: `docs/migration-notes.md`.

### Interview notes (December 29, 2026)

- Added "How to explain this repo in an interview" to `docs/interview-prep.md`: a two-minute answer, design choices and their trade-offs, one problem solved (making the build run anywhere without Maven), follow-up questions and what to improve next. The README links it.

## Extensions and Opera run too (December 2026)

- `WeatherExtensionExample` and `DictionaryExtensionExample` (were `AutomateWeatherApp` and `ChromeExtDictionary`) no longer load third-party `.crx` files (Google Chrome 137+
  ignores `--load-extension`, and the dictionary one was Manifest V2). They install `extensions/weather-panel` and
  `extensions/word-lookup`, two small Manifest V3 extensions written for this repository, with
  `driver.installWebExtension(path)` over WebDriver BiDi, and check what they show. `examples.txt` kind: `live`, so `live-sites.yml` runs them.
- `OperaPrivateExample` finds Opera and operadriver (argument, `-Dopera.binary`/`-Dopera.driver`, `OPERA_BINARY`/
  `OPERA_DRIVER`, or the usual install folders), sends `w3c: true` so operadriver accepts the session, and checks
  the page opened. `live-sites.yml` installs Opera and the matching operadriver (`.github/scripts/install-opera.sh`).
- No example is `manual` any more. The old `.crx` files in `extensions/` are no longer used by any example
  (`http-window-authentication.crx` only by way 3 of `HttpBasicAuthenticationExample`).
- `SearchSuggestionsExample` waits for Wikipedia's page to load, waits 20 seconds for the suggestions and types
  again once if none show; `UntrustedCertificateEdgeExample` sets a 30-second page-load timeout and tries once more.

## Every example on its live site (December 2026)

- 46 examples that opened only the hand-made pages in `practice-pages/` (44 `local`, plus
  `runInExistingBrowserExamples` and `clipBoardCopyPasteExamples`, which were `manual`) now open a live practice
  site by default: the original site where it still works, otherwise the-internet, Selenium's test pages, jQuery UI
  demos, LeafGround's new pages, Wikipedia (instead of Google, which shows a bot check) or Sauce Demo.
  See [docs/live-sites.md](docs/live-sites.md).
- `practice-pages/` now holds copies of those live pages with the same ids and names; `-Dpages=local` opens them.
  The old generic pages (and `testdata/downloads/`) are gone.
- `examples.txt`: 77 `live` examples (46 with a `local-copy`), 3 `manual`, 2 `offline`. `run-examples.sh local`
  runs the local copies; the live-sites workflow runs all 77 on their sites.
- Each changed example has a "Dec 2026" note and checks what it teaches with the new `support/Check`.

## Laptop files (December 2026)

- Sorted the `laptop-files` branch (commit 358a4775). Nothing in it was new source. Every one of its 84 deleted
  `bin/**/*.class` files has its `.java` source on master. Its IDE edits (JRE switched to the local JDK, a VS Code
  filter in `.project`, an m2e prefs file) stay local.
- `.gitignore`: `/target/` from the laptop `.gitignore`, plus the m2e and apt prefs files that Eclipse or VS Code create.
- Setup guide: how to keep IDE edits to `.classpath`, `.project` and `.settings` out of commits.

## Project folder flattened (December 2026)

- The project files moved from the `Selenium_WithoutMaven/` subfolder to the repository root, so a clone opens
  straight into the project. CI, Dependabot, ignore rules and docs now use root paths.

## 2026-12 modernization

### Build and tooling (pull request 1)
- Jars listed in `libraries.txt` with SHA-256 checksums and downloaded by `scripts/fetch-libs.sh` / `.ps1`,
  replacing an Eclipse classpath that pointed at one computer's `D:\` drive. Still no Maven or Gradle.
- `build`, `run`, `eclipse-classpath`, `check-updates` and `resolve-libraries` scripts.
- Selenium 4.19.1 to 4.55.0; Java 15 to Java 21 (`--release 21`, also tested on 25); AShot 1.5.4 kept with
  current commons-io and gson; WebDriverManager removed (unused; Selenium Manager does its job).
- Compile fixes (`setScriptTimeout` removed in Selenium 4) and zero compiler warnings.
- Removed committed build output, old screenshots, a copyrighted book PDF and zip, a duplicate `.crx` and
  generated cookie data; removed personal paths and `System.setProperty` driver paths.
- CI on Ubuntu and Windows with Java 21 and 25; weekly library update check; Dependabot for Actions.

### Runnable examples (pull request 2)
- 25 local practice pages served by a small JDK web server (`support/PracticePages`), replacing demo sites
  that changed or went offline and search pages that block automated browsers.
- Live examples moved to working pages (jQuery UI date picker, the-internet, current LetCode and Leafground pages).
- Bugs fixed: options never passed to the driver, misspelt Chrome flag, polling equal to timeout,
  unused Guava predicate, cookies added before opening the site, cookies given an expiry of "now",
  `isEnabled()` asked of a label, frames switched by changing indexes, missing `quit()` calls,
  `Thread.sleep` replaced with waits.
- Exception examples now catch the exception they demonstrate and print it.
- `examples.txt` lists every example; `scripts/run-examples.sh` runs them with a timeout and writes a report;
  CI runs local examples on every pull request and live examples on pull requests and weekly.

### Documentation (pull request 3)
- New README, learning roadmap, interview preparation, enterprise notes, setup and troubleshooting guide,
  modernization and validation report, contributing guide, security policy, templates.
- MIT licence (`LICENSE`).
