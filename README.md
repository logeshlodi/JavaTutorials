# Learn Java Core (Java Tutorials)

[![CI](https://github.com/logeshlodi/learn-java-core/actions/workflows/ci.yml/badge.svg)](https://github.com/logeshlodi/learn-java-core/actions/workflows/ci.yml)
![Java 25](https://img.shields.io/badge/Java-25-blue)
![License: MIT](https://img.shields.io/badge/License-MIT-green)

Core Java from the first variable to threads, collections, modern Java 25, logging, Excel and JDBC, plus about 100
interview programs. Every lesson is a small program with a `main` method, and the test suite runs every one of
them on Linux and Windows, so the examples stay correct.

## New here? Start with the beginner kit

Never written a program, or never tested one? Go to **[Start here](docs/learning/start-here.md)**. It
picks a path for you (school student, fresher, manual tester, automation engineer) and tells you what
to skip for now.

| You want | Read |
| --- | --- |
| The order to learn in, step by step | [Learning order](docs/learning/README.md): Read, Run, Try and Check for each step |
| Java from nothing, in plain English | [Chapter 0: start from zero](docs/learning/00-start-from-zero.md) |
| Your first real program and test, explained slowly | [Worked example: a cricket scorecard](docs/learning/worked-example-cricket.md) |
| Plain-English chapters with cricket comparisons | [Chapter 1](docs/learning/01-language-basics.md) to [Chapter 6](docs/learning/06-design.md) |
| Commands and code on one page | [Cheat sheet](docs/cheat-sheet.md) |
| Any word you do not know | [Glossary](docs/learning/glossary.md) |
| How the parts fit together | [Architecture](docs/architecture.md): three diagrams |
| What to improve next | [Enhancement plan](docs/enhancement-plan.md) |

## Learning objectives

- Write and explain idiomatic Java 25: types, control flow, OOP, exceptions, collections, generics, streams.
- Understand the modern features interviewers ask about: records, sealed types, pattern matching, virtual threads.
- Solve the classic coding problems and explain their complexity.
- See how the same ideas are used in real projects: logging, configuration without secrets, safe JDBC, test data.

## Quick start

Prerequisites: [JDK 25](https://adoptium.net/) (`java -version` should print 25 or newer) and Git. Maven is not
needed: the Maven Wrapper downloads Maven 3.10.3 on first use.

```bash
git clone https://github.com/logeshlodi/learn-java-core.git
cd learn-java-core
./mvnw verify                      # compile, then run every lesson and check its output
```

On Windows use `mvnw.cmd verify`.

Run one lesson:

```bash
./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson02_controlflow.SwitchExample
```

Run one test class, or the whole suite:

```bash
./mvnw test -Dtest=InterviewProgramsTest
./mvnw test
```

Test reports are written to `target/surefire-reports`; files and logs written by the lessons go to
`target/lesson-output` and `target/logs`.

## Learning path

Lessons live in `src/main/java/io/github/logeshlodi/javacore/lessonNN_topic`. The numbers give a suggested order.

| # | Package | Topic |
|---|---------|-------|
| 00 | `lesson00_cricket` | Worked example: a cricket scorecard from a CSV file, with records, an enum, streams and tests ([guide](docs/learning/worked-example-cricket.md)) |
| 01 | `lesson01_basics` | Variables, primitive types, operators |
| 02 | `lesson02_controlflow` | if/else, switch, loops, break and continue |
| 03 | `lesson03_classes` | Class and object, inner and anonymous classes |
| 04 | `lesson04_constructors` | Constructors and overloading |
| 05 | `lesson05_thiskeyword` | The `this` keyword |
| 06 | `lesson06_statickeyword` | `static` fields, methods and blocks |
| 07 | `lesson07_finalandvarargs` | `final`, varargs, command-line arguments |
| 08 | `lesson08_accessmodifiers` | public, protected, package-private, private |
| 09 | `lesson09_arrays` | 1D, 2D and jagged arrays, enhanced for loop |
| 10 | `lesson10_strings` | String methods, reverse, swap, duplicates, tokenizing |
| 11 | `lesson11_encapsulation` | Encapsulation, getters and setters |
| 12 | `lesson12_inheritance` | Inheritance and `super` |
| 13 | `lesson13_polymorphism` | Overloading, overriding, dynamic method dispatch |
| 14 | `lesson14_abstraction` | Abstract classes |
| 15 | `lesson15_interfaces` | Interfaces, default and static methods, lambdas |
| 16 | `lesson16_oopdesign` | Association, aggregation, composition, singleton (classic `getInstance()` and thread-safe), recursion, garbage collection |
| 17 | `lesson17_wrappers` | Wrapper classes and autoboxing |
| 18 | `lesson18_exceptions` | try/catch/finally, multi-catch, checked, try-with-resources, custom exceptions |
| 19 | `lesson19_userinput` | Reading the keyboard with Scanner |
| 20 | `lesson20_fileio` | Console input, reading and writing files, properties (from the classpath and from a file path) |
| 21 | `lesson21_collections` | Generics, List, Set, Map, Iterator, Comparable, Comparator, immutable and legacy collections |
| 22 | `lesson22_threads` | Thread, Runnable, join, priority, synchronized, atomic |
| 23 | `lesson23_modernjava` | Records, sealed types, pattern matching, text blocks, streams, Optional, java.time, virtual threads, sequenced collections |
| 24 | `lesson24_logging` | Log4j 2 configured in code, XML and properties |
| 25 | `lesson25_exceldata` | Reading Excel test data with Apache POI (`Workbook` from the classpath, `XSSFWorkbook` from a file path) |
| 26 | `lesson26_jdbc` | JDBC with an in-memory H2 database |
| 27 | `lesson27_programs` | Interview programs: numbers, strings, arrays, patterns, regex ([index of the old zip](docs/programs-index.md)) |
| 28 | `lesson28_interview` | Interview questions and trick questions, solved and explained |
| 29 | `lesson29_miniproject` | A console loan calculator that uses everything above |
| 30 | `lesson30_solid` | The five SOLID principles, each with the version that breaks it and the version that keeps it |
| 31 | `lesson31_designpatterns` | Factory, Builder, Strategy, Observer, Decorator, Template Method and Adapter, set in a test framework |
| 32 | `lesson32_lowleveldesign` | Low-level design case studies: parking lot, vending machine (State), LRU cache, rate limiter, with their use cases as tests |
| 33 | `lesson33_algorithms` | Algorithms and data structures for the coding round: Big-O, binary search, insertion/merge/quick sort, two pointers, sliding window, prefix sums, recursion with memoisation and backtracking, a hand-written linked list, stack and queue, BFS/DFS on a graph, with the edge cases as tests |
| 34 | `lesson34_concurrency` | `ReentrantLock`, deadlock and lock ordering, `BlockingQueue`, thread pools, `CompletableFuture` |
| 35 | `lesson35_functional` | Ready-made functional interfaces, joining them, `flatMap`, grouping, lazy streams |
| 36 | `lesson36_nio` | Walk, copy and delete folders, serialization and its risk, random access files |
| 37 | `lesson37_httpjson` | JSON to objects and back with Jackson, the JDK's `HttpClient`: GET, POST, 404, timeouts, requests at the same time |
| - | `practice` | The 161 original practice programs from 2019, grouped by topic and run by CI ([index](docs/programs-index.md)) |


New to Java? Follow the [learning roadmap](docs/learning-roadmap.md). Preparing for interviews? Use the
[interview questions by topic](docs/interview-prep.md) and the programs in lesson 27.

## Folder structure

```
src/main/java/io/github/logeshlodi/javacore/
  lessonNN_topic/          one package per topic, one concept per class (HelloWorldExample, LoopsExample, ...)
  practice/<topic>/        the 161 programs from 2019, by topic: arrays, basics, collections, exceptions,
                           fileio, numbers, patterns, regex, strings, threads
src/main/resources/        config, test data, logging configurations
src/test/java/io/github/logeshlodi/javacore/
                           tests: every lesson runs, answers are checked
docs/                      roadmap, interview prep, enterprise notes, reports (file names in kebab-case)
.github/                   CI, Dependabot, issue and pull request templates
```

Naming follows the convention shared by all the learning repositories: base package `io.github.logeshlodi.javacore`,
lesson packages `lessonNN_topic`, classes in PascalCase ending in their role (`...Example` for a program you run
with `main`, `...Test` for a test, `...Utils` for a helper), and variables named for what they hold.

## How the lessons are tested

- `AllLessonsRunTest` finds every class with a `main` method, runs it with any keyboard input it needs, and fails
  on an exception or empty output. A new lesson is picked up without changing the test.
- `LessonOutputTest`, `CrashCourseTopicsTest` and `InterviewProgramsTest` check the actual answers, including edge
  cases such as overflow and empty input.
- GitHub Actions runs `./mvnw verify` on Ubuntu and Windows with Java 25 for every push and pull request, and
  writes a short test summary (passed, failed, skipped) on the run's page.
- [`docs.yml`](.github/workflows/docs.yml) checks the documentation: relative links and anchors, Markdown rules,
  every Mermaid diagram and the workflow files. [`security.yml`](.github/workflows/security.yml) runs CodeQL on the
  Java code and the workflows, scans the commits of each change for secrets, and reviews new dependencies on pull
  requests.

## Tech stack

Java 25 · Maven 3.10 (wrapper) · JUnit 6 · AssertJ · Log4j 2 · Apache POI · H2 · Jackson · GitHub Actions · Dependabot

## Configuration and secrets

Settings live in `src/main/resources/config/app.properties`. Passwords never go in the repository: lessons read
them from environment variables (`APP_PASSWORD`, `DB_URL`, `DB_USER`, `DB_PASSWORD`). The JDBC lesson uses an
in-memory H2 database unless `DB_URL` points elsewhere.

## IDE setup

- **IntelliJ IDEA:** File > Open, choose the folder, trust the Maven project. Set the project SDK to 25 under
  File > Project Structure. Run any lesson with the green arrow next to `main`.
- **Eclipse:** File > Import > Existing Maven Projects. Make sure a JDK 25 is installed under Preferences > Java >
  Installed JREs.
- **VS Code:** install the Extension Pack for Java, open the folder, and use Run above `main`.

## Troubleshooting

| Problem | Fix |
|---|---|
| The build stops with `RequireJavaVersion failed` | The build needs JDK 25+. Point `JAVA_HOME` at it and check `java -version`. |
| `./mvnw: Permission denied` | Run `chmod +x mvnw`, or `sh mvnw verify`. |
| A lesson waits forever in the IDE | It is reading the keyboard: type the input in the Run console (end it with Ctrl+D, or Ctrl+Z then Enter on Windows). |
| Old class names are missing | Classes were renamed to Java conventions (2026: `...Demo` became `...Example`, packages moved under `io.github.logeshlodi.javacore`); see the learning path above and [the zip index](docs/programs-index.md), which lists every 2019 name. |
| Behind a company proxy, the wrapper cannot download Maven | Set the proxy in `~/.m2/settings.xml`, or use a local Maven 3.9+ with `mvn verify`. |

## Best practices shown in the lessons

Encapsulation by default, composition over inheritance, `equals` for objects, `Integer.compare` in comparators,
try-with-resources, explicit UTF-8, no swallowed exceptions or interrupts, `java.time` instead of `Date`,
PreparedStatement for SQL, secrets from the environment, and a test for every example. See the
[enterprise notes](docs/enterprise-notes.md) for when each choice matters.

## Documentation

- [Start here: the beginner kit](docs/learning/start-here.md), [cheat sheet](docs/cheat-sheet.md), [architecture](docs/architecture.md), [enhancement plan](docs/enhancement-plan.md)
- [Learning roadmap](docs/learning-roadmap.md)
- [Interview prep: questions by topic](docs/interview-prep.md)
- [How to explain this repo in an interview](docs/interview-prep.md#how-to-explain-this-repo-in-an-interview): a two-minute answer, design choices, one problem solved, follow-up questions and what to improve
- [Enterprise notes](docs/enterprise-notes.md)
- [Validation report](docs/validation-report.md)
- [Index of the old All Programs.zip](docs/programs-index.md)
- [System design for testers](docs/system-design-notes.md): the building blocks, what each promises, and how to test it
- [Your laptop files](docs/laptop-files.md): where the `laptop-files` branch went, and more ways to solve each topic
- [Changelog](CHANGELOG.md), [Contributing](CONTRIBUTING.md), [Security](SECURITY.md)

## Future enhancements

Coverage reports, an exercise per lesson, and a Gradle build. The full list is in
the [validation report](docs/validation-report.md#future-improvements).

## Credits and licence

The topics and their order follow the free
[Java Tutorial for Beginners crash course](https://github.com/navinreddy20/Java-Tutorial-for-Beginners-Crash-Course)
by Navin Reddy (Telusko). Some exercises started from [LetCode](https://letcode.in) and HackerRank practice. The
examples in this repository are written in its own words. Lessons 30 to 32 and the system design notes take their
list of topics from Ashish Pratap Singh's [awesome-low-level-design](https://github.com/ashishps1/awesome-low-level-design)
and [awesome-system-design-resources](https://github.com/ashishps1/awesome-system-design-resources) (both GPL-3.0);
the code and text are this repository's own.

Released under the [MIT Licence](LICENSE).
