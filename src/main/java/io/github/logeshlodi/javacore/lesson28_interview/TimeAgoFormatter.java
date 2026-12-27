package io.github.logeshlodi.javacore.lesson28_interview;

import java.time.Duration;
import java.time.LocalTime;

/**
 * Interview question: print how long ago each time was, compared with a reference time.
 *
 * <p>Input format: the reference time, then how many times follow, then the times, all as {@code HH:mm:ss}.
 * Output: {@code now}, {@code N sec ago}, {@code N min ago} or {@code N hour ago}.
 *
 * <p>Changes from the old version: {@link LocalTime#parse} replaces splitting the string by hand, the logic is
 * in a method that returns the text (so it can be tested), and the dead commented-out input code is gone.
 */
public class TimeAgoFormatter {

    static String describe(LocalTime reference, LocalTime other) {
        long seconds = Duration.between(reference, other).abs().toSeconds();
        if (seconds == 0) {
            return "now";
        } else if (seconds < 60) {
            return seconds + " sec ago";
        } else if (seconds < 3600) {
            return seconds / 60 + " min ago";
        } else {
            return seconds / 3600 + " hour ago";
        }
    }

    public static void main(String[] args) {
        String[] input = args.length > 0 ? args : new String[] {"10:20:55", "3", "10:20:55", "10:20:57", "10:21:55"};
        LocalTime reference = LocalTime.parse(input[0]);
        int count = Integer.parseInt(input[1]);
        for (int i = 2; i < 2 + count; i++) {
            System.out.println(describe(reference, LocalTime.parse(input[i])));
        }
    }
}
