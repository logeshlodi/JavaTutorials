package io.github.logeshlodi.javacore.lesson35_functional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Lesson 35: functional Java")
class FunctionalTest {

    @ParameterizedTest(name = "{0} is strong: {1}")
    @CsvSource({"secret12, true", "secret1, false", "secretsecret, false", "'', false"})
    void joinedPredicates(String password, boolean strong) {
        assertThat(FunctionalInterfacesExample.STRONG.test(password)).isEqualTo(strong);
    }

    @Test
    void joinedFunctionsAndLazyMessages() {
        assertThat(FunctionalInterfacesExample.TRIMMED_LENGTH.apply("  tea ")).isEqualTo(3);
        assertThatIllegalStateException()
                .isThrownBy(() -> FunctionalInterfacesExample.check(false, () -> "too short"))
                .withMessage("too short");
    }

    @Test
    void flatMapGroupingAndPartitioning() {
        assertThat(StreamCollectorsExample.allTags(StreamCollectorsExample.RESULTS)).containsExactly("api", "smoke", "ui");
        assertThat(StreamCollectorsExample.countBySuite(StreamCollectorsExample.RESULTS))
                .containsEntry("login", 2L).containsEntry("cart", 1L);
        assertThat(StreamCollectorsExample.namesByPassed(List.of())).containsOnlyKeys(true, false);
    }

    @Test
    void aStreamCanBeUsedOnlyOnce() {
        Stream<String> stream = Stream.of("a");
        assertThat(stream.count()).isEqualTo(1);
        assertThatIllegalStateException().isThrownBy(stream::count);
    }
}
