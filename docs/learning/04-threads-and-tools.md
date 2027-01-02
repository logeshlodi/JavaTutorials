# Chapter 4: threads and tools (lessons 22, 24 to 26, 34, 37)

## About this chapter

- **Read time:** 35 minutes
- **Level:** Intermediate
- **You need first:** [Chapter 3](03-standard-library.md)
- **By the end you can:** run work on several threads without losing updates, and use the tools a
  test framework is built on: logging, Excel test data, a database and an HTTP API

## The big picture

```mermaid
flowchart TB
  M[main thread] -->|start| T1[Thread 1]
  M -->|start| T2[Thread 2]
  T1 & T2 -->|update| C[(Shared counter<br/>synchronized or atomic)]
  M -->|submit tasks| P[Thread pool or<br/>virtual threads]
  subgraph Tools[Tools a test framework uses]
    LOG[Log4j 2: logs<br/>lesson 24]
    XL[Apache POI: Excel data<br/>lesson 25]
    DB[JDBC and H2: a database<br/>lesson 26]
    API[HttpClient and Jackson<br/>lesson 37]
  end
  P --> Tools
```

## Idea: threads (lesson 22)

### What it is

A **thread** is one line of work inside a program. A program starts with one (the main thread) and
can start more, which run at the same time. `start()` begins a thread, and `join()` waits for it to
finish.

### Why we need it

Some work is waiting: for a file, a database or a web page. With several threads the program does
other work while one waits. Test frameworks use threads to run many tests at once.

### Cricket comparison

Nets practice: several bowlers bowl in different lanes at the same time, instead of one after
another. The coach (the main thread) waits until every lane has finished (`join`) before the team
talk.

### In this repository

[`ThreadClassExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson22_threads/ThreadClassExample.java),
[`RunnableExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson22_threads/RunnableExample.java),
[`ThreadLambdaExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson22_threads/ThreadLambdaExample.java)
and [`JoinAndIsAliveExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson22_threads/JoinAndIsAliveExample.java).

### Common mistake

Calling `run()` instead of `start()`. `run()` does the work on the current thread, so nothing runs
at the same time. `start()` makes a new thread.

## Idea: race conditions, synchronized and atomics (lessons 22, 34)

### What it is

A **race condition** happens when two threads change the same value at the same time and one change
is lost. `synchronized` lets only one thread into a block at a time. An `AtomicInteger` adds one in a
single step that cannot be split. `ReentrantLock` is a lock you can give up on after a time.

### Why we need it

Without them, a counter updated by two threads 10,000 times each usually ends below 20,000, and the
answer changes from run to run. That is the worst kind of bug: it hides when you look for it.

### Cricket comparison

Two scorers writing in one scorebook at once. Both read "182", both add a run, both write "183".
One run is lost. `synchronized` is the rule that only the scorer holding the pen may write.

### In this repository

[`SynchronizedExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson22_threads/SynchronizedExample.java),
[`ThreadSafetyExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson22_threads/ThreadSafetyExample.java),
and in lesson 34 [`LockExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson34_concurrency/LockExample.java)
and [`DeadlockExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson34_concurrency/DeadlockExample.java).
`LessonOutputTest.synchronizedAndAtomicCountersNeverLoseUpdates` checks the safe counters.

### Common mistake

Two threads taking two locks in a different order, so each waits for the other for ever: a
**deadlock**. Take locks in one fixed order everywhere, as `DeadlockExample` shows.

## Idea: thread pools and virtual threads (lessons 23, 34)

### What it is

A **thread pool** (an `ExecutorService`) keeps a few threads and hands them tasks from a queue. A
`Future` is the promise of a task's answer. **Virtual threads** (Java 21 and later) are very light
threads: the JVM can run thousands of them for work that mostly waits.

### Why we need it

Starting a new operating-system thread for every small task is slow and uses memory. A pool reuses
threads; virtual threads make waiting cheap.

### Cricket comparison

A team has a fixed squad of bowlers and many overs to bowl. The captain hands each over to a bowler
who is free, instead of signing a new bowler for every over. That is a pool.

### In this repository

[`ExecutorExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson34_concurrency/ExecutorExample.java),
[`BlockingQueueExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson34_concurrency/BlockingQueueExample.java)
and [`VirtualThreadsExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson23_modernjava/VirtualThreadsExample.java),
where 1,000 tasks that each wait 50 ms finish in well under a second. Run
`./mvnw test -Dtest=ConcurrencyTest`.

### Common mistake

Never calling `get()` on a `Future`. If the task threw an exception, nobody ever sees it. Call
`get()`, or use `CompletableFuture` and handle the failure.

## Idea: logging (lesson 24)

### What it is

**Logging** writes messages about what a program is doing to the console or a file, each with a
**level**: `DEBUG`, `INFO`, `WARN`, `ERROR`. Log4j 2 is the library used here. A configuration
file decides which levels go where.

### Why we need it

When a test fails at night on a CI server, nobody is watching. The log is the only record of what
happened. Levels let you keep the detail in a file and only the important lines on screen.

### Cricket comparison

Ball-by-ball commentary. Every ball is written down, with more detail for a wicket than a dot ball,
so someone who missed the match can still find out what happened and when.

### In this repository

[`ProgrammaticConfigExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson24_logging/ProgrammaticConfigExample.java),
[`XmlConfigExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson24_logging/XmlConfigExample.java)
and [`PropertiesConfigExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson24_logging/PropertiesConfigExample.java).
The XML lesson writes to `target/logs/xml-lesson.log`.

