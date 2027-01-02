# Start here

This repository has 100 small example programs and 24 roadmap steps. Nobody needs all of it on day
one. Find the line that sounds like you, and follow it.

| You are | Start with | Then | Skip for now |
| --- | --- | --- | --- |
| A school or college student | [Start from zero](00-start-from-zero.md) | The [worked example](worked-example-cricket.md), then steps 1 and 2 | Robot, extensions, certificates, Opera |
| A fresher in your first testing job | The [worked example](worked-example-cricket.md) | Steps 1 to 4 | Step 5's Robot class and extensions |
| A manual tester moving to automation | [Start from zero](00-start-from-zero.md), the part on manual and automated testing | The worked example's "test it by hand first", then steps 1 to 4 | The live-sites run until step 2 works |
| An automation engineer | The [architecture](../architecture.md) and the [cheat sheet](../cheat-sheet.md) | Step 5, then the [enterprise notes](../enterprise-notes.md) and [interview prep](../interview-prep.md) | Step 0 |
| Preparing for an interview | [Interview prep](../interview-prep.md) | Each chapter's quiz and "common mistake" | Nothing: read the mistakes in every chapter |

## What you need

- Java 21 or newer (the JDK, which has `javac`) and a browser (Chrome, Firefox or Edge). See
  [Setup](../setup-and-troubleshooting.md).
- Nothing else. There is no Maven and no Gradle here on purpose: `scripts/fetch-libs.sh` downloads the
  42 jar files Selenium needs, and Selenium Manager finds the browser driver.
- Internet for the first download of the jars. Most examples open a public practice site; the
  worked example and 61 others also run on local pages in `practice-pages/`, with no internet.

## Your first ten minutes

```bash
git clone https://github.com/logeshlodi/learn-selenium-java-no-maven.git
cd learn-selenium-java-no-maven
./scripts/fetch-libs.sh          # download the jars into lib/ and check each one
./scripts/build.sh               # compile every example into bin/ with javac
./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.StrikeRateExample          # no browser
./scripts/run.sh io.github.logeshlodi.selenium.classic.cricket.CricketScoreboardExample   # watch Chrome open
```

On Windows, use the PowerShell scripts: `powershell -ExecutionPolicy Bypass -File scripts\fetch-libs.ps1`,
then `scripts\build.ps1` and `scripts\run.ps1` the same way.

Then go to the [learning order](README.md).

## Keep these open beside you

- The [glossary](glossary.md), for any word you do not know.
- The [cheat sheet](../cheat-sheet.md), for commands and code you type often.
