# Selenium WebDriver with Java, without Maven

A learning repository of small, runnable Selenium WebDriver examples in plain Java.
It deliberately uses **no Maven and no Gradle**, so you see what a build tool normally hides:
which jars Selenium needs, how the classpath works and how `javac` and `java` run your code.

> A full guide (learning roadmap, interview questions, enterprise notes and the validation report)
> is coming in the documentation pull request. This page covers getting started.

## Quick start

You need **Java 21 or newer** (Java 25 works too) and Chrome, Edge or Firefox.
Selenium Manager, built into Selenium, downloads the matching browser driver for you.

```bash
cd Selenium_WithoutMaven
./scripts/fetch-libs.sh        # downloads the 42 jars in libraries.txt into lib/ and checks each one
./scripts/build.sh             # compiles every example into bin/ with javac
./scripts/run.sh waitConceptExamples.ExplicitWait_alertIsPresent
```

On Windows (PowerShell):

```powershell
cd Selenium_WithoutMaven
powershell -ExecutionPolicy Bypass -File scripts\fetch-libs.ps1
powershell -ExecutionPolicy Bypass -File scripts\build.ps1
powershell -ExecutionPolicy Bypass -File scripts\run.ps1 waitConceptExamples.ExplicitWait_alertIsPresent
```

### In an IDE

- **Eclipse:** run `fetch-libs` once, then *File > Import > Existing Projects into Workspace* and pick
  `Selenium_WithoutMaven`. The build path already points at `lib/`.
- **VS Code:** open the `Selenium_WithoutMaven` folder with the Extension Pack for Java;
  `.vscode/settings.json` adds `lib/` to the classpath.
- **IntelliJ IDEA:** open the folder, mark `src` as *Sources Root*, then add `lib/` as a library
  (*Project Structure > Libraries > + > Java*).

## How the jars are managed without a build tool

| File | Purpose |
| --- | --- |
| `libraries.txt` | Every jar the examples need, with its version and SHA-256 checksum |
| `scripts/fetch-libs.sh`, `.ps1` | Downloads those jars from Maven Central into `lib/` and verifies each checksum |
| `scripts/build.sh`, `.ps1` | Compiles `src/` into `bin/` with `javac --release 21` |
| `scripts/run.sh`, `.ps1` | Runs one example: `java -cp "bin:lib/*" package.ClassName` |
| `scripts/eclipse-classpath.sh` | Keeps Eclipse's `.classpath` in step with `libraries.txt` |
| `scripts/check-updates.sh` | Lists newer Selenium or AShot releases (runs weekly in CI) |
| `scripts/resolve-libraries.sh` | Maintainers only: regenerates `libraries.txt` after an upgrade |

Jars are never committed: they are downloaded, checked and ignored by git.
