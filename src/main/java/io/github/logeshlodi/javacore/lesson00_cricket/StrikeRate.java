package io.github.logeshlodi.javacore.lesson00_cricket;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * A batter's strike rate: runs for every 100 balls faced, to one decimal place, as a scorecard shows it.
 * 64 runs off 58 balls is {@code 64 x 100 / 58 = 110.3}.
 *
 * <p>{@link BigDecimal} gives exact decimal rounding. A {@code double} can print 110.34482758620689, and rounds
 * some halves the wrong way.
 */
public final class StrikeRate {

    private StrikeRate() {
    }

    /** Runs per 100 balls, one decimal place, halves rounded up. 0 balls gives 0.0, not a crash. */
    public static BigDecimal of(int runs, int balls) {
        if (runs < 0 || balls < 0) {
            throw new IllegalArgumentException("Runs and balls cannot be negative: " + runs + " off " + balls);
        }
        if (balls == 0) {
            return BigDecimal.ZERO.setScale(1);
        }
        return BigDecimal.valueOf(runs * 100L).divide(BigDecimal.valueOf(balls), 1, RoundingMode.HALF_UP);
    }
}
