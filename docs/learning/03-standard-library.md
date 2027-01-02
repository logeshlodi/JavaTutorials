# Chapter 3: the standard library (lessons 18, 20, 21, 23, 35, 36)

## About this chapter

- **Read time:** 35 minutes
- **Level:** Beginner to intermediate
- **You need first:** [Chapter 2](02-objects-and-classes.md)
- **By the end you can:** handle errors, read and write files, pick the right collection, and
  answer questions about data with records and streams

## The big picture

```mermaid
flowchart LR
  F[A file<br/>lessons 20, 36] -->|read lines| L[A List<br/>lesson 21]
  L -->|each line| R[Records<br/>lesson 23]
  R --> S[Stream: filter, sort, group<br/>lessons 23, 35]
  S --> M[A Map or a List<br/>the answer]
  F -.->|bad line| X[Exception<br/>lesson 18]
  X --> H[try / catch:<br/>report the line]
```

This is exactly what the worked example does with `cricket-balls.csv`.

## Idea: exceptions (lesson 18)

### What it is

An **exception** is Java's way of saying "this went wrong". `throw` starts one; `try` and `catch`
deal with it; `finally` runs whatever happens. **Checked** exceptions (such as `IOException`) must be
caught or declared. **Unchecked** ones (subclasses of `RuntimeException`) need not be.

### Why we need it

A program that reads a file must cope with a missing file or a bad line. An exception stops the
wrong answer from going any further, and carries a message that says what went wrong.

### Cricket comparison

A no-ball called by the umpire. Play stops being normal at once, the call is signalled, and the
scorer records why. A good exception message is a clear signal: "over 1 already has 6 balls", not
just "error".

### In this repository

[`TryCatchExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson18_exceptions/TryCatchExample.java),
[`TryWithResourcesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson18_exceptions/TryWithResourcesExample.java)
and [`UserDefinedExceptionExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson18_exceptions/UserDefinedExceptionExample.java).
The worked example's [`InvalidBallException`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/InvalidBallException.java)
is a custom unchecked exception, and `BallRulesTest` checks each message with `assertThatThrownBy`.

### Common mistake

An empty `catch` block that swallows the exception. The program goes on as if nothing happened, and
the real cause is lost. Log it, rethrow it with more detail, or let it go up.

## Idea: reading and writing files (lessons 20, 36)

### What it is

`Files.readAllLines`, `Files.writeString` and `BufferedReader` read and write text files. A
`Path` names a file. **Try-with-resources** (`try (var reader = ...) { }`) closes the file for you,
even when an exception happens. A `.properties` file holds settings as `key=value` lines.

### Why we need it

Test data, settings and reports live in files. A file left open can be locked on Windows and can
run the computer out of file handles.

### Cricket comparison

The scorebook at the end of the day: it is opened, written in, and put back in the scorer's bag.
Leaving it open on the table overnight is how pages go missing. Try-with-resources always closes
the book.

### In this repository

[`WriteFileWithFilesApiExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson20_fileio/WriteFileWithFilesApiExample.java),
[`ReadFileWithBufferedReaderExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson20_fileio/ReadFileWithBufferedReaderExample.java),
[`ReadPropertiesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson20_fileio/ReadPropertiesExample.java)
and, in lesson 36, [`FileTreeExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson36_nio/FileTreeExample.java).
The lessons write their files under `target/lesson-output`. `BallCsvReader` reads the worked
example's CSV file from the classpath.

### Common mistake

Reading a file without saying its character set. On one computer "é" reads fine and on another it
turns into rubbish. Always pass `StandardCharsets.UTF_8`.

## Idea: collections and generics (lesson 21)

### What it is

A **collection** holds many objects. `List` keeps them in order and allows repeats; `Set` holds each
value once; `Map` looks up a value by a key; `Queue` hands them out in turn. **Generics** (`List<Ball>`)
say what type goes inside, so the compiler can check it.

### Why we need it

Arrays have a fixed size. Collections grow as you add to them, and each kind answers one question
well: "in what order?", "seen it before?", "what is the value for this key?".

### Cricket comparison

- The batting order is a `List`: order matters, first in bats first.
- The set of players who have batted is a `Set`: each name once.
- The scorecard is a `Map`: look up "Rohan Iyer" and get the runs.

### In this repository

[`ArrayListExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/ArrayListExample.java),
[`HashSetExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/HashSetExample.java),
[`MapInterfaceExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/MapInterfaceExample.java),
[`GenericsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/GenericsExample.java)
and [`ImmutableCollectionsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/ImmutableCollectionsExample.java).
`Innings.strikeRates()` returns a `LinkedHashMap`, a map that keeps the batting order.

### Common mistake

Using a `HashMap` and expecting the keys to come out in the order you put them in. They do not.
Use `LinkedHashMap` for insertion order, or `TreeMap` for sorted order.

## Idea: sorting with Comparable and Comparator (lesson 21)

### What it is

