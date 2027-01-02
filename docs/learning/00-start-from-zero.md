# Chapter 0: start from zero

## About this chapter

- **Read time:** 30 minutes
- **Level:** Beginner, no programming needed
- **You need first:** nothing. A computer with Java 25 and this repository on it helps, see the
  [quick start](../../README.md#quick-start).
- **By the end you can:** explain what a Java program is, run one, change it, and check it with a test

## The big picture

```mermaid
flowchart LR
  W[You write<br/>HelloCricketExample.java] -->|javac compiles| C[HelloCricketExample.class<br/>bytecode]
  C -->|java runs it| J[The JVM]
  J --> M[main method:<br/>line 1, line 2, line 3...]
  M --> O[Lines printed<br/>on the screen]
  T[A test] -->|runs the same code| M
  T --> R{Pass or fail?}
```

You write instructions in a file. The compiler checks them and turns them into bytecode. The JVM
runs the bytecode, starting at `main`, one line after another. A test runs the same code and checks
that the answer is the one it should be.

## Idea: a program

### What it is

A program is a list of instructions that a computer follows exactly, from top to bottom. The
computer does not guess what you meant. It does what you wrote.

### Why we need it

A computer can add a million numbers in a second, but only if someone tells it the steps. A program
is how you tell it. Write the steps once, and the computer repeats them as often as you like.

### Cricket comparison

A scorer follows rules: a FOUR adds four runs, a wide adds one run but is not a ball of the over,
and six balls make an over. Give two scorers the same balls and the same rules, and they get the
same total. A program is those rules written down so exactly that a machine can be the scorer.

The comparison stops here: a human scorer can spot a strange ball and ask the umpire. A program only
knows the rules you wrote.

### In this repository

Every lesson is a small program. The first one about cricket is
[`HelloCricketExample.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/HelloCricketExample.java).
Read it now: it is 50 lines, and most of them are comments.

### Common mistake

Expecting the computer to "know what you meant". If you type `run` where the code says `runs`, Java
does not guess. It stops and tells you it cannot find `run`. Read that message: it names the file
and the line.

## Idea: compile, then run (the JDK and the JVM)

### What it is

Java code is written in files ending in `.java`. The **compiler** (`javac`) checks the code and
turns it into **bytecode**, files ending in `.class`. The **JVM** (Java Virtual Machine) runs the
bytecode. The **JDK** (Java Development Kit) is the download that gives you both.

### Why we need it

The compiler finds many mistakes before the program ever runs: a misspelt name, text where a
number should be, a missing bracket. The JVM lets the same bytecode run on Windows, Mac and Linux
without changes. People call this "write once, run anywhere".

### Cricket comparison

Before the toss, the match referee checks both team sheets: eleven players, all registered, no
one listed twice. A wrong sheet is sent back before a ball is bowled. The compiler is that referee.
The JVM is the umpire who then runs the match, and a good umpire can stand at any ground in the world.

### In this repository

[`HelloWorldExample.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson01_basics/HelloWorldExample.java)
is the smallest program. Compile and run it:

```bash
./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson01_basics.HelloWorldExample
```

`compile` runs the compiler and puts the `.class` files in `target/classes`. `exec:java` starts the
JVM on the class you name.

### Common mistake

Installing only a JRE (a "runtime") and wondering why there is no compiler. You need the JDK.
Check with `java -version`: this repository needs 25 or newer.

## Idea: a class and the main method

### What it is

In Java every instruction lives inside a **class**, a named block of code between `{` and `}`. A
program starts at one special method, **main**:

```java
public class HelloWorldExample {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

`System.out.println(...)` prints one line on the screen.

### Why we need it

The JVM needs to know where to begin. It always looks for `public static void main(String[] args)`,
the same words every time, so any Java program can be started the same way.

### Cricket comparison

Every match starts with the toss. Whatever happens later, the toss comes first, and everyone knows
where to find it. `main` is the toss of a Java program.

### In this repository

Every lesson class with a `main` method is a program you can run. The test
[`AllLessonsRunTest`](../../src/test/java/io/github/logeshlodi/javacore/AllLessonsRunTest.java)
finds every one of them, runs it, and fails if it crashes or prints nothing.

### Common mistake

A file name that does not match the class name. A `public class ScorecardExample` must be in a file
called `ScorecardExample.java`, with the same capital letters, or it does not compile.

## Idea: variables and types

### What it is

A **variable** is a named box that holds one value. Its **type** says what kind of value fits:

```java
String batter = "Rohan Iyer";   // text
int runs = 64;                  // a whole number
double rate = 110.3;            // a number with a decimal point
boolean notOut = true;          // true or false
```

`runs = runs + 4;` takes the old value, adds four, and puts the answer back in the same box.

### Why we need it

A program has to remember things while it works: the score so far, whose turn it is. Types let the
compiler stop silly mistakes, such as putting the word "four" where a number should be.

### Cricket comparison

The scoreboard at a ground has fixed slots: one for the total, one for wickets, one for overs, one
for the batter's name. You cannot put a name in the wickets slot. A variable is one slot, and its
type says what may go in it.

### In this repository

[`HelloCricketExample.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/HelloCricketExample.java)
keeps a batter's runs and balls in two `int` variables and adds a FOUR. Chapter 1 goes further with
[`VariablesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson01_basics/VariablesExample.java)
and [`PrimitiveTypesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson01_basics/PrimitiveTypesExample.java).