### Common mistake

`System.out.println` everywhere instead of a logger. You cannot turn it down, send it to a file or
see when it was written. Use a logger, and never log a password.

## Idea: test data from Excel and a database (lessons 25, 26)

### What it is

**Apache POI** reads and writes Excel files, so test data can live in a sheet. **JDBC** is Java's way
to talk to a database: open a `Connection`, run SQL with a `PreparedStatement`, read the
`ResultSet`. **H2** is a database that runs inside the program, in memory.

### Why we need it

Testers often get their data from a spreadsheet and check results in a database. Knowing both means
a test can read its inputs and check what the application saved.

### Cricket comparison

The statistician's spreadsheet of every player's career runs is the Excel file. The board's records
office, where you ask "who has the most hundreds?" and get an exact answer, is the database.

### In this repository

[`ExcelReaderExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson25_exceldata/ExcelReaderExample.java)
reads `src/main/resources/data/test-data.xlsx`, and
[`JdbcExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson26_jdbc/JdbcExample.java)
inserts rows into H2 and reads them back. `LessonOutputTest` checks both.

### Common mistake

Building SQL by adding strings: `"... where name = '" + name + "'"`. A name such as `O'Brien` breaks
it, and a wicked one can change the query (SQL injection). Use a `PreparedStatement` with `?`.

## Idea: HTTP and JSON (lesson 37)

### What it is

**HTTP** is how programs talk to web servers: a request (GET to read, POST to send) and a response
with a **status code** (200 OK, 404 not found) and a body. **JSON** is the text format most APIs
use. The JDK's `HttpClient` sends requests, and **Jackson** turns JSON into Java objects and back.

### Why we need it

API testing is a large part of a tester's job. Knowing how a request and a response work, without a
big framework, makes every API tool easier to learn.

### Cricket comparison

A live score app asks the server "what is the score?" and gets back
`{"team": "Chennai Chargers", "runs": 34, "wickets": 2}`. That question is an HTTP GET, and the
answer is JSON.

### In this repository

[`JsonExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson37_httpjson/JsonExample.java),
[`HttpClientExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson37_httpjson/HttpClientExample.java)
and [`PracticeApi`](../../src/main/java/io/github/logeshlodi/javacore/lesson37_httpjson/PracticeApi.java),
a small API that runs on your own computer. Run `./mvnw test -Dtest=HttpJsonTest`.

### Common mistake

Treating a 404 as an exception. `HttpClient` gives you the response whatever the status. Check
`response.statusCode()` yourself.

## Try it yourself

1. Run `SynchronizedExample` three times:
   `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson22_threads.SynchronizedExample`.
   Does the unsafe counter give the same answer each time?
2. Run `JdbcExample` and find the `?` in its SQL.
3. Write a JSON text for the worked example's batting card line for Rohan Iyer, with the runs, balls
   and strike rate.

## Quiz

1. What is the difference between `run()` and `start()`?
   <details><summary>Answer</summary><code>start()</code> makes a new thread that calls <code>run()</code>. Calling <code>run()</code> yourself runs it on the current thread.</details>
2. How do you stop a deadlock between two locks?
   <details><summary>Answer</summary>Take the locks in the same fixed order in every thread.</details>
3. When are virtual threads a good choice?
   <details><summary>Answer</summary>For many tasks that mostly wait, such as HTTP calls or database queries.</details>
4. Why `PreparedStatement` and not SQL built with `+`?
   <details><summary>Answer</summary>It keeps data apart from the SQL, which stops SQL injection and handles quotes in names.</details>
5. Does `HttpClient` throw an exception on a 404?
   <details><summary>Answer</summary>No. It returns the response; the test checks the status code.</details>

## Summary

- `start()` a thread, `join()` to wait for it.
- Shared changing data needs `synchronized`, a lock or an atomic.
- Use pools or virtual threads, and always look at a `Future`'s answer.
- Log with levels, never with `System.out` and never with secrets.
- `PreparedStatement` for SQL; check HTTP status codes yourself.

## Next

[Chapter 5: interview programs and algorithms](05-interview-programs.md). Interview questions for
these lessons are in [interview-prep.md](../interview-prep.md), topics 9, 11 and 15.
