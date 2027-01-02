# Changelog

## Unreleased

- Beginner kit, the same layout as in the other learning repositories (January 2027):
  - `docs/learning/`: [start here](docs/learning/start-here.md), a [learning order](docs/learning/README.md)
    with Read, Run, Try and Check for each step, chapters 0 to 6 in plain English with a cricket comparison for
    every idea (chapter 0 teaches Java from zero), a [chapter template](docs/learning/chapter-template.md) and a
    [glossary](docs/learning/glossary.md);
  - a worked example, a cricket scorecard: the test data `data/cricket-balls.csv` (three overs, ball by ball) and
    `lesson00_cricket` (`HelloCricketExample`, then records `Ball` and `Player`, the enum `Dismissal`, the class
    `Innings` that keeps the rules, streams for the scorecard and a custom exception), with `ScorecardTest` and
    `BallRulesTest` (20 test methods). Teams and players are made up;
  - [cheat sheet](docs/cheat-sheet.md), [architecture](docs/architecture.md) with three Mermaid diagrams, and an
    [enhancement plan](docs/enhancement-plan.md).
- CI: new `docs.yml` (links and anchors, Markdown rules, Mermaid diagrams, actionlint) and `security.yml` (CodeQL for
  Java and the workflows, gitleaks on each change's commits, dependency review), and a test summary on every run's page.

- **New lesson 37, HTTP and JSON**: Jackson, the JDK's `HttpClient` and a small local API, with 6 tests. Adds
  `jackson-databind`.
- **New lessons 34 to 36**: java.util.concurrent, functional Java, and files beyond text, with 17 tests. Topics from the
  Udemy "Java Masterclass", written fresh.
- **New lesson 33, algorithms and data structures** (topics from the bookmarked TheAlgorithms/Java and
  kdn251/interviews, both MIT, written fresh): Big-O, searching, sorting, two pointers, sliding window, prefix sums,
  recursion with memoisation and backtracking, a hand-written linked list, stack and queue, and graph search;
  `AlgorithmsTest` holds the edge cases (66 tests).
- **New lessons 30 to 32, design** (topics from the bookmarked awesome-low-level-design and
  awesome-system-design-resources lists, written fresh):
  - `lesson30_solid`: one program per SOLID principle, each showing the broken and the fixed version;
  - `lesson31_designpatterns`: Factory, Builder, Strategy, Observer, Decorator, Template Method and Adapter in a
    test-framework setting (Singleton stays in lesson 16);
  - `lesson32_lowleveldesign`: parking lot, vending machine (State), LRU cache and token-bucket rate limiter with a
    fake clock; `LowLevelDesignTest` holds their use cases as tests, `DesignLessonsTest` checks what each program prints;
  - `docs/system-design-notes.md`: system design for testers, every building block with how to test it.
- **Restored from the old version** (a check of the pre-2026 `src/` tree, `laptop-files` and
  `uncommited-changes` against `main`; everything else was already here, see `docs/laptop-files.md`):
  - `lesson16_oopdesign.SingletonClassicExample`: the classic lazy singleton (`private static` instance,
    `private` constructor, `getInstance()`, three references with one hash code). The 2026 rewrite kept only the
    enum and holder versions.
  - `lesson20_fileio.ReadPropertiesFromFileExample`: reading a `.properties` file from a file path with
    `FileInputStream`, the way the old `ReadProperties` did (the old file's e-mail and password are not restored).
  - `lesson25_exceldata.ExcelReaderFromFileExample`: reading `.xlsx` from a file path with `XSSFWorkbook`,
    `XSSFSheet`, `XSSFRow`, `XSSFCell`, the way the old `excelDataReader_UsingApachePOI` did.
  - All three run in `AllLessonsRunTest`, and `LessonOutputTest` checks what they print.

- **Shared naming convention** (same rules as the other learning repositories; the repository itself will be
  renamed to `learn-java-core` on GitHub later):
  - Base package `javatutorials` is now `io.github.logeshlodi.javacore`; lessons stay `lessonNN_topic`.
    Maven `artifactId` is `learn-java-core`.
  - `practiceprograms` is now `practice`, split by topic: `arrays`, `basics`, `collections`, `exceptions`,
    `fileio`, `numbers`, `patterns`, `regex`, `strings`, `threads`.
  - Classes you run with `main` end in `Example` (`SwitchDemo` -> `SwitchExample`, `Digit_sum` ->
    `DigitSumExample`, `priorityQueue` -> `PriorityQueueExample`, `iteratorfor` -> `IteratorForLoopExample`),
    spelling fixed in names (`Factorail` -> `FactorialExample`), helpers end in `Utils` (`LessonFileUtils`,
    `PauseUtils`). Test classes keep their names and the same tests run.
  - Unclear variable names (`sc`, `s`, `str`, `a`, `b`, `num1`, ...) replaced by descriptive ones; output is unchanged.
  - Docs and resources in kebab-case: `docs/interview-prep.md`, `docs/enterprise-notes.md`,
    `data/test-data.xlsx`, `laptop-all-complete-programs.txt`, issue templates `bug-report.md`, `lesson-request.md`.
  - `docs/programs-index.md` and `docs/laptop-files.md` list every 2019 file name next to its class now.
- **Laptop files:** the `laptop-files` branch (old Eclipse clone) mapped into the Maven layout. Its 161
  `allCompletePrograms` files were already in `practiceprograms`; where a laptop fix differed, the file now shows
  it too (`ArraysOfArrays`, `FindNonDuplicatesInString`, `SumOfEvenAndOddNUmbersInString`,
  `FindDuplicatesInArray`, `Details`). New second-way lessons `ConstructorDemoClassic` and
  `AbstractionExampleClassic`, checked by `LessonOutputTest`. See `docs/laptop-files.md`.
- `PracticeProgramsRunTest` prints `Practice program OK: <name>` for each program it runs, and the new
  `everyLaptopProgramRunsHere` checks that all 161 laptop file names (now `laptop-all-complete-programs.txt`) are run.

### Interview notes (December 29, 2026)

- Added "How to explain this repo in an interview" to `docs/interview-prep.md`: a two-minute answer, design choices and their trade-offs, one problem solved (comparators that broke the `compareTo` contract), follow-up questions and what to improve next. The README links it.

## 2.0.0 (December 2026)

Modernization in four pull requests.

- **#1 Foundation:** Maven with wrapper, Java 25, numbered lesson packages, Log4j 2, H2 for JDBC, secrets removed,
  14 broken examples fixed, every lesson run by the tests, CI on Ubuntu and Windows, Dependabot.
- **#2 Crash course topics and modern Java:** lessons for basics, control flow, access modifiers, Scanner,
  generics, maps; records, sealed types, pattern matching, streams, Optional, java.time, virtual threads,
  sequenced collections; copied lessons rewritten.
- **#3 Interview programs:** the 161 programs from `All Programs.zip` kept as the `practiceprograms` package
  (16 fixed so they build and run, all run by CI) and also solved as tested methods; wait/notify, PriorityQueue
  and trick question lessons.
- **#4 Documentation:** README, learning roadmap, interview questions, enterprise perspective, validation
  report, MIT licence, community files.

## 1.0 (2019 to April 2024)

Eclipse project of core Java examples.
