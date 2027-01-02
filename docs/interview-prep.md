# Interview questions by topic

Each topic has beginner, intermediate and advanced questions with short answers, then an enterprise scenario,
common mistakes, best practices and trade-offs, and where to read more. The lesson that shows the answer in code
is named in brackets. Try answering out loud before you read the answer.

Official references used throughout: [Java 25 API](https://docs.oracle.com/en/java/javase/25/docs/api/),
[Java Language Specification](https://docs.oracle.com/javase/specs/), [dev.java learning paths](https://dev.java/learn/).

---

## How to explain this repo in an interview

**Two-minute answer**

"This is my core Java learning repository. It began as my 2019 practice: lessons in loose folders and a zip of 161
programs that were never built or run. I modernized it in December 2026. It now builds with Java 25 and the Maven
3.10.3 wrapper, and tests with JUnit 6.1.3 and AssertJ 3.27.7. The later lessons use Log4j 2.26.1, Apache POI
6.0.1, H2 2.6.260 and Jackson 2.23.1. There are 37 numbered lessons, from variables to OOP, collections, threads,
modern Java (records, sealed types, virtual threads), logging, Excel, JDBC, SOLID, design patterns, low-level
design, algorithms and HTTP with JSON. Each lesson is a small program with a `main` method, one concept per class.
The 2019 programs live on in the `practice` package. `./mvnw verify` compiles everything and runs every lesson, and
GitHub Actions does the same on Ubuntu and Windows for every push and pull request. It shows that I write Java I
can defend: tested, warning-free and with no secrets in it."

**Design choices and why**

- **`AllLessonsRunTest` finds every class with a `main` and runs it.** It fails on an exception or empty output, and
  a new lesson is picked up with no test change. Trade-off: it proves a lesson runs, not that its answer is right,
  so `LessonOutputTest`, `CrashCourseTopicsTest` and `InterviewProgramsTest` check the answers.
- **`PracticeProgramsRunTest` runs each 2019 program in its own JVM.** Some of them call `System.exit`, which would
  stop the test run. Trade-off: slower than calling `main` in the same JVM.
- **Secrets from the environment.** `lesson26_jdbc/JdbcExample` reads `DB_URL`, `DB_USER` and `DB_PASSWORD`, and falls
  back to an in-memory H2 database, so the lesson runs anywhere with no setup.
- **One package per topic, `lessonNN_topic`, and names that end in their role** (`...Example`, `...Test`). The
  number gives a learning order. Trade-off: renaming broke old class names, so `docs/programs-index.md` maps them.
- **The 2019 programs kept as written in `practice`, with modern tested versions in `lesson27_programs`.** The
  history stays visible. Trade-off: the kept programs still give 18 lint warnings.
- **Output under `target/`.** File and logging lessons write to `target/lesson-output` and `target/logs`, so a run
  leaves nothing in the project folder.

**One problem I solved**

- **Situation:** the old comparator lessons never returned 0, and some compared by subtraction.
- **Task:** fix the contract violation and teach why it matters.
- **Action:** rewrote them with `Integer.compare` and `Comparator.comparing...`, with the rule in the Javadoc
  (`lesson21_collections/ComparableInterfaceExample`).
- **Result:** no "violates its general contract" crashes, and the sorting lessons run in CI
  (`docs/validation-report.md`).

**Follow-up questions to expect**

- *Why is `a - b` a bad comparator?* It can overflow for large values and give the wrong sign. `Integer.compare`
  cannot. [ComparableInterfaceExample]
- *Why `PreparedStatement`?* It separates SQL from data, which stops SQL injection. [JdbcExample]
- *When would you use virtual threads?* For work that mostly waits, such as I/O; the JVM can run thousands.
  [VirtualThreadsExample]
- *How do you test a program that reads the keyboard?* `AllLessonsRunTest` supplies the keyboard input and captures
  the output.
- *Why did you replace Log4j 1.x?* It is end of life and vulnerable. Lesson 24 configures Log4j 2 in code, XML and
  properties.

**If they ask what you would improve**

- A JaCoCo coverage report in CI; branch coverage is not measured yet.
- A short exercise with a test to fill in at the end of each lesson.
- A Gradle build alongside Maven.

---

## 0. The worked example: a cricket scorecard (lesson 00)

- **B: Walk me through one program you wrote.** "It reads the balls of three overs from a CSV file, turns each
  line into a `Ball` record, and feeds them to an `Innings` object. `Innings` checks every ball against the rules
  (six balls an over, the right batter on strike, no bowler twice in a row) and works out the scorecard with
  streams." (`lesson00_cricket/ScorecardExample`)
- **B: Why is `Ball` a record and `Innings` a class?** A ball never changes once it is bowled, so it is plain data:
  a record gives the constructor, accessors, `equals` and `hashCode`. An innings changes with every ball and must
  protect its rules, so it is a class with private fields and one method, `bowl`, that changes them.
- **I: Why `BigDecimal` for the strike rate and not `double`?** `BigDecimal` rounds a decimal exactly the way a
  scorer does (110.3 for 64 off 58). A `double` stores binary fractions, so some halves round the wrong way.
  (`StrikeRate`, `ScorecardTest.strikeRate`)
- **I: What did you test at the edges?** 0 runs off 0 balls (no division by zero), 7 runs off one ball, a seventh
  ball in an over, a wide that does not count as a ball, a ball to the wrong batter and a bad CSV line, which is
  reported with its line number. (`BallRulesTest`)

---

## 1. Basics and control flow (lessons 01, 02)

**Beginner**
- *What is the difference between the JDK, JRE and JVM?* The JVM runs bytecode. The JRE was the JVM plus the
  standard library. The JDK adds the compiler and tools; since Java 11 you install the JDK only.
- *What are the eight primitive types?* byte, short, int, long, float, double, char, boolean. [PrimitiveTypesExample]
- *What does `17 / 5` give?* 3: dividing two ints drops the decimal part. [ArithmeticOperatorsExample]

**Intermediate**
- *Difference between `x++` and `++x`?* Postfix uses the old value then increments; prefix increments first.
- *What happens when an int overflows?* It wraps around silently (`MAX_VALUE + 1 == MIN_VALUE`).
  `Math.addExact` throws instead.
- *Switch statement versus switch expression?* The expression (`case X ->`) gives a value, never falls through
  and can be checked for exhaustiveness. [SwitchExample]

**Advanced**
- *Why is `0.1 + 0.2 != 0.3`?* Binary floating point cannot represent 0.1 exactly. Use `BigDecimal` for money.
- *What does `var` change?* Only the source code: the type is inferred at compile time and fixed.

**Enterprise scenario:** a nightly job sums transaction amounts stored as `double` and is a few paise off. Store
amounts as `long` paise or `BigDecimal`, and compare money with `compareTo`, not `equals` (which also compares
the scale).

**Common mistakes:** missing `break` in a classic switch; `if (a = b)` style typos (caught for non-booleans);
loop conditions off by one.

**Best practices and trade-offs:** prefer switch expressions; brace every if; use guard clauses instead of
deep nesting. `var` shortens code but hides the type when the right side is not obvious.

---

## 2. Strings (lesson 10, 23)

**Beginner**
- *Why compare strings with `equals` and not `==`?* `==` compares references; `equals` compares text.
  [DuplicateElementsExample, TrickQuestionsExample]
- *Why are strings immutable?* Safe to share between threads, usable as map keys, and allows the string pool.

**Intermediate**
- *String versus StringBuilder versus StringBuffer?* String is immutable. StringBuilder is mutable and fast.
  StringBuffer is the old synchronized version: rarely needed.
- *What is the string pool and `intern()`?* Literals are stored once and shared; `intern()` returns the pooled
  copy.

**Advanced**
- *Why is `s = s + c` in a loop slow?* Each step creates a new String: O(n²) copying. Use a StringBuilder.
- *What do text blocks change?* Multi-line strings keep their layout; common indentation is stripped. [TextBlocksAndStringsExample]

**Enterprise scenario:** test data built with string concatenation in a loop slows a suite of 10,000 cases; a
StringBuilder (or `String.join`) fixes it.

**Common mistakes:** calling methods on a possibly null string (use `"x".equals(s)` or `Objects.equals`); using
default-locale `toUpperCase()` for identifiers (use `Locale.ROOT`).

**Trade-offs:** regex is concise but slower and harder to read than simple loops for single-character checks.

---

## 3. Arrays (lesson 09, 27)

**Beginner**
- *How do you find an array's length?* `array.length` (a field, not a method).
- *What happens with index `length`?* `ArrayIndexOutOfBoundsException`.

**Intermediate**
- *What is a jagged array?* A 2D array whose rows have different lengths. [ForLoopAndJaggedArrayExample]
- *Array versus ArrayList?* Arrays have a fixed size and can hold primitives; ArrayList grows and holds objects.

**Advanced**
- *Find the missing number in 1..n.* Expected sum n(n+1)/2 minus the actual sum, in a `long`. [ArrayPrograms]
- *Why `low + (high - low) / 2` in binary search?* `(low + high) / 2` can overflow for big arrays.

**Enterprise scenario:** a data provider returns `String[][]` from Excel; returning a list of records instead
gives named fields and fewer index bugs.

**Common mistakes:** printing an array with `println(array)` (prints the reference; use `Arrays.toString`);
assuming `Arrays.asList` returns a resizable list.

---

## 4. Object-oriented programming (lessons 03 to 08, 11 to 16)

**Beginner**
- *What are the four pillars of OOP?* Encapsulation, inheritance, polymorphism, abstraction.
- *What is a constructor? Does it return anything?* It sets up a new object; it has no return type.
- *What does `this` refer to?* The current object. [CallingVariablesExample, CallingObjectsExample]

**Intermediate**
- *Overloading versus overriding?* Overloading: same name, different parameters, chosen at compile time.
  Overriding: a subclass replaces an inherited method, chosen at run time. [MethodOverloadingExample, OverridingExample]
- *Abstract class versus interface?* An abstract class can hold state and constructors; a class extends one. An
  interface has no instance state; a class implements many. Since Java 8 both can have method bodies.
- *What do the access modifiers allow?* See the table in `lesson08_accessmodifiers.bank.Account`.
- *What is `static`?* Belongs to the class, not to each object. [StaticBasicsExample]

**Advanced**
- *How do you write a thread-safe singleton?* An enum, or the holder-class idiom. [SingletonExample]
- *Composition versus inheritance?* Prefer composition: holding an object is looser than extending a class and
  avoids fragile base classes. [CompositionExample]
- *What is the diamond problem with default methods?* Two interfaces with the same default method force the
  class to override it and choose. [MultipleInheritanceExample]

**Enterprise scenario:** a test framework's `BaseTest` grows to 2,000 lines because every helper was put into
the base class. Move helpers into small classes the tests hold (page objects, API clients): composition.

**Common mistakes:** public fields; calling overridable methods from a constructor; overriding `equals` without
`hashCode`.

**Best practices and trade-offs:** make classes final and fields private unless there is a reason not to.
Records remove boilerplate but cannot extend other classes or have mutable fields.

---

## 5. Wrapper classes (lesson 17)

**Beginner**
- *What is autoboxing?* Automatic conversion between `int` and `Integer`.

**Intermediate**
- *Why is `Integer 127 == 127` true but `128 == 128` false?* Values from -128 to 127 are cached. Always use
  `equals`. [WrapperClassesExample, TrickQuestionsExample]

**Advanced**
- *Where can unboxing throw?* Unboxing `null` throws a NullPointerException, for example `int x = map.get(key)`.

**Common mistakes:** `new Integer(5)` (deprecated for removal); `list.remove(1)` on a `List<Integer>` removes
index 1, not the value 1.

---

## 6. Exceptions (lesson 18)

**Beginner**
- *Checked versus unchecked?* Checked exceptions (IOException) must be caught or declared; unchecked
  (RuntimeException and subclasses) need not be.
- *Does `finally` always run?* Yes, unless the JVM exits or the thread is killed.

**Intermediate**
- *What is try-with-resources?* Resources declared in `try (...)` are closed automatically, in reverse order.
  [TryWithResourcesExample]
- *Can one catch handle several exceptions?* Yes: `catch (A | B e)`. [MultiCatchExample]

**Advanced**
- *What happens if `finally` returns a value?* It replaces the try's return and swallows exceptions: never do
  it. [TrickQuestionsExample]
- *How should a custom exception look?* Extend Exception or RuntimeException, pass message and cause to
  `super`. [UserDefinedExceptionExample]

**Enterprise scenario:** a test helper catches `Exception` and prints it, so failing tests pass. Let the
exception propagate, or rethrow it wrapped with context.

**Common mistakes:** empty catch blocks; catching `Exception` too early; losing the cause when wrapping.

**Trade-offs:** checked exceptions document failure but clutter lambdas and streams; many modern libraries use
unchecked exceptions.

---

## 7. Files and input (lessons 19, 20)

**Beginner**
- *How do you read a whole file?* `Files.readString(path)` for small files, `Files.newBufferedReader` for big ones.

**Intermediate**
- *Why give a charset?* The default differs between machines; UTF-8 everywhere avoids broken characters.
- *Why does `nextLine()` after `nextInt()` return an empty string?* `nextInt` leaves the line break behind.
  [ScannerInputExample]

**Advanced**
- *Why read config from the classpath?* It works the same from the IDE, Maven and a packaged jar. [ReadPropertiesExample]

**Enterprise scenario:** a password committed in a properties file is found by a secret scanner. Remove it, rotate
it, and read secrets from environment variables or a vault.

**Common mistakes:** not closing streams; paths that only exist on one machine (`D:\...`); closing `System.in`.

---

## 8. Collections and generics (lesson 21)

**Beginner**
- *List versus Set versus Map?* List keeps order and duplicates; Set has no duplicates; Map holds key-value pairs.
- *ArrayList versus LinkedList?* ArrayList: fast index access, use it by default. LinkedList: fast insert and
  remove at the ends.

**Intermediate**
- *HashMap versus LinkedHashMap versus TreeMap?* No order, insertion order, sorted keys. [MapInterfaceExample]
- *Comparable versus Comparator?* Comparable is the class's own natural order; Comparator is any order defined
  outside. [ComparableInterfaceExample, ComparatorInterfaceExample]
- *What are generics for?* Type safety at compile time. [GenericsExample]

**Advanced**
- *How does HashMap work?* Keys are hashed into buckets; collisions are chained and turn into trees when a
  bucket gets large. Keys need consistent `equals` and `hashCode`.
- *Why must `compare` return 0 for equal values?* Sorting relies on the contract; breaking it can throw
  "Comparison method violates its general contract".
- *What is `ConcurrentModificationException`?* Changing a collection while iterating it, except through the
  iterator. [IteratorInterfaceExample]
- *What does PECS mean?* Producer `extends`, consumer `super`, for wildcards.

**Enterprise scenario:** a shared `HashMap` cache updated by parallel tests loses entries. Use
`ConcurrentHashMap` and `merge`/`computeIfAbsent`.

**Common mistakes:** mutable map keys; `a - b` comparators (overflow); returning internal lists (use `List.copyOf`).

---

## 9. Threads and concurrency (lessons 22, 23)

**Beginner**
- *Two ways to create a thread?* Extend Thread or pass a Runnable; prefer Runnable. [RunnableExample]
- *`start()` versus `run()`?* `start` creates a new thread; `run` executes on the current one.

**Intermediate**
- *What is a race condition?* Threads interleave read-modify-write steps and lose updates. [SynchronizedExample]
- *`synchronized` versus `AtomicInteger`?* A lock versus a lock-free single-variable operation. [ThreadSafetyExample]
- *Why wait in a while loop?* Spurious wake-ups and changed conditions. [WaitNotifyExample]

**Advanced**
- *What are virtual threads?* Lightweight threads managed by the JVM (Java 21,
  [JEP 444](https://openjdk.org/jeps/444)), ideal for blocking I/O tasks. [VirtualThreadsExample]
- *What is a deadlock and how do you avoid it?* Threads wait on each other's locks; take locks in a fixed order
  or use timeouts.
- *What does `volatile` guarantee?* Visibility of the latest write across threads, not atomicity.

**Enterprise scenario:** parallel UI tests share one WebDriver and fail randomly. Give each thread its own driver
(ThreadLocal or one per test) and make shared helpers stateless.

**Common mistakes:** swallowing `InterruptedException`; relying on thread priorities; `Thread.sleep` to "fix"
timing problems.

---

## 10. Modern Java (lesson 23)

**Beginner**
- *What is a record?* A concise immutable data class with generated equals, hashCode, toString and accessors.
  [RecordsExample, [JEP 395](https://openjdk.org/jeps/395)]

**Intermediate**
- *What are sealed classes for?* Listing every allowed subtype so switches can be exhaustive.
  [SealedAndPatternMatchingExample, [JEP 409](https://openjdk.org/jeps/409)]
- *When should you use Optional?* For return values that may be absent; not for fields or parameters. [OptionalExample]
- *Intermediate versus terminal stream operations?* Intermediate ones are lazy; nothing runs until a terminal
  one. [StreamsExample]

**Advanced**
- *What do record patterns add?* Deconstructing a record inside `instanceof` or `switch`
  ([JEP 440](https://openjdk.org/jeps/440), [JEP 441](https://openjdk.org/jeps/441)).
- *Why java.time over Date?* Immutable, thread-safe, clear types for dates, times, zones and durations. [DateTimeExample]
- *What are sequenced collections?* A shared first/last/reversed API (Java 21). [SequencedCollectionsExample]

**Trade-offs:** streams read well for filter-map-group but can be slower and harder to debug than loops for simple
work; parallel streams rarely help in tests.

---

## 11. Logging, Excel and JDBC (lessons 24 to 26)

**Beginner**
- *Why log instead of `System.out.println`?* Levels, timestamps, files, and switching detail on and off without
  code changes.

**Intermediate**
- *Why not Log4j 1.x?* End of life since 2015 with known vulnerabilities; Log4j 2.x up to 2.16 had Log4Shell
  ([CVE-2021-44228](https://nvd.nist.gov/vuln/detail/CVE-2021-44228)). Keep Log4j current.
  [Log4j 2](https://logging.apache.org/log4j/2.x/)
- *Statement versus PreparedStatement?* PreparedStatement binds parameters, preventing SQL injection and allowing
  reuse. [JdbcExample]

**Advanced**
- *Why use an in-memory database in tests?* Fast, isolated and needs no server; check important queries against
  the real database too. [H2](https://www.h2database.com/)
- *How do you read Excel cells safely?* `DataFormatter` shows values as Excel would; handle missing rows and
  cells. [ExcelReaderExample, [Apache POI](https://poi.apache.org/)]

**Enterprise scenario:** test data in Excel drifts from the database. Generate data in code (builders, records)
or keep one source of truth with version control.

---

## 12. Coding problems and complexity (lesson 27)

- *How do you check for a prime efficiently?* Trial division up to √n; the sieve for all primes up to n.
- *First non-repeated character?* Count with a LinkedHashMap, then take the first count of 1: O(n).
- *Anagram check: sorting versus counting?* Sorting is O(n log n); a 26-letter count array is O(n).
- *Reverse a number without overflow?* `Math.multiplyExact` throws instead of wrapping. [NumberPrograms]
- *Second largest in one pass?* Track the largest and second largest, skipping equal values. [ArrayPrograms]

Practise explaining time and space complexity for every answer: interviewers care about the reasoning as much as
the code.

## 13. Design: SOLID, patterns and low-level design (lessons 30 to 32)

- **B: What does SOLID stand for?** Single responsibility, Open/closed, Liskov substitution, Interface segregation, Dependency inversion. [`lesson30_solid`]
- **I: Why is a Square that extends Rectangle a problem?** It breaks a promise of the parent: setting the width then the height no longer gives width times height. [`LiskovSubstitutionExample`]
- **I: Where does dependency injection help tests?** A class that receives its collaborators (a `WebDriver`, a `Notifier`) can get a fake in a unit test. [`DependencyInversionExample`]
- **I: Which patterns does a Selenium framework use?** Factory (browser), Page Object, Builder (test data), Strategy (login, data source), Observer (listeners), Decorator (event-firing driver), Template Method (base test). [`lesson31_designpatterns`]
- **I: Builder or a constructor with ten arguments?** Builder: readable, defaults for what the test does not care about, one check in `build()`. [`BuilderPatternExample`]
- **A: Design a parking lot.** Requirements first, then entities (`VehicleType`, `Spot`, `Ticket`, `ParkingLot`), a fee strategy, then the use cases to test: smallest spot first, bigger spot when full, full lot, fee rounding, ticket reuse. [`ParkingLotExample`, `LowLevelDesignTest`]
- **A: When do you use the State pattern?** When behaviour depends on a mode and the `if (state == ...)` checks spread through every method, as in a vending machine. [`VendingMachineExample`]
- **A: Design an LRU cache with O(1) operations.** A hash map plus a doubly linked list; in Java, `LinkedHashMap` in access order with `removeEldestEntry`. [`LruCacheExample`]
- **A: Design a rate limiter, and make it testable.** A token bucket with an injected clock, so tests move time instead of sleeping. [`RateLimiterExample`]
- **A: How do you test a system you are asked to design?** See [system-design-notes.md](system-design-notes.md): every block has a promise and a test for it.

## 14. Algorithms and data structures (lesson 33)

- **B: What does O(n log n) mean?** The work grows a little faster than the input: ten times more data takes about 13 times the steps. Merge sort and Java's object sort are O(n log n). [`BigONotesExample`]
- **B: When can you use binary search?** Only on sorted data; it halves the range each step, O(log n). Compute the middle as `low + (high - low) / 2`. [`SearchingExample`]
- **I: Find two numbers that add up to a target.** Sorted: two pointers, O(n). Unsorted: one pass with a map of values seen, O(n). Not a nested loop, O(n^2). [`ArrayTechniquesExample`]
- **I: Best total of k consecutive days?** A sliding window: add the new day, drop the oldest, O(n). [`ArrayTechniquesExample`]
- **I: First non-repeating character?** Count with a `LinkedHashMap` in one pass, then take the first count of 1. [`ArrayTechniquesExample`]
- **I: Merge sort or quick sort?** Merge sort: always O(n log n), stable, extra memory. Quick sort: in place, O(n log n) on average, O(n^2) with a bad pivot. [`SortingExample`]
- **I: Why is plain recursive Fibonacci slow?** It recomputes the same values: O(2^n). Memoisation stores each answer once: O(n). [`RecursionExample`]
- **A: Reverse a linked list; find its middle.** Three pointers (previous, current, next); a slow and a fast pointer for the middle. [`DataStructuresExample`]
- **A: Build a queue from two stacks.** Push into one; pop from the other, refilling it only when empty: O(1) on average. [`DataStructuresExample`]
- **A: Are the brackets balanced?** Push openers on a stack; each closer must match the top; the stack must end empty. [`DataStructuresExample`]
- **A: Shortest path in a page flow, and cycles in service dependencies.** Breadth-first search for the fewest hops; depth-first search with an "on the current path" set for cycles. [`GraphExample`]
- **A: Which edge cases do you test for an algorithm?** Empty input, one element, the first and last element, duplicates, negatives, a missing value below, above and between, and a big input for speed. [`AlgorithmsTest`]

## 15. HTTP and JSON (lesson 37)

- **B: What does an `ObjectMapper` do?** It turns JSON text into Java objects and back. Create one and share it. [`JsonExample`]
- **I: Does `HttpClient` throw an exception for a 404 or 500?** No. Those are answers, so check `statusCode()`. It throws when no answer comes: no connection, or a timeout. [`HttpClientExample`]
- **I: Connect timeout or request timeout?** The first limits the time to connect, the second the time until the answer. Set both: without them a test can hang. [`HttpClientExample`]
- **I: Why a `TypeReference` for a list?** At run time Java has forgotten the `<Product>` in `List<Product>`, so Jackson would build maps instead of products. [`JsonExample`]
- **A: Should a test accept unknown JSON fields?** In a contract check, no: a new field is a change you want to see. In a client that must keep working when the API grows, yes. [`HttpJsonTest`]
