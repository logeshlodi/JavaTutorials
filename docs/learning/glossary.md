# Glossary

Every word the chapters use that a beginner may not know, in plain English. Cricket comparisons
where they help.

| Word | What it means |
| --- | --- |
| **Abstract class** | A half-finished class: you cannot use `new` on it, and each subclass must write its abstract methods. |
| **Access modifier** | `private`, `protected`, `public` or none: who may use a field or method. |
| **Apache POI** | A library that reads and writes Excel files. Lesson 25. |
| **API** | A way for one program to ask another for something, often over HTTP. |
| **Argument, parameter** | A parameter is the name in the method (`int runs`); the argument is the value you pass in (`64`). |
| **Array** | A fixed number of values of one type, numbered from 0: `int[] overRuns = new int[6];`. |
| **Arrange, act, assert** | The three parts of a test: set things up, run the code, check the answer. |
| **Assertion** | The line that checks an answer, such as `assertThat(score).isEqualTo("Chennai Chargers 34/2 (3.0 ov)")`. If it is wrong, the test fails. |
| **AssertJ** | The library that gives the `assertThat(...)` checks used in the tests here. |
| **Atomic** | Done in one step that another thread cannot split, such as `AtomicInteger.incrementAndGet()`. |
| **`BigDecimal`** | A number type for exact decimals and rounding. The strike rate uses it. |
| **Big-O** | How the work grows when the input grows: O(1), O(log n), O(n), O(n log n), O(n squared). |
| **`boolean`** | A type with two values, `true` and `false`. |
| **Build tool** | A program that downloads libraries, compiles and runs tests. Here it is Maven. |
| **Bytecode** | What the compiler makes from your code: `.class` files that the JVM runs. |
| **Cast** | Turning a value into another type, such as `(int) 9.87`, which gives 9. |
| **Checked exception** | An exception the compiler makes you catch or declare, such as `IOException`. |
| **CI (continuous integration)** | A server that builds and tests the code on every change. Here it is GitHub Actions. |
| **Class** | A blueprint: what something knows (fields) and does (methods). Like a blank team sheet. |
| **Classpath** | The folders and libraries Java searches for classes and files, such as `src/main/resources`. |
| **Collection** | An object that holds many objects: `List`, `Set`, `Map`, `Queue`. |
| **Compact constructor** | A record's constructor written without the parameter list, used to check the values. `Ball` has one. |
| **Comparator** | An object that says which of two items comes first, used to sort. |
| **Compiler (`javac`)** | The program that checks your code and turns it into bytecode. Like the match referee checking the team sheets. |
| **Composition** | Building an object out of other objects it holds in fields: an innings has balls. |
| **Condition** | A question with a true or false answer, such as `runs >= 50`. |
| **Constructor** | The code that runs on `new` and sets up a new object. |
| **CSV file** | A plain text table: one row per line, values separated by commas. |
| **Data-driven test** | One test method that runs once per row of data, like a bowling machine working through a list of deliveries. |
| **Deadlock** | Two threads each waiting for a lock the other holds, so neither ever moves. |
| **Design pattern** | A named, well-known way to solve a common design problem, such as Factory or Strategy. |
| **`double`** | A type for numbers with a decimal point. Fast, but not exact for money or strike rates. |
| **Edge case** | An input at the limit: empty, one item, the largest value, 0 off 0 balls. |
| **Encapsulation** | Keeping fields private and changing them only through methods that check the rules. |
| **Enum** | A type with a fixed list of values, such as `Dismissal`: `BOWLED`, `CAUGHT`, `LBW`, `STUMPED`, `RUN_OUT`. |
| **Exception** | Java's way of saying "this went wrong". It stops normal work until something catches it. |
| **Field** | A variable that belongs to an object or a class. |
| **Generics** | The `<Ball>` in `List<Ball>`: it says what type a collection holds, so the compiler can check it. |
| **H2** | A small database that runs inside the Java program, in memory. Lesson 26. |
| **HTTP** | How programs talk to web servers: a request (GET, POST) and a response with a status code. |
| **IDE** | A program for writing code, such as IntelliJ IDEA, Eclipse or VS Code. |
| **Immutable** | Cannot be changed after it is made. `List.of(...)` and `String` are immutable. |
| **Inheritance** | Making a new class from an existing one with `extends`: it gets the parent's fields and methods. |
| **`int`, `long`** | Types for whole numbers. `int` goes up to about 2.1 billion; `long` much further. |
| **Interface** | A promise of what a class can do, without saying how. A class can implement many. |
| **JDBC** | Java's standard way to talk to a database with SQL. |
| **JDK** | Java Development Kit: the compiler, the JVM and the tools. You need it to build this repository. |
| **JSON** | A text format for data, used by most APIs: `{"runs": 34, "wickets": 2}`. |
| **JUnit** | The test framework here: it finds methods marked `@Test`, runs them and writes the report. |
| **JVM** | Java Virtual Machine: the program that runs bytecode on any operating system. |
| **Lambda** | A short way to write a method as a value: `ball -> ball.runs() == 4`. |
| **Library** | Code someone else wrote that your program uses, such as Jackson or Log4j. |
| **Logging** | Writing messages about what a program does, with levels such as `INFO` and `ERROR`. |
| **Loop** | Lines that repeat: `for`, `while`, `do-while`. An over is a loop of six legal balls. |
| **Low-level design** | Designing the classes of a small system, such as a parking lot, and how to test it. |
| **`main` method** | `public static void main(String[] args)`: where a Java program starts. Like the toss. |
| **Map** | A collection that looks up a value by a key: the batter's name gives the runs. |
| **Maven, Maven Wrapper** | The build tool, and `./mvnw`, the script that downloads the right Maven for you. |
| **Memoisation** | Remembering answers already worked out, so a recursive method does not repeat work. |
| **Method** | A named set of steps you can use again, like a bowler's run-up. |
| **Object** | One thing made from a class with `new`. Like one filled-in line of the team sheet. |
| **`Optional`** | A box that holds a value or nothing, used instead of `null`. |
| **Overflow** | A number going past the largest value its type can hold and wrapping round to a negative one. |
| **Overloading** | Several methods with the same name and different parameters. |
| **Overriding** | A subclass writing its own version of a parent's method. |
| **Parameterized test** | A test method that runs once for each row of a table (`@CsvSource`, `@CsvFileSource`). |
| **`pom.xml`** | Maven's file: the project's libraries, their versions and the build settings. |
| **`PreparedStatement`** | SQL with `?` placeholders for the values, which stops SQL injection. |
| **Primitive type** | One of Java's eight simple types: `int`, `long`, `double`, `boolean`, `char`, `byte`, `short`, `float`. |
| **Race condition** | Two threads changing the same value at the same time so that one change is lost. |
| **Record** | A class made only to carry data, written in one line. `Ball` and `Player` are records. |
| **Recursion** | A method that calls itself, with a base case that stops it. |
| **Regression** | Something that used to work and is now broken. Tests that run on every change catch them. |
| **Return value** | The answer a method gives back with `return`. |
| **Sealed type** | An interface or class that lists every class allowed to extend it. |
| **Singleton** | A class with exactly one object. |
| **SOLID** | Five design principles: single responsibility, open-closed, Liskov substitution, interface segregation, dependency inversion. |
| **SQL injection** | An attack where text typed by a user changes a database query. `PreparedStatement` stops it. |
| **`static`** | Belongs to the class, not to any one object: one copy shared by all. |
| **Stream** | A chain of steps over a collection: `filter`, `map`, `sorted`, then `toList()` or `count()`. |
| **Strike rate** | In cricket, runs scored per 100 balls faced, to one decimal. The worked example tests it. |
| **String** | Text, such as `"Rohan Iyer"`. It never changes; its methods give new strings. |
| **Surefire** | The Maven plugin that runs the tests and writes reports to `target/surefire-reports`. |
| **`switch`** | Picks one case from a list of values. The arrow form (`case X ->`) gives back a value. |
| **Test case** | One check written down: what to do, and what should happen. |
| **Test data** | The values a test uses, such as the balls in `cricket-balls.csv`. Never real passwords. |
| **Thread** | One line of work inside a program. Several can run at the same time. |
| **Thread pool** | A few threads reused for many tasks, like a squad of bowlers sharing the overs. |
| **Try-with-resources** | `try (var reader = ...) { }`: closes the file or connection for you, even when an exception happens. |
| **Type** | What kind of value a variable holds: a number, text, true or false. |
| **Unchecked exception** | An exception the compiler does not make you catch: a subclass of `RuntimeException`, such as `InvalidBallException`. |
| **Variable** | A named box that holds one value, like one slot on the scoreboard. |
| **Virtual thread** | A very light thread (Java 21 and later). Thousands can run for work that mostly waits. |
| **Wrapper class** | The object form of a primitive: `Integer` for `int`, `Double` for `double`. |
