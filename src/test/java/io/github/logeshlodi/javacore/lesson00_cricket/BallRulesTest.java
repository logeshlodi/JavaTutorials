package io.github.logeshlodi.javacore.lesson00_cricket;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** The rules of cricket and of the score file, each checked by trying to break it. */
@DisplayName("Lesson 0: balls that break a rule are refused")
class BallRulesTest {

    private Innings innings;

    @BeforeEach
    void newInnings() {
        innings = new Innings(Squads.CHENNAI, Squads.CHENNAI_CHARGERS);
    }

    @ParameterizedTest(name = "{0} runs")
    @ValueSource(ints = {-1, 7})
    @DisplayName("runs off the bat must be 0 to 6")
    void runsOutOfRange(int runs) {
        assertThatThrownBy(() -> Ball.of(1, "Imran Khan", "Arjun Mehta", runs))
                .isInstanceOf(InvalidBallException.class)
                .hasMessage("runs must be 0 to 6, was " + runs);
    }

    @Test
    @DisplayName("nobody is bowled off a wide")
    void bowledOffAWide() {
        assertThatThrownBy(() -> new Ball(1, "Imran Khan", "Arjun Mehta", 0, true, Dismissal.BOWLED))
                .isInstanceOf(InvalidBallException.class)
                .hasMessageContaining("off a wide");
        assertThat(new Ball(1, "Imran Khan", "Arjun Mehta", 0, true, Dismissal.STUMPED).isWicket()).isTrue();
    }

    @Test
    @DisplayName("a seventh ball in an over is refused, but a wide does not count as one of the six")
    void sixBallsAnOver() {
        innings.bowl(new Ball(1, "Imran Khan", "Arjun Mehta", 0, true, null));
        for (int ball = 1; ball <= 6; ball++) {
            innings.bowl(Ball.of(1, "Imran Khan", innings.striker(), 0));
        }
        assertThat(innings.overs()).isEqualTo("1.0");
        Ball seventh = Ball.of(1, "Imran Khan", innings.striker(), 0);
        assertThatThrownBy(() -> innings.bowl(seventh))
                .isInstanceOf(InvalidBallException.class)
                .hasMessage("over 1 already has 6 balls: a seventh ball is not allowed");
    }

    @Test
    @DisplayName("the ball must be bowled to the batter on strike")
    void wrongBatter() {
        Ball toTheNonStriker = Ball.of(1, "Imran Khan", "Dev Sharma", 0);
        assertThatThrownBy(() -> innings.bowl(toTheNonStriker))
                .isInstanceOf(InvalidBallException.class)
                .hasMessage("ball to Dev Sharma, but Arjun Mehta is on strike");
    }

    @Test
    @DisplayName("a bowler cannot bowl two overs in a row")
    void twoOversInARow() {
        for (int ball = 1; ball <= 6; ball++) {
            innings.bowl(Ball.of(1, "Imran Khan", innings.striker(), 0));
        }
        Ball again = Ball.of(2, "Imran Khan", innings.striker(), 0);
        assertThatThrownBy(() -> innings.bowl(again))
                .isInstanceOf(InvalidBallException.class)
                .hasMessage("Imran Khan cannot bowl two overs in a row");
    }

    @Test
    @DisplayName("after four wickets with five batters, the side is all out")
    void allOut() {
        for (int wicket = 1; wicket <= 4; wicket++) {
            innings.bowl(new Ball(1, "Imran Khan", innings.striker(), 0, false, Dismissal.BOWLED));
        }
        assertThat(innings.isAllOut()).isTrue();
        assertThat(innings.score()).isEqualTo("Chennai Chargers 0/4 (0.4 ov)");
        Ball oneMore = Ball.of(1, "Imran Khan", "Kabir Nair", 0);
        assertThatThrownBy(() -> innings.bowl(oneMore))
                .isInstanceOf(InvalidBallException.class)
                .hasMessageContaining("all out");
    }

    @Test
    @DisplayName("a bad line in the CSV file is reported with its line number")
    void badCsvLine() {
        List<String> lines = new ArrayList<>(List.of(BallCsvReader.HEADER,
                "1,Imran Khan,Arjun Mehta,4,,",
                "1,Imran Khan,Arjun Mehta,seven,,"));
        assertThatThrownBy(() -> BallCsvReader.parse(lines))
                .isInstanceOf(InvalidBallException.class)
                .hasMessage("line 3: runs must be a whole number, was 'seven'")
                .hasCauseInstanceOf(InvalidBallException.class);

        lines.set(2, "1,Imran Khan,Arjun Mehta,0,,cuaght");
        assertThatThrownBy(() -> BallCsvReader.parse(lines)).hasMessage("line 3: unknown dismissal 'cuaght'");
    }

    @Test
    @DisplayName("notes and empty lines in the CSV file are skipped")
    void notesAreSkipped() {
        List<Ball> balls = BallCsvReader.parse(List.of(BallCsvReader.HEADER, "# a note", "", "1,Imran Khan,Arjun Mehta,0,,run out"));
        assertThat(balls).containsExactly(new Ball(1, "Imran Khan", "Arjun Mehta", 0, false, Dismissal.RUN_OUT));
    }
}