### Common mistake

Dividing two whole numbers and expecting a decimal. `64 / 58` is `1` in Java, because an `int`
divided by an `int` gives an `int`. Write `64 * 100.0 / 58` to get `110.34...`.

## Idea: methods

### What it is

A **method** is a named set of steps you can use again. It takes some values in (its
**parameters**) and can give one value back (its **return value**):

```java
static double strikeRate(int runs, int balls) {
    double exact = runs * 100.0 / balls;
    return Math.round(exact * 10) / 10.0;
}
```

`strikeRate(68, 59)` gives back `115.3`.

### Why we need it

Without methods you would copy the same lines every time you need them, and a fix would have to be
made in every copy. With a method you write the steps once and give them a name that says what they do.

### Cricket comparison

A bowler's run-up is the same steps every ball: mark, approach, jump, deliver. Nobody plans it again
for every ball. A method is a run-up: practised once, used again and again.

### In this repository

`strikeRate` is in `HelloCricketExample`. The worked example has a better one,
[`StrikeRate.of`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/StrikeRate.java),
which also handles a batter who has faced no balls yet.

### Common mistake

Giving a method a name that hides what it does, like `calc` or `doIt`. Name it for its answer:
`strikeRate`, `isAllOut`, `topScorers`.

## Idea: making a decision with if

### What it is

`if` runs some lines only when a condition is true. `else` runs other lines when it is false:

```java
if (runs >= 50) {
    System.out.println(batter + " has passed fifty");
} else {
    System.out.println(batter + " needs " + (50 - runs) + " more for fifty");
}
```

A condition uses comparisons: `>=` (at least), `==` (equal to), `!=` (not equal to), `<` (less than).

### Why we need it

Real rules have choices in them. Without `if`, a program would do exactly the same thing every
time, whatever the score.

### Cricket comparison

The umpire's decision: if the ball would have hit the stumps, the batter is out lbw, otherwise not
out. The same question, asked every time, with two possible answers.

### In this repository

`HelloCricketExample` prints "has passed fifty" only when the runs are 50 or more. Chapter 1 shows
`else if` and `switch` in
[`IfElseExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/IfElseExample.java)
and [`SwitchExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson02_controlflow/SwitchExample.java).

### Common mistake

Writing `=` when you mean `==`. One `=` puts a value in a box; two compare. For text, use
`name.equals("Rohan Iyer")`, not `==` (chapter 1 explains why).

## Idea: testing your own code

### What it is

