# Architecture

How the parts of this repository fit together, what happens when one test runs, and what CI does
with every change. The same three diagrams are in each of these learning repositories, so you can
compare them. Words you do not know are in the [glossary](learning/glossary.md).

## 1. The parts

The lessons are programs under `src/main`; the tests under `src/test` run them and check their
answers. Arrows show who uses whom.

```mermaid
flowchart TB
  subgraph Main[src/main/java: the lessons]
    L0[lesson00_cricket<br/>the worked example]
    L[lesson01 ... lesson37<br/>one package per topic]
    PR[practice<br/>161 programs from 2019]
  end
  subgraph Res[src/main/resources]
    DATA[data: cricket-balls.csv,<br/>test-data.xlsx, people-ages.txt]
    CFG[config and logging settings]
  end
  subgraph Tests[src/test/java: the checks]
    ALL[AllLessonsRunTest<br/>runs every main]
    PRT[PracticeProgramsRunTest]
    OUT[LessonOutputTest, CrashCourseTopicsTest,<br/>InterviewProgramsTest, DesignLessonsTest]
    LT[Lesson tests: ScorecardTest, BallRulesTest,<br/>AlgorithmsTest, ConcurrencyTest ...]
    RUN[support/LessonRunner<br/>types the input, captures the output]
  end
  TDATA[src/test/resources/data<br/>cricket-batting-card.csv]
  L0 & L --> DATA & CFG
  ALL & OUT --> RUN --> L0 & L
  PRT --> PR
  LT --> L0 & L
  LT --> TDATA
  L --> H2[(H2 database<br/>in memory)]
  L --> API[PracticeApi<br/>on 127.0.0.1]
```

Three decisions hold it together:

- **Every lesson is a program, and every program is run by a test.** `AllLessonsRunTest` finds each
  class with a `main` method, types any keyboard input it needs, and fails on a crash or empty
  output. A new lesson is checked without changing any test.
- **Answers are returned, then checked.** Lessons such as `NumberPrograms` and `Innings` return
  their answers, so tests can check them with tables of inputs, including the edge cases.
- **Nothing outside the computer.** The database is H2 in memory, the web server in lesson 37 runs
  on `127.0.0.1`, and test data is in `src/main/resources` and `src/test/resources`. Every run gives
  the same result, on every laptop and in CI.

## 2. What happens when one test runs

The worked example's `ScorecardTest.totalScore`, from start to finish.

```mermaid
sequenceDiagram
  autonumber
  participant J as JUnit
  participant T as ScorecardTest
  participant R as BallCsvReader
  participant F as cricket-balls.csv
  participant B as Ball record
  participant I as Innings
  J->>T: @BeforeEach readTheBalls()
  T->>R: readResource("data/cricket-balls.csv")
  R->>F: open from the classpath, UTF-8
  F-->>R: 24 lines
  loop every line that is not a note
    R->>B: new Ball(over, bowler, batter, runs, wide, dismissal)
    B-->>R: checked ball, or InvalidBallException with the line number
  end
  R-->>T: 19 balls
  T->>I: Innings.of(Chennai Chargers, batting order, balls)
  loop every ball
    I->>I: bowl(ball): check the rules, update strike, overs, wickets
  end
  J->>T: @Test totalScore()
  T->>I: score(), legalBalls(), extras(), equation(251, 50)
  I-->>T: "Chennai Chargers 34/2 (3.0 ov)"
  T->>T: assertThat(...) pass or fail
  J->>J: write target/surefire-reports
```

## 3. What CI does with every change

[`.github/workflows`](../.github/workflows) runs on every pull request and every push to `main`.

```mermaid
flowchart LR
  PR[Pull request or push] --> CI
  PR --> DOCS[Docs check<br/>links, Markdown, diagrams,<br/>workflow files]
  PR --> SEC[Security<br/>CodeQL, secrets in new commits,<br/>new dependencies]
  subgraph CI[CI workflow]
    V[Build and run every lesson:<br/>Ubuntu and Windows, Java 25] --> SUM[Test summary on the run page]
    SUM --> ART[Test reports and logs<br/>as downloadable artifacts]
  end
  WK[Weekly] --> SEC
  WK --> BC[Branch clean-up:<br/>delete merged branches]
  DB[Dependabot, weekly:<br/>Maven and Actions updates] --> PR
```

- **Blocking checks** must be green before a pull request is merged: the build on Ubuntu and
  Windows, the docs check and security.
- Every run shows a short test summary (passed, failed, skipped) on its page, and keeps the reports
  and logs as artifacts.
- The security workflow also runs every Sunday night, so a new vulnerability in an old dependency
  is found even when nobody changes the code.

## See also

- [Learning order](learning/README.md) and [start here](learning/start-here.md)
- [Enhancement plan](enhancement-plan.md): what to improve next
- [Enterprise notes](enterprise-notes.md): how these choices look in a company project
