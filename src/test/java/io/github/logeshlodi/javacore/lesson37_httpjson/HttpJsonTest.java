package io.github.logeshlodi.javacore.lesson37_httpjson;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Lesson 37: HTTP and JSON")
class HttpJsonTest {

    private static final Duration LIMIT = Duration.ofSeconds(5);

    @Test
    void anObjectSurvivesTheTripToJsonAndBack() throws Exception {
        Product product = new Product(3, "Café \"noir\"", 4, List.of("hot", "black"));
        assertThat(JsonExample.toProduct(JsonExample.toJson(product))).isEqualTo(product);
    }

    @Test
    void aListKeepsItsType() throws Exception {
        assertThat(JsonExample.toProducts("[{\"id\": 1, \"name\": \"Chai\"}, {\"id\": 2, \"name\": \"Cocoa\"}]"))
                .extracting(Product::name).containsExactly("Chai", "Cocoa");
    }

    @Test
    void aMissingFieldIsSilentButAnUnknownFieldIsNot() throws Exception {
        assertThat(JsonExample.toProduct("{\"id\": 1}")).isEqualTo(new Product(1, null, 0, null));
        assertThatThrownBy(() -> JsonExample.toProduct("{\"id\": 1, \"colour\": \"green\"}"))
                .isInstanceOf(UnrecognizedPropertyException.class);
        assertThatThrownBy(() -> JsonExample.toProduct("<html>")).isInstanceOf(JsonParseException.class);
    }

    @Test
    void createsAProductAndReadsItBack() throws Exception {
        try (PracticeApi api = new PracticeApi()) {
            var created = HttpClientExample.post(api.address("/products"), new Product(0, "Chai", 8, List.of("tea")));
            assertThat(created.statusCode()).isEqualTo(201);
            int id = JsonExample.toProduct(created.body()).id();

            var found = HttpClientExample.get(api.address("/products/" + id), LIMIT);
            assertThat(found.headers().firstValue("Content-Type")).contains("application/json");
            assertThat(JsonExample.toProduct(found.body())).isEqualTo(new Product(id, "Chai", 8, List.of("tea")));
        }
    }

    @Test
    void aMissingProductIsAnAnswerAndASlowOneIsAnException() throws Exception {
        try (PracticeApi api = new PracticeApi()) {
            assertThat(HttpClientExample.get(api.address("/products/99"), LIMIT).statusCode()).isEqualTo(404);
            assertThatThrownBy(() -> HttpClientExample.get(api.address("/slow"), Duration.ofMillis(200)))
                    .isInstanceOf(HttpTimeoutException.class);
        }
    }

    @Test
    void answersComeBackInTheOrderOfTheRequests() throws Exception {
        try (PracticeApi api = new PracticeApi()) {
            assertThat(HttpClientExample.statusesOf(List.of(api.address("/products/99"), api.address("/products/1"))))
                    .containsExactly(404, 200);
        }
    }
}
