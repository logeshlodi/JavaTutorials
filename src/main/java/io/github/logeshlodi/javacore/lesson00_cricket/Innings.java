package io.github.logeshlodi.javacore.lesson00_cricket;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * One team's innings, built ball by ball, the way a scorer fills in a scorebook.
 *
 * <p>The class <b>encapsulates</b> the rules: its fields are private, and the only way to change them is
 * {@link #bowl(Ball)}, which checks each ball first. So an {@code Innings} can never hold a seventh ball in an over
 * or a ball bowled to the wrong batter.
 *
 * <p>The rules it follows:
 * <ul>
 *   <li>An over has six legal balls. A wide does not count as one of them.</li>
 *   <li>An odd number of runs (1 or 3) means the batters crossed, so they swap ends.</li>
 *   <li>At the end of every over the batters swap ends, because the next over is bowled from the other end.</li>
 *   <li>No bowler bowls two overs in a row.</li>
 *   <li>When a batter is out, the next batter in the batting order comes in at that end.</li>
 * </ul>
 *
 * <p>Everything the scorecard shows ({@link #battingCard()}, {@link #topScorers(int)}, {@link #bowlingFigures()})
 * is worked out from the list of balls with streams, so it can never disagree with the balls.
 */
public class Innings {

    public static final int BALLS_PER_OVER = 6;

    private final String team;
    private final List<Player> battingOrder;
    private final List<Ball> balls = new ArrayList<>();
    private String striker;
    private String nonStriker;
    private int nextBatter = 2;
    private int wickets;
    private int legalBalls;
    private String currentBowler;
    private String lastOverBowler;

    public Innings(String team, List<Player> battingOrder) {
        if (battingOrder.size() < 2) {
            throw new IllegalArgumentException("An innings needs at least two batters");
        }
        this.team = team;
        this.battingOrder = List.copyOf(battingOrder);
        this.striker = battingOrder.get(0).name();
        this.nonStriker = battingOrder.get(1).name();
    }

    /** Builds an innings from a whole list of balls, for example the ones read from a CSV file. */
    public static Innings of(String team, List<Player> battingOrder, List<Ball> balls) {
        Innings innings = new Innings(team, battingOrder);
        balls.forEach(innings::bowl);
        return innings;
    }

    /** Adds one ball, after checking it breaks no rule. Throws {@link InvalidBallException} if it does. */
    public void bowl(Ball ball) {
        checkRules(ball);
        balls.add(ball);
        currentBowler = ball.bowler();
        if (ball.isLegal()) {
            legalBalls++;
        }
        if (ball.isWicket()) {
            wickets++;
            striker = nextBatter < battingOrder.size() ? battingOrder.get(nextBatter++).name() : null;
        } else if (ball.runs() % 2 == 1) {
            swapEnds();
        }
        if (ball.isLegal() && legalBalls % BALLS_PER_OVER == 0) {
            swapEnds();
            lastOverBowler = currentBowler;
            currentBowler = null;
        }
    }

    private void checkRules(Ball ball) {
        if (isAllOut()) {
            throw new InvalidBallException(team + " are all out: no more balls can be bowled");
        }
        int overNow = legalBalls / BALLS_PER_OVER + 1;
        if (ball.over() < overNow) {
            throw new InvalidBallException("over " + ball.over() + " already has 6 balls: a seventh ball is not allowed");
        }
        if (ball.over() > overNow) {
            throw new InvalidBallException("over " + overNow + " is not finished: it has only "
                    + legalBalls % BALLS_PER_OVER + " balls");
        }
        if (currentBowler != null && !currentBowler.equals(ball.bowler())) {
            throw new InvalidBallException("over " + overNow + " is being bowled by " + currentBowler
                    + ", not " + ball.bowler());
        }
        if (currentBowler == null && ball.bowler().equals(lastOverBowler)) {
            throw new InvalidBallException(ball.bowler() + " cannot bowl two overs in a row");
        }
        if (!ball.batter().equals(striker)) {
            throw new InvalidBallException("ball to " + ball.batter() + ", but " + striker + " is on strike");
        }
    }

    private void swapEnds() {
        String batterAtTheOtherEnd = nonStriker;
        nonStriker = striker;
        striker = batterAtTheOtherEnd;
    }

    public boolean isAllOut() {
        return wickets == battingOrder.size() - 1;
    }

    public String team() {
        return team;
    }

    /** Team runs: runs off the bat plus extras. */
    public int runs() {
        return balls.stream().mapToInt(Ball::teamRuns).sum();
    }

    public int wickets() {
        return wickets;
    }

    public int legalBalls() {
        return legalBalls;
    }

    /** Extra runs. In this example the only extras are wides, 1 run each. */
    public int extras() {
        return (int) balls.stream().filter(Ball::wide).count();
    }

    /** The batter who faces the next ball. */
    public String striker() {
        return striker;
    }

    /** The batter at the bowler's end. */
    public String nonStriker() {
        return nonStriker;
    }

    public String overs() {
        return oversText(legalBalls);
    }

    /** {@code "Chennai Chargers 34/2 (3.0 ov)"}: runs, a slash, wickets, then overs. */
    public String score() {
        return team + " " + runs() + "/" + wickets + " (" + overs() + " ov)";
    }

    /** What the chasing side still needs, for example {@code "Need 217 runs from 282 balls"}. */
    public String equation(int target, int maxOvers) {
        int runsNeeded = target - runs();
        int ballsLeft = maxOvers * BALLS_PER_OVER - legalBalls;
        if (runsNeeded <= 0) {
            return team + " have won";
        }
        return "Need " + runsNeeded + " runs from " + ballsLeft + " balls";
    }

    /** Every ball so far, in order. The list cannot be changed from outside. */
    public List<Ball> balls() {
        return List.copyOf(balls);
    }

    /** One line per batter who has come in, in batting order. */
    public List<BatterScore> battingCard() {
        return battingOrder.stream()
                .map(Player::name)
                .filter(this::hasBatted)
                .map(this::scoreOf)
                .toList();
    }

    private boolean hasBatted(String name) {
        return name.equals(striker) || name.equals(nonStriker)
                || balls.stream().anyMatch(ball -> ball.batter().equals(name));
    }

    private BatterScore scoreOf(String name) {
        List<Ball> faced = balls.stream().filter(ball -> ball.batter().equals(name)).toList();
        int runs = faced.stream().mapToInt(Ball::runs).sum();
        int ballsFaced = (int) faced.stream().filter(Ball::isLegal).count();
        int fours = (int) faced.stream().filter(ball -> ball.runs() == 4).count();
        int sixes = (int) faced.stream().filter(ball -> ball.runs() == 6).count();
        String howOut = faced.stream()
                .filter(Ball::isWicket)
                .findFirst()
                .map(ball -> ball.dismissal().describe(ball.bowler()))
                .orElse("not out");
        return new BatterScore(name, runs, ballsFaced, fours, sixes, howOut);
    }

    /** The highest scorers first; on equal runs, the one who faced fewer balls first. */
    public List<BatterScore> topScorers(int howMany) {
        return battingCard().stream()
                .sorted(Comparator.comparingInt(BatterScore::runs).reversed()
                        .thenComparingInt(BatterScore::balls))
                .limit(howMany)
                .toList();
    }

    /** Each batter's strike rate, in batting order. */
    public Map<String, BigDecimal> strikeRates() {
        return battingCard().stream()
                .collect(Collectors.toMap(BatterScore::name, BatterScore::strikeRate,
                        (first, second) -> first, LinkedHashMap::new));
    }

    /** One line per bowler, in the order they first bowled. */
    public List<BowlerFigures> bowlingFigures() {
        Map<String, List<Ball>> byBowler = balls.stream()
                .collect(Collectors.groupingBy(Ball::bowler, LinkedHashMap::new, Collectors.toList()));
        return byBowler.entrySet().stream()
                .map(entry -> new BowlerFigures(
                        entry.getKey(),
                        (int) entry.getValue().stream().filter(Ball::isLegal).count(),
                        entry.getValue().stream().mapToInt(Ball::teamRuns).sum(),
                        (int) entry.getValue().stream()
                                .filter(ball -> ball.isWicket() && ball.dismissal().creditedToBowler())
                                .count()))
                .toList();
    }

    /** Overs as cricket writes them: whole overs, a dot, then the balls of the next over (20 balls is 3.2). */
    static String oversText(int legalBalls) {
        return legalBalls / BALLS_PER_OVER + "." + legalBalls % BALLS_PER_OVER;
    }
}
