# Chapter 5: interview programs and algorithms (lessons 27 to 29, 33)

## About this chapter

- **Read time:** 30 minutes
- **Level:** Intermediate
- **You need first:** [Chapter 3](03-standard-library.md)
- **By the end you can:** solve the classic coding-round programs, test them at the edges, and say
  how fast your answer is with Big-O

## The big picture

```mermaid
flowchart LR
  Q[A coding question] --> H[Work 3 examples<br/>by hand]
  H --> E[List the edge cases<br/>empty, one, largest]
  E --> C[Write a small method<br/>that returns the answer]
  C --> T[Test it with a table<br/>of inputs and answers]
  T --> B[Say its Big-O<br/>and a faster way]
```

## Idea: a program is a method that returns its answer (lesson 27)

### What it is

Each interview program in lesson 27 is a small `static` method that **returns** its answer, such as
`NumberPrograms.isPrime(97)` giving `true`. A separate `main` method prints a demo.

### Why we need it

A method that only prints cannot be tested or used again. A method that returns its answer can be
checked by a test with many inputs, and called from other code.

### Cricket comparison

A scorer who only shouts the score across the ground, against one who writes it on the board.
Everyone can check and use what is on the board. A returned value is the score written on the board.

### In this repository

[`NumberPrograms`](../../src/main/java/io/github/logeshlodi/javacore/lesson27_programs/NumberPrograms.java),
[`StringPrograms`](../../src/main/java/io/github/logeshlodi/javacore/lesson27_programs/StringPrograms.java),
[`ArrayPrograms`](../../src/main/java/io/github/logeshlodi/javacore/lesson27_programs/ArrayPrograms.java),
[`PatternPrograms`](../../src/main/java/io/github/logeshlodi/javacore/lesson27_programs/PatternPrograms.java)
and [`RegexPrograms`](../../src/main/java/io/github/logeshlodi/javacore/lesson27_programs/RegexPrograms.java).
The [index of the old programs](../programs-index.md) says which old file each one replaces.

### Common mistake

Reading the numbers from the keyboard inside the method. Pass them in as parameters, and keep the
keyboard for `main`.

## Idea: testing with a table of inputs (lesson 27)

### What it is

A **parameterized test** runs one test method once for every row of a table. JUnit's `@CsvSource`
holds the table in the test itself:

```java
@ParameterizedTest
@CsvSource({"-7,false", "0,false", "1,false", "2,true", "3,true", "4,false", "97,true", "2147483647,true"})
void primes(int n, boolean expected) {
    assertThat(NumberPrograms.isPrime(n)).isEqualTo(expected);
}
```

### Why we need it

The same check with many inputs is one method, not eight copies. The report shows one line per row,
so you see exactly which input failed.

### Cricket comparison

A bowling machine set to a list of deliveries: the same batter, the same drill, a different ball
each time. One drill, many balls, a note of which ball beat the bat.

### In this repository

[`InterviewProgramsTest`](../../src/test/java/io/github/logeshlodi/javacore/InterviewProgramsTest.java)
holds these tables, grouped with `@Nested` classes for numbers, strings, arrays, and patterns and
regex. The worked example's `ScorecardTest` does the same with `@CsvFileSource`, reading the table
from a file.

### Common mistake

Testing only the happy case. The bugs live at the edges: negative numbers, 0, 1, the largest `int`,
an empty string. Notice that the prime table above has all of them.

## Idea: edge cases (lessons 27, 33)

### What it is

An **edge case** is an input at the limit of what is allowed: empty, one item, the first or last,
the largest or smallest value, a value that is missing.

### Why we need it

Most code works for the middle of the range. It breaks at the ends, where a loop runs one time too
many or a division has nothing to divide by.

### Cricket comparison

The last ball of an over is an edge case: the strike changes even on a dot ball. So is a batter on
0 off 0 balls, whose strike rate must not crash the scoreboard. The worked example tests both.

### In this repository

[`AlgorithmsTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson33_algorithms/AlgorithmsTest.java)
lists the edge cases for each algorithm, and each algorithm's Javadoc names them, for example in
[`SearchingExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/SearchingExample.java).

### Common mistake

Writing the test after looking at the code, so it only checks what the code already does. Write the
edge cases down first, from the question.

## Idea: Big-O (lesson 33)

### What it is

**Big-O** says how the work grows when the input grows. O(1) stays the same; O(log n) adds a step
each time the input doubles; O(n) doubles with it; O(n log n) a little more; O(n squared)
quadruples.

### Why we need it

