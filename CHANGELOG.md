# Changelog

## Unreleased

- **Laptop files:** the `laptop-files` branch (old Eclipse clone) mapped into the Maven layout. Its 161
  `allCompletePrograms` files were already in `practiceprograms`; where a laptop fix differed, the file now shows
  it too (`ArraysOfArrays`, `FindNonDuplicatesInString`, `SumOfEvenAndOddNUmbersInString`,
  `FindDuplicatesInArray`, `Details`). New second-way lessons `ConstructorDemoClassic` and
  `AbstractionExampleClassic`, checked by `LessonOutputTest`. See `docs/laptop-files.md`.
- `PracticeProgramsRunTest` prints `Practice program OK: <name>` for each program it runs, and the new
  `everyLaptopProgramRunsHere` checks that all 161 laptop file names (`laptop-allCompletePrograms.txt`) are run.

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
