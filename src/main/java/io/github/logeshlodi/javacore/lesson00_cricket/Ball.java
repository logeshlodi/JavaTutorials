package io.github.logeshlodi.javacore.lesson00_cricket;

/**
 * One delivery, as a scorer writes it down.
 *
 * <ul>
 *   <li>{@code over}: which over it belongs to, counting from 1.</li>
 *   <li>{@code runs}: runs off the bat, 0 to 6.</li>
 *   <li>{@code wide}: a wide gives the batting side 1 extra run, does not count as one of the over's six balls,
 *       and does not count as a ball the batter faced. This example records a wide as that 1 run only.</li>
 *   <li>{@code dismissal}: how the batter on strike was out, or {@code null} when nobody was out.</li>
 * </ul>
 *
 * <p>The compact constructor checks every rule before the ball exists, and throws {@link InvalidBallException}
 * when one is broken.
 */
public record Ball(int over, String bowler, String batter, int runs, boolean wide, Dismissal dismissal) {

    public static final int MAX_RUNS_OFF_THE_BAT = 6;

    public Ball {
        if (over < 1) {
            throw new InvalidBallException("over must be 1 or more, was " + over);
        }
        if (bowler == null || bowler.isBlank() || batter == null || batter.isBlank()) {
            throw new InvalidBallException("a ball needs a bowler and a batter");
        }
        if (runs < 0 || runs > MAX_RUNS_OFF_THE_BAT) {
            throw new InvalidBallException("runs must be 0 to 6, was " + runs);
        }
        if (wide && runs > 0) {
            throw new InvalidBallException("this example records a wide as 1 extra run, with 0 runs off the bat");
        }
        if (wide && dismissal != null && !dismissal.possibleOffAWide()) {
            throw new InvalidBallException("a batter cannot be out " + dismissal + " off a wide");
        }
        if (dismissal != null && runs > 0) {
            throw new InvalidBallException("this example records a wicket ball with 0 runs");
        }
    }

    /** A normal ball that counts towards the over. */
    public static Ball of(int over, String bowler, String batter, int runs) {
        return new Ball(over, bowler, batter, runs, false, null);
    }

    /** True for one of the over's six balls, false for a wide. */
    public boolean isLegal() {
        return !wide;
    }

    public boolean isWicket() {
        return dismissal != null;
    }

    /** Runs the batting side gets from this ball: the runs off the bat, plus 1 for a wide. */
    public int teamRuns() {
        return runs + (wide ? 1 : 0);
    }
}
