# Java Tutorials

[![CI](https://github.com/logeshlodi/JavaTutorials/actions/workflows/ci.yml/badge.svg)](https://github.com/logeshlodi/JavaTutorials/actions/workflows/ci.yml)
![Java 25](https://img.shields.io/badge/Java-25-blue)

Core Java from the first variable to threads, collections, logging, Excel and JDBC. Every lesson is a small
program with a `main` method, and every lesson is run by the test suite on Linux and Windows, so the examples stay
correct.

> Every topic of the Telusko Java crash course is covered, plus modern Java up to Java 25 and about 100 tested
> interview programs. The full documentation (roadmap, interview questions per topic, validation report) follows in
> the next pull request.

## Quick start

You need JDK 25. Maven is not needed: the Maven Wrapper downloads the right version.

```bash
./mvnw verify                      # compile, then run every lesson and check its output
```

On Windows use `mvnw.cmd verify`.

Run one lesson:

```bash
./mvnw -q compile exec:java -Dexec.mainClass=javatutorials.lesson09_arrays.LearnArrays
```

In IntelliJ IDEA or Eclipse, import the folder as a Maven project and run any class with a `main` method.

## Learning path

Lessons live in `src/main/java/javatutorials/lessonNN_topic`. The numbers give a suggested order.

| # | Package | Topic |
|---|---------|-------|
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
| 16 | `lesson16_oopdesign` | Association, aggregation, composition, singleton, recursion, garbage collection |
| 17 | `lesson17_wrappers` | Wrapper classes and autoboxing |
| 18 | `lesson18_exceptions` | try/catch/finally, multi-catch, checked, try-with-resources, custom exceptions |
| 19 | `lesson19_userinput` | Reading the keyboard with Scanner |
| 20 | `lesson20_fileio` | Console input, reading and writing files, properties |
| 21 | `lesson21_collections` | Generics, List, Set, Map, Iterator, Comparable, Comparator, immutable and legacy collections |
| 22 | `lesson22_threads` | Thread, Runnable, join, priority, synchronized, atomic |
| 23 | `lesson23_modernjava` | Records, sealed types, pattern matching, text blocks, streams, Optional, java.time, virtual threads, sequenced collections |
| 24 | `lesson24_logging` | Log4j 2 configured in code, XML and properties |
| 25 | `lesson25_exceldata` | Reading Excel test data with Apache POI |
| 26 | `lesson26_jdbc` | JDBC with an in-memory H2 database |
| 27 | `lesson27_programs` | Interview programs: numbers, strings, arrays, patterns, regex ([index of the old zip](docs/programs-index.md)) |
| 28 | `lesson28_interview` | Interview questions and trick questions, solved and explained |
| 29 | `lesson29_miniproject` | A console loan calculator that uses everything above |
| - | `practiceprograms` | The 161 original practice programs from 2019, kept as written and run by CI ([index](docs/programs-index.md)) |

## Tech stack

Java 25 · Maven 3.10 (wrapper) · JUnit 6 · AssertJ · Log4j 2 · Apache POI · H2 · GitHub Actions

## Configuration and secrets

Settings live in `src/main/resources/config/app.properties`. Passwords never go in the repository: lessons read
them from environment variables (`APP_PASSWORD`, `DB_URL`, `DB_USER`, `DB_PASSWORD`).

## Credits

Several lessons started from the free
[Java Tutorial for Beginners crash course](https://github.com/navinreddy20/Java-Tutorial-for-Beginners-Crash-Course)
by Navin Reddy (Telusko), whose topic order this repository follows, and from LetCode and HackerRank practice. The
examples here are written in this repository's own words.
