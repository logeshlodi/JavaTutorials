# Learning order

New here? Read [Start here](start-here.md) first: it tells you which steps to take and which to skip.

Every step has four parts, the same in each of these learning repositories:

- **Read:** the chapter, then the lesson classes it names.
- **Run:** the command that shows it working. On Windows use `mvnw.cmd` instead of `./mvnw`.
- **Try:** a small change to make, then watch what happens.
- **Check:** questions to answer from memory, in the chapter's quiz and in [interview-prep.md](../interview-prep.md).

Words you do not know are in the [glossary](glossary.md). Commands you type often are in the
[cheat sheet](../cheat-sheet.md). How the parts fit together is in [architecture](../architecture.md).
The full lesson list with every stage's checkpoint is in the [learning roadmap](../learning-roadmap.md).

```mermaid
flowchart LR
  S0[0. Start from zero] --> WE[Worked example:<br/>cricket scorecard]
  WE --> S1[1. Language basics<br/>lessons 01, 02, 09, 10, 19]
  S1 --> S2[2. Objects and classes<br/>lessons 03-17]
  S2 --> S3[3. The standard library<br/>lessons 18, 20, 21, 23, 35, 36]
  S3 --> S4[4. Threads and tools<br/>lessons 22, 24-26, 34, 37]
  S4 --> S5[5. Interview programs<br/>lessons 27-29, 33]
  S5 --> S6[6. Design<br/>lessons 30-32]
  S6 --> I[Interview prep]
```

Any one lesson runs with `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.<package>.<Class>`
(change the package and the class). In an IDE, press the green arrow next to `main`.

| Step | Read | Run | Try | Check |
| --- | --- | --- | --- | --- |
| 0 | [Start from zero](00-start-from-zero.md) | `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.HelloCricketExample` | Change the runs from 64 to 40 and see the "passed fifty" line go | [Quiz](00-start-from-zero.md#quiz) |
| WE | [Worked example: cricket scorecard](worked-example-cricket.md) | `./mvnw test -Dtest='io.github.logeshlodi.javacore.lesson00_cricket.**'` | The three "break it on purpose" changes | Explain each step to a friend |
| 1 | [Language basics](01-language-basics.md): variables, types, if, switch, loops, arrays, strings, the keyboard | `./mvnw test -Dtest=CrashCourseTopicsTest` | Change a loop in `LoopsExample` to count down | [Quiz](01-language-basics.md#quiz), [interview topics 1 to 3](../interview-prep.md) |
| 2 | [Objects and classes](02-objects-and-classes.md): classes, constructors, `static`, access, encapsulation, inheritance, interfaces | `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson11_encapsulation.ProductEncapsulationExample` | Try to sell more stock than there is | [Quiz](02-objects-and-classes.md#quiz), [interview topics 4 and 5](../interview-prep.md) |
| 3 | [The standard library](03-standard-library.md): exceptions, files, collections, records, streams, `Optional` | `./mvnw test -Dtest='FunctionalTest,NioTest'` | Sort the batting card by strike rate | [Quiz](03-standard-library.md#quiz), [interview topics 6 to 8 and 10](../interview-prep.md) |
| 4 | [Threads and tools](04-threads-and-tools.md): threads, locks, logging, Excel, JDBC, HTTP and JSON | `./mvnw test -Dtest='ConcurrencyTest,HttpJsonTest'` | Remove `synchronized` from a counter and run it a few times | [Quiz](04-threads-and-tools.md#quiz), [interview topics 9, 11 and 15](../interview-prep.md) |
| 5 | [Interview programs and algorithms](05-interview-programs.md): classic programs, trick questions, Big-O, sorting, searching | `./mvnw test -Dtest='InterviewProgramsTest,AlgorithmsTest'` | Add a test row for a number that is not prime | [Quiz](05-interview-programs.md#quiz), [interview topics 12 and 14](../interview-prep.md) |
| 6 | [Design](06-design.md): SOLID, design patterns, low-level design | `./mvnw test -Dtest='DesignLessonsTest,LowLevelDesignTest'` | Add a new discount without changing the checkout | [Quiz](06-design.md#quiz), [interview topic 13](../interview-prep.md) |
| Next | The [practice programs](../programs-index.md), [enterprise notes](../enterprise-notes.md), [system design notes](../system-design-notes.md) | `./mvnw verify` | Pick a practice program and write a test for it | [Interview prep](../interview-prep.md) |

At about an hour a day, steps 0 to 2 take two weeks, and the rest another three or four.

## How to use a step

1. Read the chapter once, quickly. Then open the lesson classes it names and read them slowly: the
   Javadoc at the top of each class explains why, not just what.
2. Run the command and read every line it prints.
3. Make the "Try" change and predict what will happen before you run it.
4. Answer the quiz out loud before you open the answers.
5. Break something on purpose and fix it. A program you have broken is a program you understand.

Each chapter follows the same [chapter template](chapter-template.md).