`Comparable` gives a class its one natural order (`compareTo`). A `Comparator` is any other order
you choose, and you can chain them:
`Comparator.comparingInt(BatterScore::runs).reversed().thenComparingInt(BatterScore::balls)`.

### Why we need it

The same list needs different orders: the batting card in batting order, the top scorers by runs,
the bowlers by wickets.

### Cricket comparison

The "top run scorers" list of a tournament: most runs first, and on equal runs the better strike
rate first. That is a comparator with a tie-break.

### In this repository

[`ComparableExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/ComparableExample.java)
and [`ComparatorExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson21_collections/ComparatorExample.java).
`Innings.topScorers` sorts by runs, then by fewer balls.

### Common mistake

Writing `a - b` in `compareTo`. For large numbers it overflows and sorts wrongly. Use
`Integer.compare(a, b)`.

## Idea: records, sealed types and pattern matching (lesson 23)

### What it is

A **record** is a class for plain data (see the worked example's `Ball`). A **sealed** interface
lists every class that may implement it. **Pattern matching** (`if (shape instanceof Circle c)`, or
a `switch` on types) checks the type and names the value in one step.

### Why we need it

They remove pages of boilerplate code, and the compiler can tell you when a `switch` has forgotten
a case.

### Cricket comparison

The ways to be out form a closed list. If the laws added a new one, every scorer's sheet would need
a new box. A sealed type is a closed list, and the compiler points to every sheet that is missing
the new box.

### In this repository

[`RecordsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/RecordsExample.java),
[`SealedAndPatternMatchingExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/SealedAndPatternMatchingExample.java)
and [`TextBlocksAndStringsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/TextBlocksAndStringsExample.java).
`CrashCourseTopicsTest` checks them in `recordsCompareByValue` and `sealedSwitchCoversEveryShape`.

### Common mistake

Putting a changeable list inside a record and handing it out. The record looks fixed, but anyone
can add to the list. Copy it with `List.copyOf` in the compact constructor.

## Idea: streams, Optional and java.time (lessons 23, 35)

### What it is

A **stream** passes the items of a collection through steps: `filter` (keep some), `map` (change
each), `sorted`, `limit`, then a last step such as `toList()`, `count()` or
`collect(Collectors.groupingBy(...))`. An **Optional** holds a value or nothing, instead of `null`.
`java.time` (`LocalDate`, `Duration`) handles dates and times correctly.

### Why we need it

A stream says what you want, not how to loop for it, so it is shorter and harder to get wrong.
`Optional` makes "there may be no answer" clear to the caller.

### Cricket comparison

"Of all the balls, keep the ones Arjun Mehta faced, keep the fours, count them." That sentence is a
stream: `balls.stream().filter(...).filter(...).count()`. The worked example's `scoreOf` is exactly that.

### In this repository

[`StreamsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/StreamsExample.java),
[`OptionalExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/OptionalExample.java),
[`DateTimeExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/DateTimeExample.java),
and in lesson 35 [`FunctionalInterfacesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson35_functional/FunctionalInterfacesExample.java)
and [`StreamCollectorsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson35_functional/StreamCollectorsExample.java).
Run `./mvnw test -Dtest=FunctionalTest`.

### Common mistake

Calling `optional.get()` without checking. If it is empty, it throws. Use `orElse(...)`, as
`scoreOf` does with `.orElse("not out")`.

## Try it yourself

1. Run `./mvnw test -Dtest='FunctionalTest,NioTest'` and read the test names in the report.
2. Add a method `sixes()` to `Innings` that counts every six with a stream, and call it from
   `ScorecardExample`. It should print 2.
3. Change `topScorers` to sort by strike rate instead of runs, and see which batter comes first.
   Put it back afterwards.

## Quiz

1. Checked or unchecked: which must be caught or declared?
   <details><summary>Answer</summary>Checked exceptions, such as <code>IOException</code>. Unchecked ones extend <code>RuntimeException</code>.</details>
2. What does try-with-resources do for you?
   <details><summary>Answer</summary>It closes the file (or any <code>AutoCloseable</code>) when the block ends, even when an exception is thrown.</details>
3. Which collection answers "what are the runs for this batter?" fastest?
   <details><summary>Answer</summary>A <code>Map</code>, with the batter's name as the key.</details>
4. Why `Integer.compare(a, b)` and not `a - b` in a comparator?
   <details><summary>Answer</summary><code>a - b</code> can overflow for large numbers and give the wrong sign.</details>
5. What does `Optional.orElse("not out")` do?
   <details><summary>Answer</summary>It gives the value inside the <code>Optional</code>, or <code>"not out"</code> when it is empty.</details>

## Summary

- Throw clear exceptions; never swallow them.
- Close files with try-with-resources, and say UTF-8.
- List for order, Set for "once", Map for "look up by key".
- Records for data, streams for questions about data.
- `Optional` and `java.time` instead of `null` and `Date`.

## Next

[Chapter 4: threads and tools](04-threads-and-tools.md). Interview questions for these lessons are in
[interview-prep.md](../interview-prep.md), topics 6 to 8 and 10.
