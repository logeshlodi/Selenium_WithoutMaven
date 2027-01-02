# Learning order

New here? Read [Start here](start-here.md) first: it tells you which steps to take and which to skip.

Every step has four parts, the same in each of these learning repositories:

- **Read:** the chapter or the example to read.
- **Run:** the command that shows it working. On Windows use `scripts\run.ps1` instead of `./scripts/run.sh`.
- **Try:** a small change to make, then watch what happens.
- **Check:** questions to answer from memory, in the chapter's quiz and in [interview-prep.md](../interview-prep.md).

Words you do not know are in the [glossary](glossary.md). Commands you type often are in the
[cheat sheet](../cheat-sheet.md). How the parts fit together is in [architecture](../architecture.md).
The full list of steps with every class is in the [learning roadmap](../learning-roadmap.md).

```mermaid
flowchart LR
  S0[0. Start from zero] --> WE[Worked example:<br/>cricket scoreboard]
  WE --> S1[1. Setup and first script<br/>roadmap steps 1-4]
  S1 --> S2[2. Elements and waits<br/>steps 5-8]
  S2 --> S3[3. Interactions<br/>steps 9-13]
  S3 --> S4[4. Real pages<br/>steps 14-19]
  S4 --> S5[5. Beyond the browser<br/>steps 20-24]
  S5 --> I[Interview prep]
```

Build once before you start: `./scripts/fetch-libs.sh && ./scripts/build.sh`. Build again after every
change you make (`./scripts/build.sh`), because `run.sh` runs the compiled classes in `bin/`.

Most examples open a public practice site. Put `JAVA_OPTS=-Dpages=local` in front of the command to
open the local copy in `practice-pages/` instead, as the commands below do: no internet needed.

| Step | Read | Run | Try | Check |
| --- | --- | --- | --- | --- |
| 0 | [Start from zero](00-start-from-zero.md) | `./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.ZipFileExample` | Open `output/zip/` and find the files it made | [Quiz](00-start-from-zero.md#quiz) |
| WE | [Worked example: cricket scoreboard](worked-example-cricket.md) | `./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.CricketScoreboardExample` | The three "break it on purpose" changes | Explain each step to a friend |
| 1 | [Setup and first script](01-setup-and-first-script.md): jars, `javac`, the first script, browser options | `./scripts/run.sh io.github.logeshlodi.selenium.classic.interview.PrintTitleExample` | Print the page's URL as well as its title | [Quiz](01-setup-and-first-script.md#quiz) |
| 2 | [Elements and waits](02-elements-and-waits.md): locators, drop-downs, exceptions, waits | `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.waits.ExplicitWaitTextToBeExample` | Shorten a wait to one second and read the error | [Quiz](02-elements-and-waits.md#quiz), [interview topics 2 to 5](../interview-prep.md) |
| 3 | [Interactions](03-interactions.md): Actions, frames, windows, alerts, JavaScript | `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample` | Remove an `accept()` and read the error | [Quiz](03-interactions.md#quiz) |
| 4 | [Real pages](04-real-pages.md): tables, dates, files, screenshots, cookies, certificates | `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.tables.WebTableExample` | Click "edit" in another person's row | [Quiz](04-real-pages.md#quiz) |
| 5 | [Beyond the browser](05-beyond-the-browser.md): Robot, extensions, running everything, CI, what comes next | `./scripts/run-examples.sh offline local` | Open `output/example-results.md` and find the slowest example | [Quiz](05-beyond-the-browser.md#quiz) |
| Next | [Enterprise notes](../enterprise-notes.md), then `learn-selenium-java` (the same topics with Maven and JUnit) | `./scripts/run-examples.sh live` | Turn one example into a page object and a check | [Interview prep](../interview-prep.md) |

At about an hour a day, steps 0 to 2 take a week, and the rest another week or two.

## How to use a step

1. Read the chapter once, quickly. Then open the example it names and read it slowly: the comment at
   the top of each class explains why, not just what.
2. Run the command and watch the browser. Each `Check passed:` line is one thing the example checked.
3. Make the "Try" change, run `./scripts/build.sh`, and predict what will happen before you run it.
4. Answer the quiz out loud before you open the answers.
5. Break something on purpose and fix it. An example you have broken is an example you understand.

Each chapter follows the same [chapter template](chapter-template.md).
