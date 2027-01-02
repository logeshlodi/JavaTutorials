package io.github.logeshlodi.javacore.lesson00_cricket;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.tuple;

import java.util.List;
import io.github.logeshlodi.javacore.support.LessonRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

/**
 * The worked example's scorecard. The balls come from {@code src/main/resources/data/cricket-balls.csv}; the
 * batting card they should give is written by hand in {@code src/test/resources/data/cricket-batting-card.csv}.
 */
@DisplayName("Lesson 0: the cricket scorecard")
class ScorecardTest {

    private Innings innings;

    @BeforeEach
    void readTheBalls() {
        innings = Innings.of(Squads.CHENNAI, Squads.CHENNAI_CHARGERS,
                BallCsvReader.readResource(ScorecardExample.BALLS_FILE));
    }

    @Test
    @DisplayName("the total is 34 for 2 after 3 overs, with 1 wide")
    void totalScore() {
        assertThat(innings.score()).isEqualTo("Chennai Chargers 34/2 (3.0 ov)");
        assertThat(innings.legalBalls()).isEqualTo(18);
        assertThat(innings.balls()).hasSize(19);
        assertThat(innings.extras()).isEqualTo(1);
        assertThat(innings.equation(251, 50)).isEqualTo("Need 217 runs from 282 balls");
    }

    @ParameterizedTest(name = "{0}: {1} off {2}, SR {5}, {6}")
    @CsvFileSource(resources = "/data/cricket-batting-card.csv", numLinesToSkip = 1)
    @DisplayName("every batter's line matches the hand-written batting card")
    void battingCard(String batter, int runs, int balls, int fours, int sixes, String strikeRate, String howOut) {
        BatterScore line = innings.battingCard().stream()
                .filter(score -> score.name().equals(batter))
                .findFirst()
                .orElseThrow();
        assertThat(line).isEqualTo(new BatterScore(batter, runs, balls, fours, sixes, howOut));
        assertThat(line.strikeRate()).hasToString(strikeRate);
    }

    @Test
    @DisplayName("the batting card is in batting order, and Kabir Nair has not batted yet")
    void battingOrder() {
        assertThat(innings.battingCard()).extracting(BatterScore::name)
                .containsExactly("Arjun Mehta", "Dev Sharma", "Nikhil Joshi", "Rohan Iyer");
        assertThat(innings.strikeRates()).containsKeys("Arjun Mehta", "Rohan Iyer").doesNotContainKey("Kabir Nair");
    }

    @Test
    @DisplayName("top scorers come from a stream sorted by runs")
    void topScorers() {
        assertThat(innings.topScorers(3)).extracting(BatterScore::name, BatterScore::runs)
                .containsExactly(tuple("Arjun Mehta", 15), tuple("Dev Sharma", 9), tuple("Rohan Iyer", 5));
    }

    @Test
    @DisplayName("a run out is not the bowler's wicket, and wides count against the bowler")
    void bowlingFigures() {
        assertThat(innings.bowlingFigures())
                .extracting(BowlerFigures::name, BowlerFigures::overs, BowlerFigures::runs, BowlerFigures::wickets)
                .containsExactly(tuple("Imran Khan", "2.0", 23, 0), tuple("Suresh Desai", "1.0", 11, 1));
        assertThat(innings.bowlingFigures().get(0).economy()).hasToString("11.50");
    }

    @Test
    @DisplayName("a single swaps ends, and so does the end of an over")
    void strikeRotation() {
        List<Ball> balls = BallCsvReader.readResource(ScorecardExample.BALLS_FILE);
        Innings afterThreeBalls = Innings.of(Squads.CHENNAI, Squads.CHENNAI_CHARGERS, balls.subList(0, 3));
        assertThat(afterThreeBalls.striker()).as("after 0, 4 and a single").isEqualTo("Dev Sharma");

        Innings afterOneOver = Innings.of(Squads.CHENNAI, Squads.CHENNAI_CHARGERS, balls.subList(0, 7));
        assertThat(afterOneOver.overs()).isEqualTo("1.0");
        assertThat(afterOneOver.striker()).as("a single off the last ball, then the ends change").isEqualTo("Dev Sharma");

        assertThat(innings.striker()).isEqualTo("Rohan Iyer");
        assertThat(innings.nonStriker()).isEqualTo("Nikhil Joshi");
    }

    @ParameterizedTest(name = "{0} off {1} balls is {2}")
    @CsvSource({"64, 58, 110.3", "0, 0, 0.0", "12, 6, 200.0", "52, 61, 85.2", "1, 3, 33.3"})
    @DisplayName("strike rate is runs x 100 / balls, to one decimal")
    void strikeRate(int runs, int balls, String expected) {
        assertThat(StrikeRate.of(runs, balls)).hasToString(expected);
    }

    @Test
    @DisplayName("strike rate refuses negative runs")
    void negativeRuns() {
        assertThatIllegalArgumentException().isThrownBy(() -> StrikeRate.of(-1, 10));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Dismissal.class, names = "RUN_OUT", mode = EnumSource.Mode.EXCLUDE)
    @DisplayName("every dismissal but a run out goes to the bowler")
    void creditedToBowler(Dismissal dismissal) {
        assertThat(dismissal.creditedToBowler()).isTrue();
    }

    @Test
    @DisplayName("a run out goes to the fielders, not the bowler")
    void runOutNotCreditedToBowler() {
        assertThat(Dismissal.RUN_OUT.creditedToBowler()).isFalse();
        assertThat(Dismissal.RUN_OUT.describe("Imran Khan")).isEqualTo("run out");
        assertThat(Dismissal.LBW.describe("Imran Khan")).isEqualTo("lbw b Imran Khan");
    }

    @Test
    @DisplayName("the squads are in batting order and cannot be changed")
    void squads() {
        assertThat(Squads.CHENNAI_CHARGERS).hasSize(5).first().isEqualTo(new Player("Arjun Mehta", Squads.CHENNAI));
        assertThat(Squads.MUMBAI_MAVERICKS).extracting(Player::name).contains("Sanjay Pillai");
        Player extra = new Player("Aditya Rao", Squads.CHENNAI);
        assertThatExceptionOfType(UnsupportedOperationException.class)
                .isThrownBy(() -> Squads.CHENNAI_CHARGERS.add(extra));
    }

    @Test
    @DisplayName("the two programs print what the guide shows")
    void programsPrint() {
        assertThat(LessonRunner.run(HelloCricketExample.class))
                .contains("Rohan Iyer has 64 runs off 58 balls", "After a FOUR: 68 off 59", "Strike rate: 115.3");
        assertThat(LessonRunner.run(ScorecardExample.class))
                .contains("Chennai Chargers 34/2 (3.0 ov)", "Need 217 runs from 282 balls",
                        "Top scorers: Arjun Mehta 15, Dev Sharma 9, Rohan Iyer 5",
                        "Refused: over 3 already has 6 balls: a seventh ball is not allowed");
    }
}
