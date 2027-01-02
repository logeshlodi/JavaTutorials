# Worked example: a cricket scorecard

Your first real Java program and its tests, one step at a time, on something you already know how
to read: a cricket scorecard. About 45 minutes. The teams and players are made up.

- **Test data:** [`src/main/resources/data/cricket-balls.csv`](../../src/main/resources/data/cricket-balls.csv)
  (the balls) and [`src/test/resources/data/cricket-batting-card.csv`](../../src/test/resources/data/cricket-batting-card.csv)
  (the batting card they should give)
- **Code:** [`lesson00_cricket`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket)
- **Tests:** [`ScorecardTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson00_cricket/ScorecardTest.java)
  and [`BallRulesTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson00_cricket/BallRulesTest.java)
- **Run the program:** `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.ScorecardExample`
- **Run the tests:** `./mvnw test -Dtest='io.github.logeshlodi.javacore.lesson00_cricket.**'`

## The match

Chennai Chargers are chasing 251 in 50 overs against Mumbai Mavericks. Arjun Mehta and Dev Sharma
open the batting, then come Nikhil Joshi, Rohan Iyer and Kabir Nair. Imran Khan and Suresh Desai
bowl the first three overs. The CSV file holds those 19 balls (18 legal balls and one wide), one
line per ball. The program reads them and prints the scorecard.

```mermaid
flowchart LR
  CSV[cricket-balls.csv<br/>one line per ball] --> R[BallCsvReader<br/>reads each line]
  R --> B[Ball records<br/>rules checked]
  B --> I[Innings<br/>strike, overs, wickets]
  I --> S[Scorecard<br/>streams]
  S --> P[ScorecardExample<br/>prints it]
  S --> T[ScorecardTest<br/>checks it]
```

## Step 0: work it out by hand first

Before writing any code, score the first over on paper. Arjun Mehta is on strike and Imran Khan
bowls:

| Ball | What happened | Score | On strike next |
| --- | --- | --- | --- |
| 1 | Dot ball to Arjun Mehta | 0/0 (0.1 ov) | Arjun Mehta |
| 2 | FOUR | 4/0 (0.2 ov) | Arjun Mehta |
| 3 | Single: the batters cross | 5/0 (0.3 ov) | Dev Sharma |
| Extra | Wide: 1 run, not a ball of the over | 6/0 (0.3 ov) | Dev Sharma |
| 4 | Dot ball | 6/0 (0.4 ov) | Dev Sharma |
| 5 | Two runs: they cross twice, so no change | 8/0 (0.5 ov) | Dev Sharma |
| 6 | Single, then the over ends: two swaps | 9/0 (1.0 ov) | Dev Sharma |

This table is a set of **test cases**: what happens, and what should follow. Finish the other two
overs the same way and you get what the program prints: `Chennai Chargers 34/2 (3.0 ov)`,
`Need 217 runs from 282 balls`. The rest of this page turns the table into code.

## Step 1: one ball is a record

A ball never changes once it is bowled, so it is plain data. A **record** is a class made only to
carry data: one line gives it a constructor, a method for each value, and `equals`, `hashCode` and
`toString`.

[`Ball.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/Ball.java):

```java
public record Ball(int over, String bowler, String batter, int runs, boolean wide, Dismissal dismissal) {

    public Ball {
        if (runs < 0 || runs > MAX_RUNS_OFF_THE_BAT) {
            throw new InvalidBallException("runs must be 0 to 6, was " + runs);
        }
        ...
    }
}
```

The block `public Ball { ... }` is the **compact constructor**. It runs before the ball exists, so a
ball with 7 runs off the bat can never be made. The package also has
[`Player`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/Player.java), a record
for one cricketer, and [`Squads`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/Squads.java)
holds both teams in `List.of(...)`, a list nobody can change by mistake.

## Step 2: a fixed list of answers is an enum

A batter can be out bowled, caught, lbw, stumped or run out, and nothing else. A `String` could
hold a typing mistake such as `"cuaght"`. An **enum** can only hold one of its values.

[`Dismissal.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/Dismissal.java):

```java
public enum Dismissal {
    BOWLED, CAUGHT, LBW, STUMPED, RUN_OUT;

    public boolean creditedToBowler() {
        return this != RUN_OUT;
    }
}
```

Each value can answer questions about itself. A run out is the fielders' work, so it does not go in
the bowler's figures.

## Step 3: read the balls from a file

The balls are in a CSV file, a plain text table with commas between the values:

```csv
over,bowler,batter,runs,extra,wicket
1,Imran Khan,Arjun Mehta,4,,
1,Imran Khan,Dev Sharma,0,wide,
2,Suresh Desai,Dev Sharma,0,,caught
```

[`BallCsvReader.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/BallCsvReader.java)
opens the file with **try-with-resources**, so the file is closed even when a line is bad:

```java
try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
    return parse(reader.lines().toList());
}
```

A bad line throws an `InvalidBallException` that names the line, such as
`line 3: runs must be a whole number, was 'seven'`. Lines starting with `#` are notes for people and
are skipped.

## Step 4: keep the rules in one class

