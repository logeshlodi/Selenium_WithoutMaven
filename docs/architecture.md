# Architecture

How the parts of this repository fit together, what happens when one example runs, and what CI does
with every change. The same three diagrams are in each of these learning repositories, so you can
compare them. Words you do not know are in the [glossary](learning/glossary.md).

## 1. The parts

There is no build tool. Shell and PowerShell scripts download the jars, compile with `javac` and run
one example with `java`. Arrows show who uses whom.

```mermaid
flowchart TB
  LT[libraries.txt<br/>42 jars and their SHA-256] --> FL[scripts/fetch-libs.sh] --> LIB[lib/*.jar]
  SRC[src: .java files] --> BS["scripts/build.sh<br/>javac --release 21"] --> BIN[bin: .class files]
  LIB --> BS
  EXT[examples.txt<br/>every example and its kind] --> RE[scripts/run-examples.sh]
  RE --> RUN["java -cp bin:lib/* one example"]
  RS[scripts/run.sh] --> RUN
  BIN & LIB --> RUN
  subgraph Examples[classic: 100 examples, one package per topic]
    CR[cricket: the worked example]
    OT[webelements, waits, frames, tables ...]
  end
  RUN --> Examples
  subgraph Support[support: shared by the examples]
    PP[PracticePages<br/>live site, or local copy on localhost]
    CK[Check<br/>check and checkEquals]
  end
  Examples --> PP & CK
  PP --> PAGES[practice-pages/]
  CR --> TD[testdata/cricket-batters.csv]
  Examples --> SM[Selenium Manager] --> DRV[Browser driver] --> B[Real browser]
  PP -.->|default| LIVE[Public practice sites]
```

Three decisions hold it together:

- **Every jar is listed and checked.** `libraries.txt` names each jar with its checksum, so the build
  is the same on every laptop and a changed jar is refused.
- **Live by default, local when asked.** `PracticePages.page(copy, liveUrl)` opens the public site, or
  the copy in `practice-pages/` with `-Dpages=local`, served by the JDK's own small web server. The
  cricket scoreboard has no live site, so it always opens the copy.
- **One file, one idea.** Each example is a plain `main` method that ends with `driver.quit()` in a
  `finally` block. `Check` makes a wrong result stop the example with an `AssertionError`, so scripts
  and CI see it.

## 2. What happens when one example runs

The worked example's "a FOUR off the next ball" step, from start to finish.

```mermaid
sequenceDiagram
  autonumber
  participant R as scripts/run.sh
  participant E as CricketScoreboardExample
  participant PP as PracticePages
  participant P as ScoreboardPage
  participant W as ChromeDriver and Chrome
  participant C as Check
  R->>E: java -cp "bin:lib/*" ...CricketScoreboardExample
  E->>W: new ChromeDriver() (Selenium Manager finds the driver)
  E->>PP: url("cricket/scoreboard.html")
  PP-->>E: http://localhost:port/practice-pages/cricket/scoreboard.html
  E->>P: open(url)
  P->>W: get(url), wait for the score
  E->>P: bowlNextBall()
  P->>W: click, then wait until the overs change
  E->>P: score(), battingCell("Rohan Iyer", "R")
  E->>C: checkEquals("CHE 186/3", score, ...)
  alt the value is wrong
    C-->>E: AssertionError "Check failed: ..."
  else the value is right
    C-->>E: prints "Check passed: ..."
  end
  E->>W: quit() in finally
  E-->>R: exit code 0 (pass) or 1 (fail)
```

## 3. What CI does with every change

[`.github/workflows`](../.github/workflows) runs on every pull request and every push to `main`.

```mermaid
flowchart LR
  PR[Pull request or push] --> BUILD
  PR --> DOCS[docs.yml<br/>links, Markdown, diagrams, actionlint]
  PR --> SEC[security.yml<br/>CodeQL, secrets in new commits,<br/>new dependencies]
  PR --> LIVE[live-sites.yml<br/>every example on its public site]
  subgraph BUILD[build.yml]
    C[compile: Ubuntu and Windows,<br/>Java 21 and 25, javac -Werror,<br/>Eclipse .classpath check] --> X[examples: virtual screen,<br/>run-examples.sh offline local]
    X --> SUM[Example results on the run page]
    X --> ART[Logs and screenshots<br/>as downloadable artifacts]
  end
  W[Weekly] --> LIVE
  W --> UPD[library-updates.yml<br/>newer Selenium or AShot]
  W --> BC[branch-cleanup.yml<br/>merged branches]
```

- **Blocking checks** should be green before a pull request is merged: the compile jobs, the examples
  on local copies, the docs check and security.
- **Live sites** run on pull requests too, but a public practice site can be down or changed for
  reasons that have nothing to do with this code, so a red live run is read, not trusted blindly.
- Every examples run adds `output/example-results.md` (one row per example, pass or fail, seconds) to
  its page, and keeps the logs and screenshots as artifacts for a few weeks.

## See also

- [Learning order](learning/README.md) and [start here](learning/start-here.md)
- [Enhancement plan](enhancement-plan.md): what to improve next
- [Enterprise notes](enterprise-notes.md): how a company would run this at scale
