# Selenium WebDriver with Java, without Maven

[![Build](https://github.com/logeshlodi/learn-selenium-java-no-maven/actions/workflows/build.yml/badge.svg)](https://github.com/logeshlodi/learn-selenium-java-no-maven/actions/workflows/build.yml)
[![Live sites](https://github.com/logeshlodi/learn-selenium-java-no-maven/actions/workflows/live-sites.yml/badge.svg)](https://github.com/logeshlodi/learn-selenium-java-no-maven/actions/workflows/live-sites.yml)
![Selenium 4.55](https://img.shields.io/badge/Selenium-4.55-43B02A)
![Java 21+](https://img.shields.io/badge/Java-21%2B-007396)

A learning repository of **100 small, runnable Selenium WebDriver examples** in plain Java, from the first
browser launch to cookies, frames, waits, screenshots and interview questions.

It deliberately uses **no Maven and no Gradle**. You see what a build tool normally hides: which jars Selenium
needs, how the classpath works, and what `javac` and `java` really run. When you move on to a build tool,
you will know what it is doing for you.

## New here? Start with the beginner kit

Never tested software, or never written Java? Go to **[Start here](docs/learning/start-here.md)**. It
picks a path for you (school student, fresher, manual tester, automation engineer) and tells you what
to skip for now.

| You want | Read |
| --- | --- |
| The order to learn in, step by step | [Learning order](docs/learning/README.md): Read, Run, Try and Check for each step |
| Your first real example, explained slowly | [Worked example: a live cricket scoreboard](docs/learning/worked-example-cricket.md) |
| Plain-English chapters with cricket comparisons | [Chapter 0: start from zero](docs/learning/00-start-from-zero.md) to [Chapter 5](docs/learning/05-beyond-the-browser.md) |
| Commands and code on one page | [Cheat sheet](docs/cheat-sheet.md) |
| Any word you do not know | [Glossary](docs/learning/glossary.md) |
| How the parts fit together | [Architecture](docs/architecture.md): three diagrams |
| What to improve next | [Enhancement plan](docs/enhancement-plan.md) |

## Learning objectives

- Drive Chrome, Edge, Firefox and Opera with Selenium 4, with no manual driver downloads (Selenium Manager).
- Locate and use every common kind of element, including drop-downs, tables, frames, windows and alerts.
- Wait correctly (implicit, explicit, fluent) instead of sleeping.
- Recognise the common Selenium exceptions and their fixes.
- Use Actions, JavaScript, the Robot class, screenshots, cookies, uploads and downloads.
- Answer the interview questions that come up again and again, with working code to back the answers.

## Technology stack

| Part | Version | Notes |
| --- | --- | --- |
| Java | 21 or newer | compiled with `--release 21`; CI also runs Java 25 |
| Selenium | 4.55.0 | `selenium-java` and its runtime jars, listed in `libraries.txt` |
| AShot | 1.5.4 | full-page screenshots (unmaintained, kept for one lesson) |
| Browsers | Chrome, Edge, Firefox | drivers come from Selenium Manager |
| Build | `javac` and shell / PowerShell scripts | no Maven, no Gradle |
| CI | GitHub Actions | Ubuntu and Windows, Java 21 and 25, examples on Chrome, Firefox and Edge; a docs check (`docs.yml`) and a security scan (`security.yml`) |

## Quick start

```bash
./scripts/fetch-libs.sh        # downloads the 42 jars in libraries.txt into lib/ and checks each SHA-256
./scripts/build.sh             # compiles every example into bin/ with javac
./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample   # runs one example
./scripts/run-examples.sh live # runs every example on its live practice site, then prints a report
```

Windows (PowerShell):

```powershell
powershell -ExecutionPolicy Bypass -File scripts\fetch-libs.ps1
powershell -ExecutionPolicy Bypass -File scripts\build.ps1
powershell -ExecutionPolicy Bypass -File scripts\run.ps1 io.github.logeshlodi.selenium.classic.webelements.AlertExample
```

Eclipse, IntelliJ IDEA and VS Code setup, CI and a troubleshooting table are in
[docs/setup-and-troubleshooting.md](docs/setup-and-troubleshooting.md).

## How it works without a build tool

Diagrams of the parts, of one example run and of CI are in [docs/architecture.md](docs/architecture.md).

```
libraries.txt ──fetch-libs──> lib/*.jar ──┐
                                          ├── javac --release 21 -cp "lib/*" ──> bin/ ──> java -cp "bin:lib/*" package.Class
src/**/*.java ────────────────────────────┘
```

| File | Purpose |
| --- | --- |
| `libraries.txt` | Every jar the examples need, with its version and SHA-256 checksum |
| `scripts/fetch-libs.sh`, `.ps1` | Downloads those jars from Maven Central into `lib/` and verifies each checksum |
| `scripts/build.sh`, `.ps1` | Compiles `src/` into `bin/` |
| `scripts/run.sh`, `.ps1` | Runs one example |
| `scripts/run-examples.sh` | Runs every example of the kinds you pass (`offline`, `live`, or `local` for the local copies) with a timeout and writes `output/example-results.md` |
| `scripts/eclipse-classpath.sh` | Keeps Eclipse's `.classpath` in step with `libraries.txt` (CI checks this) |
| `scripts/check-updates.sh` | Lists newer Selenium or AShot releases (runs weekly in CI) |
| `scripts/resolve-libraries.sh` | Maintainers only: regenerates `libraries.txt` after an upgrade |
| `examples.txt` | Every example, its kind, its browser and whether it has a local copy |
| `practice-pages/` | Local copies of the live practice pages, served on `http://localhost` by `src/io/github/logeshlodi/selenium/support/PracticePages.java` |

### Live sites by default, local copies for fast checks

Every browser example opens a **public practice site**: [the-internet](https://the-internet.herokuapp.com),
Selenium's own [test pages](https://www.selenium.dev/selenium/web/web-form.html), [jQuery UI demos](https://jqueryui.com),
[LetCode](https://letcode.in), [Leafground](https://www.leafground.com), [DEMOQA](https://demoqa.com),
[Wikipedia](https://www.wikipedia.org) (instead of Google, which shows automated browsers a bot check),
[Sauce Demo](https://www.saucedemo.com), [Guru99](https://demo.guru99.com/test/), [badssl.com](https://badssl.com),
[echoecho](http://www.echoecho.com/htmlforms11.htm), [clipboard.js](https://clipboardjs.com) and the
[DataTables demo](https://datatables.net/examples/core/basic_init/zero_configuration.html) (a table in pages).
[docs/live-sites.md](docs/live-sites.md) lists the site of every example.

61 of them also have a **local copy** of their page in `practice-pages/`, with the same ids and names, served by a
tiny web server built into the JDK. `JAVA_OPTS=-Dpages=local` opens the copy instead (`PracticePages.page(copy, liveUrl)`
decides). The pull-request build runs those on their copies, so a practice site that is down does not block a change;
the live-sites workflow runs every example on its real site on pull requests, every week and by hand.

## Folder structure

```
learn-selenium-java-no-maven/              repository root, the Eclipse project
  libraries.txt  examples.txt       jar list and example list
  scripts/                          fetch, build, run, run-examples, maintenance
  src/io/github/logeshlodi/selenium/ base package (the folders follow the package name)
    classic/                        the examples, one package per topic, every class ends in Example
      cricket/                      the worked example: a live cricket scoreboard, its page object, a strike-rate check
      interview/                    "how would you..." questions with working answers
      webelements/                  text boxes, text areas, buttons, links, check boxes, radios, drop-downs (also React), sliders, alerts, tooltips
      exceptions/                   the exceptions you will meet, and why
      waits/                        implicit, explicit and fluent waits
      actions/                      Actions: hover, right-click, drag and drop, multi-select
      frames/                       iframes and nested iframes
      windows/                      windows and tabs
      javascript/                   scrolling (also infinite scroll) and reading the page with JavaScript
      shadowdom/                    Shadow DOM: shadow roots and slots
      tables/                       web tables
      calendars/                    date pickers
      advanced/                     uploads, downloads, zip, certificates, HTTP login, extensions, clipboard, web storage,
                                    broken links and images, location, notifications
      screenshots/                  page, element, cropped, full-page and alert screenshots
      cookies/                      save and reuse a login
      capabilities/                 browser options: private mode, attach to a running browser
      robot/                        operating-system keyboard and mouse
    support/PracticePages.java      live site or local copy, and the local page server
    support/Check.java              check(...) and checkEquals(...): a failed check fails the example
  practice-pages/                   local copies of the live practice pages
  testdata/                         files the examples upload, download and zip
  extensions/                       practice Chrome extensions (ours: weather-panel/, word-lookup/; old third-party .crx files)
docs/                               roadmap, interview prep, enterprise notes, setup, validation report
```

## Running examples

- **One example:** `./scripts/run.sh <full class name>`, for example
  `./scripts/run.sh io.github.logeshlodi.selenium.classic.waits.ImplicitWaitExample` (some take an argument, for example
  `./scripts/run.sh io.github.logeshlodi.selenium.classic.interview.WaysToPressEnterExample 4`).
- **Every example on its live site:** `./scripts/run-examples.sh live`.
- **Everything offline:** `./scripts/run-examples.sh` (the `offline` examples, and the others on their local copies).
- **One example on its local copy:** `JAVA_OPTS=-Dpages=local ./scripts/run.sh <full class name>`.
- **Extensions and Opera:** `WeatherExtensionExample` and `DictionaryExtensionExample` load the small Manifest V3
  extensions in `extensions/` (written for this repository) with Selenium's `installWebExtension`, so they run on
  current Chrome with no site (the live-sites workflow runs them). `OperaPrivateExample` needs Opera and its
  operadriver (the program's comment says where to get them; the live-sites workflow installs both). No example is
  `manual` any more.

Output: screenshots in `screenshots/`, other files and the example report in `output/` (both ignored by git).

## Configuration

There is deliberately little to configure:

| Setting | Where | Default |
| --- | --- | --- |
| Jar mirror | `MAVEN_REPO_URL` environment variable for `fetch-libs` | Maven Central |
| Extra JVM options | `JAVA_OPTS` for `run.sh` / `run-examples.sh` | none |
| Extra `javac` options | `JAVAC_OPTS` for `build.sh` (CI sets `-Werror`) | none |
| Example timeout | `EXAMPLE_TIMEOUT` (seconds) for `run-examples.sh` | 120 |
| Selenium Manager statistics | `SE_AVOID_STATS=true` turns them off (CI does) | on |

## Best practices shown here

- Explicit waits instead of `Thread.sleep`; never mixing implicit and explicit waits in one check.
- `driver.quit()` in a `finally` block.
- Stable locators (ids, names, `data-*`, `iframe[src*=...]`) instead of absolute XPath or indexes.
- Checks that throw `AssertionError`, so a failed example fails the build.
- No secrets in code; the only logins are made-up practice logins.
- Every jar verified by checksum; nothing generated is committed.

## Learning roadmap and interview preparation

- [docs/learning/](docs/learning/README.md): the beginner kit, with the [cricket scoreboard worked example](docs/learning/worked-example-cricket.md)
  (`cricket.StrikeRateExample` and `cricket.CricketScoreboardExample`) before step 1.
- [docs/learning-roadmap.md](docs/learning-roadmap.md): the order to work through the examples, in 24 steps.
- [docs/interview-prep.md](docs/interview-prep.md): beginner to advanced questions per topic, enterprise scenarios,
  common mistakes and trade-offs, each linked to an example.
- [How to explain this repo in an interview](docs/interview-prep.md#how-to-explain-this-repo-in-an-interview): a two-minute
  answer, design choices, one problem solved, follow-up questions and what to improve.
- [docs/enterprise-notes.md](docs/enterprise-notes.md): why companies use build tools, frameworks, page objects and
  Grid, and when not to.
- [docs/modernization-report.md](docs/modernization-report.md): what changed in the 2026 modernization and the validation results.
- [docs/migration-notes.md](docs/migration-notes.md): the December 2026 renames, with every old and new class name.

## Related repositories

- `Selenium_Maven`: the same starting point with Maven. Read this repository first, then compare.
- `TestNG_Maven`: a test framework, data providers, parallel runs and reports on top of Selenium.

## Future enhancements

- Relative locators (a Selenium 4 feature not yet covered; Shadow DOM is in `shadowdom.ShadowRootExample`).
- WebDriver BiDi examples: console logs, network interception.
- A Selenium Grid example with Docker.
- Retire AShot once a maintained full-page screenshot option works in every browser.

## Credits

The examples were written while learning from public practice sites and courses, notably
[Leafground](https://www.leafground.com) by TestLeaf and [LetCode](https://letcode.in) by Koushik Chatterjee.
Other practice sites used: [jQuery UI demos](https://jqueryui.com), [the-internet](https://the-internet.herokuapp.com)
and [Sauce Demo](https://www.saucedemo.com) by Sauce Labs, the [Selenium project's test pages](https://www.selenium.dev/selenium/web/),
[DEMOQA](https://demoqa.com), [Guru99](https://demo.guru99.com), [Wikipedia](https://www.wikipedia.org),
[echoecho](http://www.echoecho.com), [clipboard.js](https://clipboardjs.com) and [badssl.com](https://badssl.com).
The local copies in `practice-pages/` were written for this repository; they copy the structure of those pages, not their content.

## License

The code and the local practice pages are released under the [MIT License](LICENSE).
The third-party browser extensions in `extensions/` belong to their publishers and are not covered by it.
