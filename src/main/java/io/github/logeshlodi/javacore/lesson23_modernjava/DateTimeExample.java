package io.github.logeshlodi.javacore.lesson23_modernjava;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

/**
 * Lesson 23.6: dates and times with {@code java.time} (Java 8+).
 *
 * <p>The old {@code java.util.Date} and {@code Calendar} are mutable, not thread-safe and have months that start at
 * 0. {@code java.time} types are immutable: methods like {@code plusDays} return a new value. Pick the type that
 * matches the meaning: {@link LocalDate} for a date, {@link LocalDateTime} for a date and time without a zone,
 * {@link ZonedDateTime} for a moment in a real time zone, {@link Duration} for hours and seconds,
 * {@link Period} for days, months and years. Fixed dates keep this lesson's output the same every run.
 */
public class DateTimeExample {

    public static void main(String[] args) {
        LocalDate releaseDate = LocalDate.of(2025, 9, 16); // Java 25 release
        LocalDate later = releaseDate.plusMonths(6).plusDays(1);
        System.out.println("release " + releaseDate + ", six months and a day later " + later);
        System.out.println("day of week: " + releaseDate.getDayOfWeek());
        System.out.println("next Monday: " + releaseDate.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));

        Period gap = Period.between(LocalDate.of(2023, 9, 19), releaseDate); // Java 21 to Java 25
        System.out.println("between two LTS releases: " + gap.getYears() + " years " + gap.getMonths() + " months");
        System.out.println("days between: " + ChronoUnit.DAYS.between(LocalDate.of(2023, 9, 19), releaseDate));

        LocalDateTime meeting = LocalDateTime.of(2026, 1, 5, 9, 30);
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.ENGLISH);
        System.out.println("meeting: " + meeting.format(format));
        System.out.println("parsed: " + LocalDate.parse("2026-12-23"));

        ZonedDateTime inChennai = meeting.atZone(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime inLondon = inChennai.withZoneSameInstant(ZoneId.of("Europe/London"));
        System.out.println("same moment in London: " + inLondon.toLocalTime());
        System.out.println("90 minutes: " + Duration.ofMinutes(90));
    }
}
