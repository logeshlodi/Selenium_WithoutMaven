# Contributing

Thank you for helping improve this learning repository. Its goal is that every example is short, runs, and teaches one idea.

## Ground rules

- **Keep the no-build-tool lesson.** Do not add Maven or Gradle files to the project. Jars are listed in
  `libraries.txt` and downloaded by `scripts/fetch-libs.sh`.
- **One idea per example.** Prefer a plain `main` method with comments over helpers and frameworks.
- **No `Thread.sleep` to wait for the page.** Use an explicit wait. (A short sleep for the Robot class, which
  works outside the browser, is fine with a comment.)
- **Always `driver.quit()`** in a `finally` block, unless the example is about leaving the browser open.
- **Fail loudly.** If an example checks something, throw an `AssertionError` when the check fails so
  `run-examples.sh` and CI notice.
- **No secrets.** Never commit real passwords, API keys or personal data. Public demo logins printed on
  practice sites are fine.
- **Open a live practice site by default**, with `PracticePages.page("site/page.html", "https://...")`, and add a
  local copy of the page in `practice-pages/` with the same ids and names, so the pull-request build can run it offline.
  When a site breaks or shows a bot check, move to a similar well-known practice site and say why in the class comment.

## Adding an example

1. Put the class in the package for its topic, under `src/io/github/logeshlodi/selenium/classic/<topic>/`
   (see `docs/learning-roadmap.md`). Package names are short and lowercase (`waits`, `frames`); class names are
   PascalCase, say what the example shows and end in `Example` (`ExplicitWaitAlertIsPresentExample`); variable
   names say what they hold (`loginButton`, not `ele`). Keep the package and class name the same as the matching
   classic program in `Selenium_Maven`.
2. Add a line for it in `examples.txt` with its kind (`offline`, `live` or `manual`), its browser and, when it has
   one, `local-copy`.
3. Run `./scripts/build.sh` (no warnings allowed), `./scripts/run-examples.sh live` and `./scripts/run-examples.sh`.
4. Open a pull request; CI compiles on Ubuntu and Windows and runs the examples.

## Updating libraries

1. Change `DIRECT` (and `OVERRIDES` if needed) in `scripts/resolve-libraries.sh`.
2. Run `./scripts/resolve-libraries.sh && ./scripts/eclipse-classpath.sh && ./scripts/fetch-libs.sh`
   (the resolver needs Maven or Docker; nobody else does).
3. Build, run the examples, note the change in `CHANGELOG.md`, and commit `libraries.txt` and `.classpath`.

## Commit messages

Say what changed and why, in the present tense: "Wait for the alert instead of sleeping".