[`Innings.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/Innings.java)
holds the state of the match: who is on strike, how many legal balls, how many wickets. Its fields
are `private`, and the only way to change them is `bowl(Ball)`, which checks the ball first. This is
**encapsulation**: the class protects its own rules.

```java
if (ball.isWicket()) {
    wickets++;
    striker = nextBatter < battingOrder.size() ? battingOrder.get(nextBatter++).name() : null;
} else if (ball.runs() % 2 == 1) {
    swapEnds();
}
if (ball.isLegal() && legalBalls % BALLS_PER_OVER == 0) {
    swapEnds();
```

`runs % 2 == 1` is true for 1 and 3 runs: the batters crossed, so they swap ends. At the end of
every over they swap again, because the next over comes from the other end. `bowl` also refuses a
seventh ball in an over, a ball to the batter who is not on strike, and a bowler bowling two overs
in a row.

## Step 5: the scorecard comes from streams

Nothing on the scorecard is stored twice. Everything is worked out from the list of balls, so it
can never disagree with them. A **stream** takes a list and passes it through steps: keep some,
change each, sort, count.

```java
public List<BatterScore> topScorers(int howMany) {
    return battingCard().stream()
            .sorted(Comparator.comparingInt(BatterScore::runs).reversed()
                    .thenComparingInt(BatterScore::balls))
            .limit(howMany)
            .toList();
}
```

Read it like a sentence: take the batting card, sort by runs from high to low (fewer balls first on
equal runs), keep the first few, make a list. `bowlingFigures()` uses `Collectors.groupingBy` to put
each bowler's balls together.

## Step 6: exact decimals for the strike rate

A strike rate is runs for every 100 balls, to one decimal: 64 off 58 is `64 x 100 / 58 = 110.3`.
A `double` can print `110.34482758620689` and rounds some halves the wrong way.
[`StrikeRate.java`](../../src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/StrikeRate.java)
uses `BigDecimal`, which rounds exactly as a scorer does:

```java
if (balls == 0) {
    return BigDecimal.ZERO.setScale(1);
}
return BigDecimal.valueOf(runs * 100L).divide(BigDecimal.valueOf(balls), 1, RoundingMode.HALF_UP);
```

A batter who has not faced a ball gets `0.0`, not a crash.

## Step 7: test it

[`ScorecardTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson00_cricket/ScorecardTest.java)
reads the real CSV file and checks the scorecard. The expected batting card is written by hand in a
second CSV file, and one test method runs once per row. This is **data-driven testing**:

```java
@ParameterizedTest(name = "{0}: {1} off {2}, SR {5}, {6}")
@CsvFileSource(resources = "/data/cricket-batting-card.csv", numLinesToSkip = 1)
void battingCard(String batter, int runs, int balls, int fours, int sixes, String strikeRate, String howOut) {
```

[`BallRulesTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson00_cricket/BallRulesTest.java)
tries to break each rule and checks that the right exception comes back, with the right message:

```java
assertThatThrownBy(() -> innings.bowl(seventh))
        .isInstanceOf(InvalidBallException.class)
        .hasMessage("over 1 already has 6 balls: a seventh ball is not allowed");
```

Run them all: `./mvnw test -Dtest='io.github.logeshlodi.javacore.lesson00_cricket.**'`. The two
classes have 20 test methods, and the parameterized ones run once per row, 31 runs in all.

## Break it on purpose

Each change below should make one test fail. Make it, run the tests, read the failure, then put it
back.

1. In `src/test/resources/data/cricket-batting-card.csv`, change Arjun Mehta's runs from 15 to 16.
   The batting card row for Arjun Mehta fails, and the message shows both lines side by side.
2. In `Ball.java`, change `MAX_RUNS_OFF_THE_BAT = 6` to `7`. The "7 runs" case of `runsOutOfRange`
   fails: a ball with seven runs off the bat is now allowed.
3. In `StrikeRate.java`, delete the three lines of `if (balls == 0) { ... }`. The "0 off 0 balls"
   case of `strikeRate` fails with an `ArithmeticException`: you cannot divide by zero.

## What you used, and where it is taught

| Step | Idea | Chapter |
| --- | --- | --- |
| 0 | Test cases worked out by hand | [Chapter 0](00-start-from-zero.md) |
| 1 | Records, `List.of`, constructors that check their values | [Chapter 2](02-objects-and-classes.md), [Chapter 3](03-standard-library.md) |
| 2 | Enums, `switch` | [Chapter 1](01-language-basics.md), [Chapter 3](03-standard-library.md) |
| 3 | Reading a file, try-with-resources, custom exceptions | [Chapter 3](03-standard-library.md) |
| 4 | Encapsulation, `private` fields, `%` | [Chapter 1](01-language-basics.md), [Chapter 2](02-objects-and-classes.md) |
| 5 | Streams, `Comparator`, maps | [Chapter 3](03-standard-library.md) |
| 6 | `BigDecimal` and rounding | [Chapter 1](01-language-basics.md) |
| 7 | JUnit, parameterized tests, AssertJ | [Chapter 0](00-start-from-zero.md), [Chapter 5](05-interview-programs.md) |
