package io.github.logeshlodi.javacore.lesson00_cricket;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Lesson 0.2: the worked example. Reads the first three overs of Chennai Chargers' chase from
 * {@code src/main/resources/data/cricket-balls.csv} and prints the scorecard.
 *
 * <p>It uses most of core Java in one small program: records ({@link Ball}, {@link Player}), an enum
 * ({@link Dismissal}), a class that protects its rules ({@link Innings}), lists and maps, streams, reading a file,
 * and a custom exception ({@link InvalidBallException}).
 *
 * <p>Run it: {@code ./mvnw -q compile exec:java
 * -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.ScorecardExample}
 */
public class ScorecardExample {

    public static final String BALLS_FILE = "data/cricket-balls.csv";
    public static final int TARGET = 251;
    public static final int MAX_OVERS = 50;

    public static void main(String[] args) {
        List<Ball> balls = BallCsvReader.readResource(BALLS_FILE);
        Innings innings = Innings.of(Squads.CHENNAI, Squads.CHENNAI_CHARGERS, balls);

        System.out.println(Squads.CHENNAI + " v " + Squads.MUMBAI + ", chasing " + TARGET + " in " + MAX_OVERS + " overs");
        System.out.println(innings.score());
        System.out.println(innings.equation(TARGET, MAX_OVERS));
        System.out.println("On strike: " + innings.striker() + ", at the other end: " + innings.nonStriker());
        System.out.println();

        System.out.printf("%-14s %3s %3s %3s %3s %6s  %s%n", "Batter", "R", "B", "4s", "6s", "SR", "How out");
        for (BatterScore line : innings.battingCard()) {
            System.out.printf("%-14s %3d %3d %3d %3d %6s  %s%n", line.name(), line.runs(), line.balls(),
                    line.fours(), line.sixes(), line.strikeRate(), line.howOut());
        }
        System.out.println("Extras: " + innings.extras() + " (wides)");
        System.out.println();

        System.out.printf("%-14s %4s %3s %2s %6s%n", "Bowler", "O", "R", "W", "Econ");
        for (BowlerFigures bowler : innings.bowlingFigures()) {
            System.out.printf("%-14s %4s %3d %2d %6s%n", bowler.name(), bowler.overs(), bowler.runs(),
                    bowler.wickets(), bowler.economy());
        }
        System.out.println();

        String topThree = innings.topScorers(3).stream()
                .map(line -> line.name() + " " + line.runs())
                .collect(Collectors.joining(", "));
        System.out.println("Top scorers: " + topThree);

        try {
            innings.bowl(Ball.of(3, "Imran Khan", "Rohan Iyer", 0));
        } catch (InvalidBallException e) {
            System.out.println("Refused: " + e.getMessage());
        }
    }
}
