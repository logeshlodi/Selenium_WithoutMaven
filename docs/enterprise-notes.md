# Enterprise notes

This repository teaches Selenium with plain Java on purpose. This page explains, for each significant part,
why companies do it (or something like it), when not to, and what to watch for as a suite grows.

## Managing jars without a build tool (`libraries.txt`, `scripts/`)

- **Why it is here:** you see every jar and the classpath, which makes build tools less magical later.
- **Why enterprises use a build tool instead:** Maven or Gradle resolve transitive dependencies, cache them,
  pin versions in one file, and plug into IDEs, CI and security scanners (Dependabot, Snyk, OWASP).
- **When not to go without one:** anything beyond learning or a tiny utility. A team project should use Maven or Gradle.
- **Advantages:** no plug-ins, nothing hidden, very fast `javac` builds.
- **Disadvantages:** dependency updates are manual (`resolve-libraries.sh`), and Dependabot cannot read the list
  (a weekly workflow checks instead).
- **Security:** every jar is checked against its SHA-256, which protects against a broken or swapped download.
  Build tools offer the same with checksum and signature verification.

## Selenium Manager instead of committed drivers

- **Why:** browsers update themselves; a driver committed to the repo goes stale within weeks.
- **When not to rely on it:** air-gapped build agents. Point Selenium Manager at an internal mirror or
  pre-install pinned browser and driver versions in the agent image.
- **Scalability:** cache `~/.cache/selenium` on CI to avoid downloading drivers on every run.

## `main`-method examples vs a test framework

- **Why `main` here:** one file, one idea, no framework to learn first.
- **What enterprises use:** TestNG or JUnit 5 for assertions, setup and teardown, grouping, data providers,
  parallel runs and reports (Allure, Extent). Your `TestNG_Maven` and `RestAssured` repositories show this.
- **Trade-off:** a framework adds structure and reporting at the cost of a learning step.
  The examples here throw `AssertionError` on failure so a script can still fail a build.

## Page Object Model (POM) and page components

- **Not used here** because each example touches one page once; a page class would double the code.
- **Why enterprises use it:** locators and page actions live in one class, so a UI change is fixed in one place.
- **When not to use it:** throw-away scripts and single-step demos.
- **Watch for:** page objects that return `WebElement`s (leaks locators), or "god" pages with hundreds of methods.
  Split pages into components (header, search box, table) as they grow.

## Waits

- **Enterprise rule of thumb:** explicit waits on real conditions, no `Thread.sleep`, no mixing implicit and explicit waits.
- **Performance:** waits end as soon as the condition is met, so they are faster and more stable than sleeps.

## Live sites by default, local copies (`practice-pages/`) and the built-in web server

- **Why live by default:** a lesson that only ever ran on a hand-made copy does not prove it works on a real page,
  with real delays, adverts and redesigns. Every browser example opens a public practice site, and a separate
  workflow runs them all there.
- **Why local copies too:** public demo sites change or vanish (several used here did), and search engines block bots.
  The copies keep the live pages' ids and names, so `-Dpages=local` runs the same code deterministically and
  offline, and the pull-request build is not blocked by a site that is down.
- **Enterprise equivalent:** test against an environment you control (a test deployment, a container, or
  mocked back-end services) rather than public sites.
- **Why a server and not `file://`:** browsers treat `file://` pages differently (dialogs, downloads, cookies).
  The JDK's `HttpServer` is enough for static pages and needs no library.
- **Security:** the server listens on the loopback address only and serves only `practice-pages/` and `testdata/`.

## Running in CI (`.github/workflows/`)

- **What runs:** a compile matrix (Ubuntu and Windows, Java 21 and 25) with warnings as errors, every example
  with a local copy on that copy (Chrome and Firefox) on each pull request, and every example on its live site on
  pull requests, weekly and by hand.
- **Virtual screen:** Xvfb plus a small window manager, so the same code runs with real windows on a server.
  Many teams prefer headless mode instead; it is faster but behaves slightly differently.
- **Scalability:** the next step is Selenium Grid (Docker images `selenium/standalone-chrome` and friends)
  or a cloud provider, with tests running in parallel.

## Cross-browser and remote execution

- Chrome, Edge and Firefox examples are included. Safari needs macOS with `safaridriver --enable`.
- `RemoteWebDriver` with a Grid URL runs the same code remotely (`UnreachableBrowserExample` shows the
  error when the Grid is down). File uploads to a remote browser need `setFileDetector(new LocalFileDetector())`.

## Security considerations

- Never commit real credentials or API keys; read them from environment variables or a secret store.
  The only logins in this repo are public demo logins printed on the practice sites.
- `acceptInsecureCerts(true)` is for test environments only; never use it to hide a real certificate problem.
- Chrome extensions (`extensions/*.crx`) are third-party binaries. Only load extensions you trust, and prefer
  the publisher's official download over a copy in a repository.
- A browser started with `--remote-debugging-port` can be controlled by any local program; use a separate
  profile folder and close it after use (`AttachToRunningBrowserExample`).

## Maintainability checklist for a growing suite

1. One way to create drivers (a factory reading configuration: browser, headless, Grid URL).
2. Page objects or components for every page touched by more than one test.
3. Test data outside the code (JSON, CSV, a database seeded per run).
4. Tags or groups (smoke, regression) so CI can run the right subset.
5. Reports with screenshots on failure.
6. A flaky-test process: quarantine, find the cause, fix; retries only as a short-term measure.
