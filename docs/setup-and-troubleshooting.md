# Setup and troubleshooting

## Prerequisites

| Tool | Version | Check |
| --- | --- | --- |
| Java (JDK) | 21 or newer (21 and 25 are tested) | `java -version` and `javac -version` |
| A browser | Chrome, Edge or Firefox, current version | Selenium Manager downloads the matching driver |
| curl or wget (Linux, macOS) | any | used by `fetch-libs.sh`; Windows uses PowerShell |
| Git | any | to clone the repo |

Install a JDK from [Adoptium Temurin](https://adoptium.net/) (or your company's approved build) and make sure
`JAVA_HOME` points at it.

## Step by step

```bash
git clone https://github.com/logeshlodi/learn-selenium-java-no-maven.git
cd learn-selenium-java-no-maven
./scripts/fetch-libs.sh      # 1. download the jars into lib/ (checks every SHA-256)
./scripts/build.sh           # 2. compile src/ into bin/
./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample   # 3. run one example
./scripts/run-examples.sh    # 4. run every example that needs no internet
./scripts/run-examples.sh live   # 5. run the examples that use public practice sites
```

Results of `run-examples.sh` are in `output/example-results.md`, with one log per example in `output/example-logs/`.
Screenshots go to `screenshots/`; other files the examples write go to `output/`. Both are ignored by git.

Windows: use the `.ps1` scripts, for example
`powershell -ExecutionPolicy Bypass -File scripts\run.ps1 io.github.logeshlodi.selenium.classic.webelements.AlertExample`.

## IDE setup

### Eclipse
1. Run `fetch-libs` once (the jars must exist in `lib/`).
2. *File > Import > General > Existing Projects into Workspace*, choose the `learn-selenium-java-no-maven` folder.
3. Make sure a Java 21+ JRE is installed: *Window > Preferences > Java > Installed JREs*.
4. Right-click an example > *Run As > Java Application*. The working directory is the project folder,
   which the examples expect.

### IntelliJ IDEA
1. *File > Open* the `learn-selenium-java-no-maven` folder (choose "Eclipse project" if asked, or open as a plain folder).
2. Mark `src` as *Sources Root*.
3. *Project Structure > Libraries > + > Java*, select the `lib` folder.
4. In *Run Configuration*, set *Working directory* to the `learn-selenium-java-no-maven` folder.

### VS Code
1. Install the *Extension Pack for Java*.
2. Open the `learn-selenium-java-no-maven` folder. `.vscode/settings.json` already adds `src` and `lib/**/*.jar`.
3. Click *Run* above `main` in any example.

### IDE changes to the tracked Eclipse files
`.classpath`, `.project` and `.settings/org.eclipse.jdt.core.prefs` are committed on purpose: CI checks that
`.classpath` matches `libraries.txt`. Your IDE may still edit them. For example, Eclipse can switch the JRE to the JDK
you have installed (such as `jdk-26...` or `JavaSE-25`), and VS Code adds a `filteredResources` block to `.project`.
Those edits are local. Don't commit them. Undo them with `git restore .classpath .project .settings`, or hide them
on your machine only with `git update-index --skip-worktree .classpath .project .settings/org.eclipse.jdt.core.prefs`.
The other files these tools create (`.settings/org.eclipse.m2e.core.prefs`, `.settings/org.eclipse.jdt.apt.core.prefs`,
`bin/`, `target/`) are ignored.

## CI

`.github/workflows/build.yml` compiles on Ubuntu and Windows with Java 21 and 25 and runs the offline examples, and
every other example on its local copy in `practice-pages/`, on Chrome and Firefox. `live-sites.yml` runs every example
on its live practice site on pull requests, every Monday and by hand (Actions, Live sites, Run workflow). `library-updates.yml` checks Maven Central weekly for a newer Selenium or AShot.

To run the browser examples on your own Linux server, give them a screen:

```bash
sudo apt-get install -y xvfb fluxbox
Xvfb :99 -screen 0 1920x1080x24 & export DISPLAY=:99
fluxbox & ./scripts/run-examples.sh
```

## Upgrading Selenium

1. Change `DIRECT` in `scripts/resolve-libraries.sh` (needs Maven or Docker, maintainers only).
2. Run `./scripts/resolve-libraries.sh && ./scripts/eclipse-classpath.sh && ./scripts/fetch-libs.sh`.
3. Run `./scripts/build.sh` and `./scripts/run-examples.sh`, then commit `libraries.txt` and `.classpath`.

## Troubleshooting

| Problem | Cause and fix |
| --- | --- |
| `lib/ is empty. Run ./scripts/fetch-libs.sh first.` | Run the fetch script once after cloning. |
| `Checksum mismatch for ...` | The download was broken or changed. Delete that jar from `lib/` and run fetch again; if it repeats, check your proxy or mirror. |
| `error: package org.openqa.selenium does not exist` | The jars are missing or the classpath does not include `lib/*`. Use the scripts, or add `lib/` in your IDE. |
| `Practice page not found ... Run the example from the learn-selenium-java-no-maven folder.` | The working directory is wrong. Run from the project folder (set it in your IDE's run configuration). |
| `SessionNotCreatedException: ... version of ChromeDriver only supports Chrome version ...` | An old driver is on your `PATH`. Remove it and let Selenium Manager choose. |
| `SessionNotCreatedException` behind a company proxy | Selenium Manager cannot download the driver. Set `HTTPS_PROXY`, or use a mirror (`SE_DRIVER_MIRROR_URL`). |
| `window().maximize()` fails on Linux | No window manager. Start one (see CI above), or use `--start-maximized` / `setSize`. |
| Edge exits at start on Linux CI | The runner's Edge sandbox helper needs root ownership; see `live-sites.yml`. |
| A live-site example fails | The site may have changed. Check `output/example-logs/<class>.log`, then the page itself. |
| Robot examples type in the wrong place | Robot sends keys to whatever has focus. Do not touch the keyboard or mouse while they run. |
| PowerShell: "running scripts is disabled" | Use `powershell -ExecutionPolicy Bypass -File scripts\...ps1` as shown. |
