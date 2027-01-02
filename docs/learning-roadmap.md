# Learning roadmap

Work through the lessons in number order. Each stage ends with a checkpoint: if you can do it without looking,
move on. Run any lesson from your IDE or with
`./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.<package>.<Class>`.

Brand new to Java? Do the [beginner kit](learning/start-here.md) first: [chapter 0](learning/00-start-from-zero.md)
and the [cricket scorecard worked example](learning/worked-example-cricket.md) (`lesson00_cricket`).
Each stage below has a plain-English chapter in [docs/learning](learning/README.md).

## Stage 1: the language basics

| Lessons | You can... |
|---|---|
| 01 basics | declare variables of each primitive type, explain int division and overflow |
| 02 control flow | choose with if/else and switch expressions, loop with for, while and do-while, use break and continue |
| 09 arrays | create 1D, 2D and jagged arrays and loop over them safely |
| 10 strings | use the common String methods and explain `==` versus `equals` |
| 19 user input | read numbers and lines with Scanner and handle bad input |

**Checkpoint:** write a program that reads five marks, prints the grade for each and the class average.

## Stage 2: object-oriented programming

| Lessons | You can... |
|---|---|
| 03 to 07 | write classes with constructors, use `this`, `static` and `final`, and inner classes |
| 08 access modifiers | pick the right access level for each field and method |
| 11 encapsulation | keep fields private and protect a class's rules |
| 12 to 14 | use inheritance, overriding, dynamic dispatch and abstract classes |
| 15 interfaces | define interfaces with default and static methods and use lambdas |
| 16 OOP design | tell association, aggregation and composition apart; write a thread-safe singleton |
| 17 wrappers | explain autoboxing and the Integer cache |

More ways: `ConstructorClassicExample` (lesson 04) and `AbstractionClassicExample` (lesson 14) solve the same
topics as `ConstructorExample` and `AbstractionExample` another way; compare them
([your laptop files](laptop-files.md)).

**Checkpoint:** model a library with books, members and loans, using an interface for "can be borrowed".

## Stage 3: the standard library

| Lessons | You can... |
|---|---|
| 18 exceptions | handle checked and unchecked exceptions, use try-with-resources, write a custom exception |
| 20 file I/O | read and write text files and properties without leaking resources |
| 21 collections | choose between List, Set, Map and Queue implementations; use generics, Comparable and Comparator |
| 23 modern Java | use records, sealed types, pattern matching, streams, Optional and java.time |

**Checkpoint:** read a CSV of employees from a file, group them by team with streams and print the top earner per team.

## Stage 4: concurrency and tooling

| Lessons | You can... |
|---|---|
| 22 threads | start threads, wait with join, explain race conditions, use synchronized and atomics |
| 23 modern Java | run many tasks with an executor and virtual threads |
| 24 logging | configure Log4j 2 and choose log levels |
| 25 Excel data | read test data with Apache POI for a data-driven test |
| 26 JDBC | query a database safely with PreparedStatement |

**Checkpoint:** fetch 50 fake records "in parallel" with virtual threads, store them with JDBC and log progress.

## Stage 5: interview practice

| Lessons | You can... |
|---|---|
| 27 programs | solve the classic number, string, array and pattern problems and explain their complexity |
| 28 interview | answer the trick questions and explain why |
| 29 mini project | put everything together in a small console program |

Then read [interview-prep.md](interview-prep.md) topic by topic and answer each question out loud
before reading the answer.

## Stage 6: design

| Lessons | You can... |
|---|---|
| 30 SOLID | name each principle, show the code that breaks it and fix it |
| 31 design patterns | say which pattern a test framework uses where: factory for browsers, builder for test data, strategy for logins, observer for listeners, decorator for logging and retries, template method for a base test, adapter for an old report |
| 32 low-level design | design a parking lot, a vending machine, an LRU cache and a rate limiter in 30 minutes, and list the use cases to test |

## Stage 7: algorithms for the coding round

| Lessons | You can... |
|---|---|
| 33 algorithms | say the Big-O of your answer, write binary search and merge sort from memory, reach for two pointers, a sliding window or a map before a nested loop, memoise a recursion, and list the edge cases to test |

## Stage 8: deeper Java

| Lessons | You can... |
|---|---|
| 34 concurrency | explain a deadlock and prevent it, replace wait/notify with a queue, find a failure hidden in a future |
| 35 functional | join small predicates and functions, group results with a stream |
| 36 files | clean a folder tree safely, and say why JSON is safer than Java serialization |
| 37 HTTP and JSON | call an API with only the JDK and Jackson, and say why a 404 is not an exception. Exercise: add `DELETE /products/{id}` to `PracticeApi` (204, then 404 the second time) and a test for it |

Then read [system-design-notes.md](system-design-notes.md) for the big picture: load balancers, caches, queues
and how a tester checks each one.

## After this repository

- **Testing:** JUnit 6 and AssertJ (used in `src/test/java` here), then TestNG.
- **Build tools:** Maven in depth (lifecycle, profiles, plugins), then Gradle.
- **Automation:** Selenium WebDriver or Playwright for Java, REST Assured for APIs.
- **Backend:** Spring Boot.
- **Design:** *Effective Java* by Joshua Bloch, and *Clean Code* by Robert C. Martin.
