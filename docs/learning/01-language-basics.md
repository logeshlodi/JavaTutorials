# Chapter 1: language basics (lessons 01, 02, 09, 10, 19)

## About this chapter

- **Read time:** 30 minutes
- **Level:** Beginner
- **You need first:** [Chapter 0](00-start-from-zero.md) and the [worked example](worked-example-cricket.md)
- **By the end you can:** pick the right type for a value, choose a path with `if` and `switch`,
  repeat work with loops, and use arrays, strings and the keyboard

## The big picture

```mermaid
flowchart LR
  V[Values in variables<br/>lesson 01: types] --> O[Work on them<br/>lesson 01: operators]
  O --> D{Choose a path<br/>lesson 02: if, switch}
  D --> L[Repeat<br/>lesson 02: loops]
  L --> A[Many values at once<br/>lesson 09: arrays]
  A --> S[Text<br/>lesson 10: strings]
  K[The keyboard<br/>lesson 19: Scanner] --> V
```

## Idea: primitive types and casting (lesson 01)

### What it is

Java has eight **primitive types** for simple values. The ones you use most are `int` (whole
numbers), `long` (very large whole numbers), `double` (decimals), `boolean` (true or false) and
`char` (one letter). A **cast** such as `(int) 9.87` turns one type into another, here dropping the
decimal part to give `9`.

### Why we need it

Each type takes a fixed amount of memory and holds a fixed range. Picking the right one stops
wrong answers: an `int` cannot go above 2,147,483,647.

### Cricket comparison

A scoreboard has a slot with three digits for the total. It is fine for 999 runs, but it cannot show
1,000. An `int` is a slot with a fixed number of digits. Go past the top, and the number wraps round
to a large negative one, with no warning.

### In this repository

[`PrimitiveTypesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson01_basics/PrimitiveTypesExample.java)
prints the range of each type and shows `MAX_VALUE + 1` wrapping round.
[`CrashCourseTopicsTest`](../../src/test/java/io/github/logeshlodi/javacore/CrashCourseTopicsTest.java)
checks it in `overflowAndCasting`.

### Common mistake

Adding large numbers in an `int` and getting a negative answer. Use `long`, or `Math.addExact`,
which throws an error instead of wrapping round.

## Idea: operators (lesson 01)

### What it is

**Operators** do the work: `+ - * /` for sums, `%` for the remainder, `==` and `<` to compare, `&&`
(and), `||` (or) and `!` (not) to combine conditions. `runs++` adds one to `runs`.

### Why we need it

Almost every rule is a sum or a comparison: "runs needed = target minus runs", "is the batter on
50 or more?", "is this an odd number of runs?".

### Cricket comparison

`runs % 2 == 1` asks "is the number of runs odd?". That is exactly the rule for strike: after 1 or
3 runs the batters have crossed and swap ends. The worked example's `Innings.bowl` uses this line.

### In this repository

[`ArithmeticOperatorsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson01_basics/ArithmeticOperatorsExample.java)
and [`RelationalAndLogicalOperatorsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson01_basics/RelationalAndLogicalOperatorsExample.java).
Run one:

```bash
./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson01_basics.ArithmeticOperatorsExample
```

### Common mistake

Forgetting that `int / int` drops the decimal part. `15 / 4` is `3`, not `3.75`. Make one side a
`double` first: `15 * 1.0 / 4`.

## Idea: choosing a path with if and switch (lesson 02)

### What it is

`if`, `else if` and `else` check conditions from the top, and only the first true one runs. A
`switch` picks one case from a list of values. The modern arrow form gives back a value:

```java
String result = switch (dismissal) {
    case RUN_OUT -> "fielders";
    case BOWLED, CAUGHT, LBW, STUMPED -> "bowler";
};
```

### Why we need it

Rules have choices. A `switch` is clearer than a long chain of `else if` when you choose by one value.

### Cricket comparison

The umpire's signals: one finger for out, arms out wide for a wide, a wave for a four, both arms up
for a six. One event, one signal from a fixed list. That is a `switch`.

### In this repository

[`IfElseExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/IfElseExample.java),
[`SwitchExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/SwitchExample.java)
and [`TernaryOperatorExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/TernaryOperatorExample.java).
The worked example's `Dismissal.describe` is a `switch` on an enum.

### Common mistake

In the old `case X:` form, forgetting `break`, so the next case runs too. The arrow form
`case X ->` never falls through.

## Idea: loops (lesson 02)

### What it is

A **loop** repeats some lines. `for` counts a fixed number of rounds, `while` repeats while a
condition is true, and `do-while` runs once before it checks. `break` leaves a loop early and
`continue` skips to the next round.

### Why we need it

Without loops you would write the same line six times for six balls, or a thousand times for a
thousand records.

### Cricket comparison

An over is a loop: bowl, and repeat until six legal balls are done. A wide does not count, so the
over goes on. That is why an over is more like a `while` loop ("until six legal balls") than a
`for` loop ("exactly six deliveries").

### In this repository