**Testing** means checking that software does what it should: you try it, compare what happens with
what should happen, and report any difference. An **automated test** is a small piece of code that
does the checking for you. It has three parts: **arrange** (set things up), **act** (run the code)
and **assert** (check the answer).

```java
@Test
void strikeRateIsRunsTimesOneHundredDividedByBalls() {
    assertThat(StrikeRate.of(64, 58)).hasToString("110.3");
}
```

### Why we need it

People make mistakes, and a program that worked yesterday can break when someone changes it today.
A test checks it again in a second, every time, so a mistake is found by you and not by the person
who uses your program.

### Cricket comparison

The third umpire. The on-field umpire gives a decision, and the third umpire checks it against the
replay before it counts. A test is the third umpire for your code: nothing counts until it has been
checked against what should happen.

The comparison stops here: a third umpire checks one decision. A test checks the same things again
after every change.

### In this repository

Tests live under `src/test/java`. [`ScorecardTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson00_cricket/ScorecardTest.java)
checks the worked example's scorecard. **JUnit** is the framework that finds methods marked `@Test`
and runs them. **AssertJ** gives the `assertThat(...)` checks.

### Common mistake

A test with no assert. It runs the code but checks nothing, so it passes even when the answer is
wrong. Every test needs at least one `assertThat(...)`.

## Idea: Maven and the wrapper

### What it is

**Maven** is the build tool. It downloads the libraries the code needs (such as JUnit), compiles the
code and runs the tests. [`pom.xml`](../../pom.xml) lists the libraries and their versions.
`./mvnw` is the **Maven Wrapper**: a small script that downloads the right Maven for you.

### Why we need it

Without it you would download every library by hand, and each person might get a different version.
With it, one command builds the project the same way on every computer.

### Cricket comparison

The kit bag. Bats, pads, gloves and helmet all go in one bag, packed the same way for every match,
so nobody arrives without gloves. `pom.xml` is the list of what goes in the bag, and Maven packs it.

### In this repository

```bash
./mvnw verify      # compile everything and run every test
```

On Windows use `mvnw.cmd verify`. The test reports are written to `target/surefire-reports`.

### Common mistake

Installing Maven by hand and getting a different version. Use `./mvnw`: everyone then builds with
the same Maven.

## Try it yourself

1. Run `HelloCricketExample`:
   `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.HelloCricketExample`.
   Count the lines it prints.
2. In `HelloCricketExample`, change `int runs = 64;` to `int runs = 40;` and run it again. Which line
   disappears, and why?
3. Change `int runs = 64;` to `int runs = "64";` and run it. Read the compiler's message, find the
   line number in it, then put the code back.

## Quiz

1. What does the compiler make from a `.java` file, and what runs it?
   <details><summary>Answer</summary>Bytecode in a <code>.class</code> file. The JVM runs the bytecode.</details>
2. Where does every Java program start?
   <details><summary>Answer</summary>At <code>public static void main(String[] args)</code> in the class you run.</details>
3. What is `7 / 2` in Java, and why?
   <details><summary>Answer</summary><code>3</code>. Both are <code>int</code>, so the answer is an <code>int</code> and the decimal part is dropped. <code>7 / 2.0</code> gives <code>3.5</code>.</details>
4. What are the three parts of a test?
   <details><summary>Answer</summary>Arrange (set things up), act (run the code), assert (check the answer).</details>
5. Does "all tests passed" mean the program has no bugs?
   <details><summary>Answer</summary>No. It means the things the tests check work. Bugs can hide where no test looks.</details>

## Summary

- A program is exact instructions; Java starts at `main`.
- The compiler checks and turns code into bytecode; the JVM runs it anywhere.
- Variables are named boxes with a type; methods are named steps you reuse.
- `if` makes a choice; a test checks the answer with `assertThat`.
- `./mvnw verify` builds and tests everything.

## Next

[Worked example: a cricket scorecard](worked-example-cricket.md), then
[Chapter 1: language basics](01-language-basics.md).
