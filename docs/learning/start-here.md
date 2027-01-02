# Start here

This repository has 38 lesson packages and the 161 practice programs from 2019. Nobody needs all of
it on day one. Find the line that sounds like you, and follow it.

| You are | Start with | Then | Skip for now |
| --- | --- | --- | --- |
| A school or college student | [Start from zero](00-start-from-zero.md) | The [worked example](worked-example-cricket.md), then steps 1 and 2 | Threads, JDBC, design patterns, algorithms |
| A fresher in your first testing job | The [worked example](worked-example-cricket.md) | Steps 1 to 4 | Step 6 (design) until step 4 feels easy |
| A manual tester moving to automation | [Start from zero](00-start-from-zero.md), the part on testing your own code | The worked example's "work it out by hand first", then steps 1 to 3 | Step 5's algorithms until you can write a class |
| An automation engineer | The [architecture](../architecture.md) and the [cheat sheet](../cheat-sheet.md) | Steps 3, 4 and 6, then [interview prep](../interview-prep.md) | Step 0 and step 1 |
| Preparing for an interview | [Interview prep](../interview-prep.md) | Each chapter's quiz and "common mistake", then step 5 | Nothing: read the mistakes in every chapter |

## What you need

- Java 25 (the JDK, not only the JRE). `java -version` should print 25 or newer. See the
  [quick start](../../README.md#quick-start).
- Nothing else: `./mvnw` downloads Maven and the libraries the first time.
- No internet needed after that: every lesson runs on your own computer, even the database (H2 runs
  in memory) and the web server in lesson 37.

## Your first ten minutes

```bash
git clone https://github.com/logeshlodi/learn-java-core.git
cd learn-java-core
./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.HelloCricketExample
./mvnw test -Dtest='io.github.logeshlodi.javacore.lesson00_cricket.**'   # the worked example's tests
```

On Windows, use `mvnw.cmd` instead of `./mvnw`. The first run downloads Maven and the libraries,
so give it a few minutes.

Then go to the [learning order](README.md).

## Keep these open beside you

- The [glossary](glossary.md), for any word you do not know.
- The [cheat sheet](../cheat-sheet.md), for commands and code you type often.
