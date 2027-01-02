package io.github.logeshlodi.javacore.lesson00_cricket;

/**
 * The ways a batter can be out in this example.
 *
 * <p>An {@code enum} is a type with a fixed list of values. A {@code String} such as {@code "cuaght"} can hold a
 * typing mistake; a {@code Dismissal} can only be one of these five. Each value can answer questions about itself,
 * like {@link #creditedToBowler()}.
 */
public enum Dismissal {
    BOWLED,
    CAUGHT,
    LBW,
    STUMPED,
    RUN_OUT;

    /** True when the bowler gets the wicket in their figures. A run out is the fielders' work, not the bowler's. */
    public boolean creditedToBowler() {
        return this != RUN_OUT;
    }

    /** True when this dismissal can happen off a wide: only stumped and run out can. */
    public boolean possibleOffAWide() {
        return this == STUMPED || this == RUN_OUT;
    }

    /** How the scorecard shows it, for example {@code "lbw b Imran Khan"} or {@code "run out"}. */
    public String describe(String bowler) {
        return switch (this) {
            case BOWLED -> "b " + bowler;
            case CAUGHT -> "caught, b " + bowler;
            case LBW -> "lbw b " + bowler;
            case STUMPED -> "stumped, b " + bowler;
            case RUN_OUT -> "run out";
        };
    }

    /** Reads the CSV spelling, such as {@code caught} or {@code run out}. An empty cell means not out. */
    public static Dismissal fromCsv(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return valueOf(text.trim().toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            throw new InvalidBallException("unknown dismissal '" + text.trim() + "'", e);
        }
    }
}
