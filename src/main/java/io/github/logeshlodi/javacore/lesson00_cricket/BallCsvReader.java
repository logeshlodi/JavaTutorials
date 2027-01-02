package io.github.logeshlodi.javacore.lesson00_cricket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads balls from a CSV file: one ball per line, values separated by commas.
 *
 * <pre>
 * over,bowler,batter,runs,extra,wicket
 * 1,Imran Khan,Arjun Mehta,4,,
 * 1,Imran Khan,Dev Sharma,0,wide,
 * 2,Suresh Desai,Dev Sharma,0,,caught
 * </pre>
 *
 * <p>The first line must be the header. Empty lines and lines starting with {@code #} are notes for people and
 * are skipped. A bad line throws {@link InvalidBallException} with its line number, so you can find it at once.
 */
public final class BallCsvReader {

    public static final String HEADER = "over,bowler,batter,runs,extra,wicket";

    private BallCsvReader() {
    }

    /** Reads a file from the classpath (src/main/resources or src/test/resources), such as {@code data/cricket-balls.csv}. */
    public static List<Ball> readResource(String resource) {
        InputStream in = BallCsvReader.class.getClassLoader().getResourceAsStream(resource);
        if (in == null) {
            throw new IllegalArgumentException("No such file on the classpath: " + resource);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            return parse(reader.lines().toList());
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read " + resource, e);
        }
    }

    /** Turns the lines of a CSV file into balls. */
    public static List<Ball> parse(List<String> lines) {
        if (lines.isEmpty() || !lines.get(0).strip().equals(HEADER)) {
            throw new InvalidBallException("line 1: the header must be " + HEADER);
        }
        List<Ball> balls = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).strip();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            try {
                balls.add(parseLine(line));
            } catch (InvalidBallException e) {
                throw new InvalidBallException("line " + (i + 1) + ": " + e.getMessage(), e);
            }
        }
        return balls;
    }

    private static Ball parseLine(String line) {
        String[] cells = line.split(",", -1);
        if (cells.length != 6) {
            throw new InvalidBallException("expected 6 values, found " + cells.length);
        }
        String extra = cells[4].strip();
        if (!extra.isEmpty() && !extra.equals("wide")) {
            throw new InvalidBallException("unknown extra '" + extra + "'");
        }
        return new Ball(number(cells[0], "over"), cells[1].strip(), cells[2].strip(), number(cells[3], "runs"),
                extra.equals("wide"), Dismissal.fromCsv(cells[5]));
    }

    private static int number(String text, String column) {
        try {
            return Integer.parseInt(text.strip());
        } catch (NumberFormatException e) {
            throw new InvalidBallException(column + " must be a whole number, was '" + text.strip() + "'", e);
        }
    }
}
