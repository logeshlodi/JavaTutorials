package io.github.logeshlodi.javacore.lesson37_httpjson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import java.util.List;

/**
 * Lesson 37.1: JSON with Jackson.
 *
 * <p>JSON is text. An {@link ObjectMapper} turns that text into Java objects and back. Make one and share it: it is
 * slow to create and safe to use from many threads.
 */
public class JsonExample {

    static final ObjectMapper JSON = new ObjectMapper();

    static String toJson(Product product) throws JsonProcessingException {
        return JSON.writeValueAsString(product);
    }

    static Product toProduct(String json) throws JsonProcessingException {
        return JSON.readValue(json, Product.class);
    }

    /** Java forgets the {@code <Product>} of a list at run time. The TypeReference, with its {@code {}}, keeps it. */
    static List<Product> toProducts(String json) throws JsonProcessingException {
        return JSON.readValue(json, new TypeReference<List<Product>>() { });
    }

    public static void main(String[] args) throws JsonProcessingException {
        String json = toJson(new Product(1, "Green tea", 7, List.of("tea", "hot")));
        System.out.println("object to JSON: " + json);
        System.out.println("JSON to object: " + toProduct(json).name());

        // For one value out of a big answer, read a tree instead of writing a class for it.
        JsonNode answer = JSON.readTree("""
                {"page": 1, "items": [{"name": "Green tea"}, {"name": "Dark cocoa"}]}""");
        System.out.println("second item: " + answer.path("items").path(1).path("name").asText());

        // path() never returns null. So check that a field is there before you trust its value.
        System.out.println("is there a total? " + answer.has("total") + ", asInt() still says " + answer.path("total").asInt());

        // A field the record does not know is an error. Good in a test: you notice that the API has changed.
        try {
            toProduct("{\"id\": 1, \"colour\": \"green\"}");
        } catch (UnrecognizedPropertyException e) {
            System.out.println("unknown field: " + e.getPropertyName());
        }
    }
}
