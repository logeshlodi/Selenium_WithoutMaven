# Enhancement plan

Where this repository stands, and what to improve next, in order. The same page is in each of
these learning repositories. Tick items off in the pull request that does them.

## Where it stands (January 2027)

| Area | State |
| --- | --- |
| Examples | 100 small `main` programs in 17 topic packages, listed with their kind in `examples.txt` |
| Build | No build tool on purpose: `libraries.txt` (42 jars with checksums), `fetch-libs`, `build` and `run` scripts for Linux, macOS and Windows |
| Browsers | Chrome, Firefox and Edge; Opera in the live-sites run |
| Practice pages | A live public site by default; 61 examples plus the worked example also run on local copies in `practice-pages/` |
| Beginner docs | [Start here](learning/start-here.md), [learning order](learning/README.md), six chapters, a [cricket worked example](learning/worked-example-cricket.md), [glossary](learning/glossary.md), [cheat sheet](cheat-sheet.md) |
| Architecture | [Three diagrams](architecture.md): the parts, one example run, CI |
| Interview prep | [interview-prep.md](interview-prep.md), plus a quiz in every chapter |
| CI | Compile on Ubuntu and Windows with Java 21 and 25, examples on local copies, live sites, docs check, security scan, example results on every run |

## Done in the beginner-kit pull request

- [x] Beginner chapters that follow one [template](learning/chapter-template.md), with a cricket comparison for every idea
- [x] A worked example on a live cricket scoreboard: page, CSV data, page object and two examples (`classic/cricket`)
- [x] Start here, learning order with Read, Run, Try and Check, glossary and cheat sheet
- [x] Architecture page with Mermaid diagrams
- [x] Docs check workflow: Markdown, links and diagrams
- [x] Security workflow: CodeQL for Java and the workflows, a secret scan of new commits, a review of new dependencies
- [x] Example results on every CI run's page (already there; `run-examples.sh` writes no JUnit XML, so no JUnit summary)

## Next, in order

1. **Relative locators.** One example for `RelativeLocator.with(...).below(...)` and `toRightOf(...)` on
   the cricket scoreboard (the runs to the right of a batter's name), the one Selenium 4 locator not yet covered.
2. **More cricket pages for later steps.** A fantasy-team form (step 6: drop-downs and inputs), a points
   table with sorting and pages (step 14), and a player profile in a frame (step 10), each with its own
   small page object and a line in `examples.txt`.
3. **WebDriver BiDi examples:** console messages and network requests captured while the scoreboard
   loads, on its local copy so CI can run them.
4. **Screenshot on failure in `run-examples.sh`.** When an example exits non-zero, keep its last
   screenshot beside its log, so a red CI run shows the page as well as the message.
5. **A Selenium Grid example with Docker** in its own CI job, with the same scoreboard example on a
   `RemoteWebDriver`.
6. **Retire AShot** in `FullPageAShotExample` once a maintained full-page screenshot works in every
   browser (Firefox already has `getFullPageScreenshotAs`).

## Not planned

- Adding Maven or Gradle: learning without a build tool is this repository's point.
  `learn-selenium-java` is the same course with Maven and JUnit.
- A test framework (JUnit, TestNG) here: `Check.java` shows what one does, in plain Java.