An answer that is fine for 10 items can take hours for a million. Interviewers ask for the Big-O
of every answer, and then for a faster one.

### Cricket comparison

Finding a player's score on a scorecard sorted by name: open it in the middle, go left or right,
repeat. That is binary search, O(log n). Reading every line from the top is O(n). With 11 players
nobody notices; with every player in a tournament's history, everybody does.

### In this repository

[`BigONotesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/BigONotesExample.java)
counts the steps of three ways to find a duplicate, so the growth is visible.
[`SearchingExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/SearchingExample.java)
and [`SortingExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/SortingExample.java)
give the Big-O of each method.

### Common mistake

A loop inside a loop over the same list, to find pairs or duplicates. That is O(n squared). A
`Set` or a `Map` usually does it in one pass, O(n).

## Idea: the techniques that come up again and again (lesson 33)

### What it is

A few ideas solve most coding-round questions: **two pointers** on a sorted array, a **sliding
window** for "the best run of k in a row", **prefix sums** for fast totals, **recursion** (a method
that calls itself, with a base case that stops it) and **memoisation** (remembering answers you
already worked out).

### Why we need it

Knowing the patterns means you recognise the question instead of inventing an answer from nothing
under pressure.

### Cricket comparison

"Which three overs in a row gave the most runs?" is a sliding window: add the new over, take away
the one that fell out of the window, instead of adding all three again each time.

### In this repository

[`ArrayTechniquesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/ArrayTechniquesExample.java),
[`RecursionExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/RecursionExample.java),
[`DataStructuresExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/DataStructuresExample.java)
and [`GraphExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson33_algorithms/GraphExample.java).
Run `./mvnw test -Dtest=AlgorithmsTest`.

### Common mistake

A recursive method with no base case, or one that never reaches it. It calls itself until the stack
runs out and throws `StackOverflowError`.

## Idea: trick questions and a mini project (lessons 28, 29)

### What it is

Lesson 28 collects short questions that look easy and catch people out, each printed with its
answer and the reason. Lesson 29 is a small console loan calculator that uses everything from the
earlier chapters.

### Why we need it

Trick questions test whether you know the rules exactly, not roughly. A mini project shows you can
put the pieces together into one working program.

### Cricket comparison

A quiz on the laws of cricket: "can a batter be out stumped off a wide?" (yes). Most fans say no. The
worked example's `Dismissal.possibleOffAWide()` knows the answer.

### In this repository

[`TrickQuestionsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson28_interview/TrickQuestionsExample.java),
[`TimeAgoFormatter`](../../src/main/java/io/github/logeshlodi/javacore/lesson28_interview/TimeAgoFormatter.java)
and [`UseLoanExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson29_miniproject/UseLoanExample.java).
`LessonOutputTest` checks the loan menu, including bad input.

### Common mistake

Learning the answers by heart without the reason. The interviewer changes one word and the memorised
answer is wrong. Read the reason each line prints.

## Try it yourself

1. Run `./mvnw test -Dtest='InterviewProgramsTest,AlgorithmsTest'` and count the tests.
2. Add a row `"9,false"` to the `primes` table in `InterviewProgramsTest`. It should pass. Then add
   `"9,true"` and read the failure, and take it out again.
3. Write a method that finds the best three overs in a row from an array of runs per over, first
   with a loop inside a loop, then with a sliding window.

## Quiz

1. Why should an interview program return its answer instead of printing it?
   <details><summary>Answer</summary>So a test can check it with many inputs, and other code can use it.</details>
2. Name four edge cases for "find the largest number in an array".
   <details><summary>Answer</summary>An empty array, one element, all elements equal, and the largest at the first or last position. Negative numbers too.</details>
3. What is the Big-O of binary search, and what does it need?
   <details><summary>Answer</summary>O(log n). The array must be sorted.</details>
4. How do you turn "find a duplicate" from O(n squared) into O(n)?
   <details><summary>Answer</summary>Walk the list once and keep what you have seen in a <code>HashSet</code>; stop when <code>add</code> returns false.</details>
5. What does every recursive method need?
   <details><summary>Answer</summary>A base case that stops, and a step that moves towards it.</details>

## Summary

- Write programs as methods that return answers.
- Test with a table, and put the edge cases in it.
- Give the Big-O of every answer, then look for a faster one.
- Two pointers, sliding windows, maps and memoisation solve most questions.
- Know the reason, not just the answer.

## Next

[Chapter 6: design](06-design.md). Interview questions for these lessons are in
[interview-prep.md](../interview-prep.md), topics 12 and 14.
