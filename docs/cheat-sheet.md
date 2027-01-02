# Java core cheat sheet

One page of the commands and code this repository uses. On Windows use `mvnw.cmd` instead of `./mvnw`.
New words are in the [glossary](learning/glossary.md).

## Commands

```bash
java -version                                   # must print 25 or newer
./mvnw verify                                   # everything: compile, run every lesson, every test
./mvnw test                                     # the tests only
./mvnw test -Dtest=InterviewProgramsTest        # one test class
./mvnw test -Dtest='InterviewProgramsTest$Numbers#primes'   # one method in a nested class
./mvnw test -Dtest='io.github.logeshlodi.javacore.lesson00_cricket.**'   # one lesson's tests
./mvnw test -Dtest='DesignLessonsTest,LowLevelDesignTest'                 # several classes
./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.ScorecardExample   # run one lesson
java src/main/java/io/github/logeshlodi/javacore/lesson01_basics/HelloWorldExample.java   # one file, no build
```

## Variables, types and operators

```java
int runs = 64;  long total = 3_000_000_000L;  double rate = 110.3;  boolean notOut = true;
char grade = 'A';  String batter = "Rohan Iyer";  var balls = 58;   // var: the compiler works out int
final int BALLS_PER_OVER = 6;                    // a constant
int whole = 15 / 4;            // 3: int / int drops the decimal
double exact = 15 * 1.0 / 4;   // 3.75
boolean odd = runs % 2 == 1;   // the strike-rotation rule
int narrowed = (int) 9.87;     // 9
Math.addExact(a, b);           // throws on overflow instead of wrapping round
```

## Choosing and repeating

```java
if (runs >= 100) { ... } else if (runs >= 50) { ... } else { ... }
String who = switch (dismissal) {
    case RUN_OUT -> "fielders";
    case BOWLED, CAUGHT, LBW, STUMPED -> "bowler";
};
String label = runs >= 50 ? "fifty" : "not yet";
for (int ball = 1; ball <= 6; ball++) { ... }
for (Ball ball : balls) { ... }                  // every item
while (legalBalls < 6) { ... }
break;  continue;
```

## Arrays and strings

```java
int[] overRuns = {0, 4, 1, 0, 2, 1};   overRuns.length;   overRuns[0];
int[][] grid = new int[3][];           // rows can have different lengths
Arrays.sort(overRuns);  Arrays.toString(overRuns);
text.length(); text.strip(); text.split(","); text.contains("FOUR"); text.toUpperCase();
a.equals(b);                           // never a == b for text
String.join(", ", names);  "%s %d".formatted(batter, runs);
```

## Classes, records and enums

```java
public class Innings {
    private int wickets;                                   // private field
    public Innings(String team) { this.team = team; }      // constructor
    public int wickets() { return wickets; }               // method
}
public record Player(String name, String team) {
    public Player { if (name.isBlank()) throw new IllegalArgumentException("A player needs a name"); }
}
public enum Dismissal { BOWLED, CAUGHT, LBW, STUMPED, RUN_OUT }
class SpinBowler extends Bowler { @Override String bowl() { ... } }
interface Notifier { void send(String message); }
Notifier log = message -> System.out.println(message);   // a lambda
```

## Exceptions and files

```java
try { ... } catch (IOException e) { throw new UncheckedIOException("Cannot read " + file, e); }
try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) { ... }
List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
Files.writeString(path, text, StandardCharsets.UTF_8);
public class InvalidBallException extends RuntimeException { ... }   // unchecked
```

## Collections and streams

```java
List<Player> squad = List.of(...);             // cannot be changed
List<Ball> balls = new ArrayList<>();  balls.add(ball);
Set<String> batted = new HashSet<>();
Map<String, Integer> runsByBatter = new LinkedHashMap<>();   // keeps insertion order
runsByBatter.merge("Rohan Iyer", 4, Integer::sum);
balls.stream().filter(b -> b.runs() == 4).count();
balls.stream().mapToInt(Ball::teamRuns).sum();
balls.stream().collect(Collectors.groupingBy(Ball::bowler));
card.stream().sorted(Comparator.comparingInt(BatterScore::runs).reversed()).limit(3).toList();
optional.orElse("not out");
```

## Threads, logging, data and HTTP

```java
Thread t = new Thread(() -> work());  t.start();  t.join();
AtomicInteger count = new AtomicInteger();  count.incrementAndGet();
try (var pool = Executors.newVirtualThreadPerTaskExecutor()) { pool.submit(() -> work()); }
Logger log = LogManager.getLogger(MyClass.class);  log.info("Over {} done", over);
try (PreparedStatement s = connection.prepareStatement("select * from players where name = ?")) { ... }
HttpResponse<String> r = client.send(request, HttpResponse.BodyHandlers.ofString());  r.statusCode();
Product p = new ObjectMapper().readValue(json, Product.class);
```

## JUnit and AssertJ

```java
@Test @DisplayName("the total is 34 for 2 after 3 overs")
@BeforeEach void readTheBalls() { ... }
@ParameterizedTest @CsvSource({"64, 58, 110.3", "0, 0, 0.0"})
@ParameterizedTest @CsvFileSource(resources = "/data/cricket-batting-card.csv", numLinesToSkip = 1)
@Nested class Numbers { ... }
assertThat(innings.score()).isEqualTo("Chennai Chargers 34/2 (3.0 ov)");
assertThat(squad).hasSize(5).contains(player);
assertThat(card).extracting(BatterScore::name).containsExactly("Arjun Mehta", "Dev Sharma");
assertThatThrownBy(() -> innings.bowl(ball)).isInstanceOf(InvalidBallException.class).hasMessageContaining("all out");
```

## Where things are

| Looking for | Path |
| --- | --- |
| Lessons | `src/main/java/io/github/logeshlodi/javacore/lessonNN_topic/` |
| The worked example | `src/main/java/io/github/logeshlodi/javacore/lesson00_cricket/` |
| Test data and settings | `src/main/resources/data/`, `src/main/resources/config/app.properties` |
| Tests | `src/test/java/io/github/logeshlodi/javacore/` |
| Reports | `target/surefire-reports/` |
| Files and logs the lessons write | `target/lesson-output/`, `target/logs/` |
