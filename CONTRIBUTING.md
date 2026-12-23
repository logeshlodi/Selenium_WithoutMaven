# Contributing

Thank you for helping improve this learning repository. Its goal is that every example is short, runs, and teaches one idea.

## Ground rules

- **Keep the no-build-tool lesson.** Do not add Maven or Gradle files to the project. Jars are listed in
  `Selenium_WithoutMaven/libraries.txt` and downloaded by `scripts/fetch-libs.sh`.
- **One idea per example.** Prefer a plain `main` method with comments over helpers and frameworks.
- **No `Thread.sleep` to wait for the page.** Use an explicit wait. (A short sleep for the Robot class, which
  works outside the browser, is fine with a comment.)
- **Always `driver.quit()`** in a `finally` block, unless the example is about leaving the browser open.
- **Fail loudly.** If an example checks something, throw an `AssertionError` when the check fails so
  `run-examples.sh` and CI notice.
- **No secrets.** Never commit real passwords, API keys or personal data. Public demo logins printed on
  practice sites are fine.
- **Prefer the local practice pages** (`practice-pages/`) when a public site is unreliable.

## Adding an example

1. Put the class in the package for its topic (see `docs/LEARNING-ROADMAP.md`).
2. Add a line for it in `examples.txt` with its kind (`offline`, `local`, `live` or `manual`) and browser.
3. Run `./scripts/build.sh` (no warnings allowed) and `./scripts/run-examples.sh` (and `live` if it uses a public site).
4. Open a pull request; CI compiles on Ubuntu and Windows and runs the examples.

## Updating libraries

1. Change `DIRECT` (and `OVERRIDES` if needed) in `scripts/resolve-libraries.sh`.
2. Run `./scripts/resolve-libraries.sh && ./scripts/eclipse-classpath.sh && ./scripts/fetch-libs.sh`
   (the resolver needs Maven or Docker; nobody else does).
3. Build, run the examples, note the change in `CHANGELOG.md`, and commit `libraries.txt` and `.classpath`.

## Commit messages

Say what changed and why, in the present tense: "Wait for the alert instead of sleeping".
