package io.github.logeshlodi.javacore.lesson00_cricket;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * One line of the bowling card. Wides count against the bowler's runs but not as balls in an over. Only wickets
 * that {@link Dismissal#creditedToBowler()} count.
 */
public record BowlerFigures(String name, int legalBalls, int runs, int wickets) {

    /** Overs as cricket writes them: 13 balls is {@code "2.1"}, two overs and one ball, not 2.1666. */
    public String overs() {
        return Innings.oversText(legalBalls);
    }

    /** Runs given away per over, two decimal places. */
    public BigDecimal economy() {
        if (legalBalls == 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        return BigDecimal.valueOf(runs * 6L).divide(BigDecimal.valueOf(legalBalls), 2, RoundingMode.HALF_UP);
    }
}