[`LoopsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/LoopsExample.java),
[`NestedLoopsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/NestedLoopsExample.java)
and [`BreakAndContinueExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/BreakAndContinueExample.java).
`BallRulesTest.sixBallsAnOver` bowls a wide and then six balls in a `for` loop.

### Common mistake

A loop that never ends, because the condition never becomes false: `while (balls < 6)` with no
`balls++` inside. If a program hangs, look for the line that should move the loop forward.

## Idea: arrays (lesson 09)

### What it is

An **array** holds a fixed number of values of one type, numbered from 0. `int[] overRuns = new int[6];`
makes six boxes, `overRuns[0]` to `overRuns[5]`. `overRuns.length` is 6.

### Why we need it

When you have many values of the same kind, such as the runs off each ball of an over, one array is
easier to loop over than six separate variables.

### Cricket comparison

The six balls of an over, written in a row in the scorebook: `0 4 1 0 2 1`. Ball one is in the first
box. Java counts the first box as 0, which is the part the comparison gets wrong: scorers count from 1.

### In this repository

[`ArrayBasicsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson09_arrays/ArrayBasicsExample.java),
[`EnhancedForLoopExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson09_arrays/EnhancedForLoopExample.java)
and [`ForLoopAndJaggedArrayExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson09_arrays/ForLoopAndJaggedArrayExample.java),
which also shows a 2D array whose rows have different lengths.

### Common mistake

Going one past the end: `overRuns[6]` throws `ArrayIndexOutOfBoundsException`. Loop with
`i < overRuns.length`, not `i <= overRuns.length`, or use `for (int runs : overRuns)`.

## Idea: strings (lesson 10)

### What it is

A `String` is text. It has methods such as `length()`, `toUpperCase()`, `contains("Iyer")`,
`split(",")` and `strip()`. A string never changes: `toUpperCase()` gives you a new string.

### Why we need it

Names, messages, file lines and web pages are all text. Most test data arrives as text and has to be
split, cleaned and compared.

### Cricket comparison

A line of commentary, "Iyer drives, FOUR", is text. You can search it for "FOUR", cut it at the
comma, or shout it in capitals, but the words that were said do not change.

### In this repository

[`StringOperationsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson10_strings/StringOperationsExample.java)
compares strings with `==` and with `equals`. The worked example's `BallCsvReader` uses `split(",", -1)`
and `strip()` on every line of the CSV file.

### Common mistake

Comparing strings with `==`. It asks "is this the same object?", not "is this the same text?".
Always use `equals`: `batter.equals("Rohan Iyer")`.

## Idea: reading the keyboard (lesson 19)

### What it is

`Scanner` reads what a person types. `nextLine()` reads a whole line, and `nextInt()` reads one
whole number.

### Why we need it

Some programs ask questions: "How many overs?", "Which batter?". A scanner turns what the person
types into values the program can use.

### Cricket comparison

The scorer asking the umpire "was that a wide?" and writing down the answer. The program waits for
the answer before it carries on, and a silly answer ("banana") has to be handled, not ignored.

### In this repository

[`ScannerInputExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson19_userinput/ScannerInputExample.java)
and [`SumOfNumbersExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson19_userinput/SumOfNumbersExample.java).
In the tests, `AllLessonsRunTest` types the input for them (see `KEYBOARD_INPUT`), so they never wait
for a person.

### Common mistake

Calling `nextLine()` straight after `nextInt()` and getting an empty line. `nextInt()` leaves the
Enter key behind. Read the rest of the line first, or read every line with `nextLine()` and turn it
into a number with `Integer.parseInt`.

## Try it yourself

1. Run `./mvnw test -Dtest=CrashCourseTopicsTest` and find the test for integer division.
2. In `LoopsExample`, change a loop so it counts down instead of up. Run it and check the output.
3. Write a tiny program with an array of the six balls `0, 4, 1, 0, 2, 1`, add them up in a loop and
   print the total. It should print 8.

## Quiz

1. What is `Integer.MAX_VALUE + 1`?
   <details><summary>Answer</summary><code>Integer.MIN_VALUE</code>, a large negative number. An <code>int</code> wraps round on overflow with no error.</details>
2. Why is `runs % 2 == 1` the rule for changing strike?
   <details><summary>Answer</summary><code>%</code> gives the remainder. An odd number of runs (1, 3) leaves remainder 1: the batters crossed and swapped ends.</details>
3. How is `case X ->` different from `case X:`?
   <details><summary>Answer</summary>The arrow form never falls through to the next case, and the whole <code>switch</code> can give back a value.</details>
4. What are the first and last indexes of `new int[6]`?
   <details><summary>Answer</summary>0 and 5. Index 6 throws <code>ArrayIndexOutOfBoundsException</code>.</details>
5. Why use `equals` and not `==` for strings?
   <details><summary>Answer</summary><code>==</code> checks whether both are the same object. <code>equals</code> checks whether the text is the same.</details>

## Summary

- Pick the type by the value: `int`, `long`, `double`, `boolean`, `String`.
- `int / int` drops the decimal; `%` gives the remainder.
- Prefer the arrow `switch`; make sure every loop can end.
- Arrays count from 0 and have a fixed length.
- Compare strings with `equals`.

## Next

[Chapter 2: objects and classes](02-objects-and-classes.md). Interview questions for these lessons
are in [interview-prep.md](../interview-prep.md), topics 1 to 3.
