# Changelog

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
