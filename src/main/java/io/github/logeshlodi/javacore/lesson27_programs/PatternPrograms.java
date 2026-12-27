package io.github.logeshlodi.javacore.lesson27_programs;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 27.4: printing patterns with nested loops.
 *
 * <p>The outer loop picks the row, the inner loops print spaces and then symbols for that row. Each method returns
 * the lines instead of printing, so the shape can be checked in a test. Replaces the {@code StarPattern*Example},
 * {@code DiamondOfStarsExample}, {@code AlphabetPatternExample} and {@code MultiplicationTableExample} programs from
 * the old zip.
 */
public final class PatternPrograms {

    private PatternPrograms() {
    }

    /** *, **, ***... as "* " cells. */
    public static List<String> rightTriangle(int rows) {
        List<String> lines = new ArrayList<>();
        for (int row = 1; row <= rows; row++) {
            lines.add("* ".repeat(row).stripTrailing());
        }
        return lines;
    }

    public static List<String> pyramid(int rows) {
        List<String> lines = new ArrayList<>();
        for (int row = 1; row <= rows; row++) {
            lines.add(" ".repeat(rows - row) + "* ".repeat(row).stripTrailing());
        }
        return lines;
    }

    public static List<String> invertedPyramid(int rows) {
        List<String> lines = pyramid(rows);
        return lines.reversed();
    }

    /** A pyramid followed by its mirror, without repeating the middle row. */
    public static List<String> diamond(int rows) {
        List<String> lines = new ArrayList<>(pyramid(rows));
        List<String> bottom = invertedPyramid(rows);
        lines.addAll(bottom.subList(1, bottom.size()));
        return lines;
    }

    /** A slanted square: each row shifts one space to the left. */
    public static List<String> rhombus(int size) {
        List<String> lines = new ArrayList<>();
        for (int row = 1; row <= size; row++) {
            lines.add(" ".repeat(size - row) + "* ".repeat(size).stripTrailing());
        }
        return lines;
    }

    /** A, A B, A B C... */
    public static List<String> alphabetTriangle(int rows) {
        List<String> lines = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            StringBuilder line = new StringBuilder();
            for (char c = 'A'; c <= 'A' + row; c++) {
                line.append(c).append(' ');
            }
            lines.add(line.toString().stripTrailing());
        }
        return lines;
    }

    public static List<String> multiplicationTable(int number, int upTo) {
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= upTo; i++) {
            lines.add(number + " x " + i + " = " + number * i);
        }
        return lines;
    }

    public static void main(String[] args) {
        print("right triangle", rightTriangle(4));
        print("pyramid", pyramid(4));
        print("diamond", diamond(4));
        print("rhombus", rhombus(4));
        print("alphabet", alphabetTriangle(5));
        print("table of 7", multiplicationTable(7, 5));
    }

    private static void print(String title, List<String> lines) {
        System.out.println(title + ":");
        lines.forEach(System.out::println);
        System.out.println();
    }
}
