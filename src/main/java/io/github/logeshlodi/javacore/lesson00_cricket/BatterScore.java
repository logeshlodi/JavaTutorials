package io.github.logeshlodi.javacore.lesson00_cricket;

import java.math.BigDecimal;

/** One line of the batting card: runs (R), balls (B), fours, sixes and how the batter was out. */
public record BatterScore(String name, int runs, int balls, int fours, int sixes, String howOut) {

    public BigDecimal strikeRate() {
        return StrikeRate.of(runs, balls);
    }
}
