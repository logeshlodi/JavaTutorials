package io.github.logeshlodi.javacore.lesson37_httpjson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Lesson 37.2: call an API with {@link HttpClient}, which is part of the JDK.
 *
 * <p>There are three objects: the client (make one, use it again), the request, and the response with its status,
 * headers and body.
 */
public class HttpClientExample {

    /** This limits only the time to connect. The time to answer has its own limit, on each request. */
    static final HttpClient CLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();

    static HttpResponse<String> get(URI address, Duration limit) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(address).timeout(limit).header("Accept", "application/json").build();
        return CLIENT.send(request, BodyHandlers.ofString());
    }

    static HttpResponse<String> post(URI address, Product product) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(address)
                .timeout(Duration.ofSeconds(5))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(JsonExample.toJson(product)))
                .build();
        return CLIENT.send(request, BodyHandlers.ofString());
    }

    /** Starts all the requests first and waits afterwards, so they run at the same time. */
    static List<Integer> statusesOf(List<URI> addresses) {
        List<CompletableFuture<Integer>> running = addresses.stream()
                .map(address -> HttpRequest.newBuilder(address).timeout(Duration.ofSeconds(5)).build())
                .map(request -> CLIENT.sendAsync(request, BodyHandlers.discarding()).thenApply(HttpResponse::statusCode))
                .toList(); // toList() starts them all; one stream that also joins would wait for each in turn
        return running.stream().map(CompletableFuture::join).toList();
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        try (PracticeApi api = new PracticeApi()) {
            Duration limit = Duration.ofSeconds(5);

            HttpResponse<String> found = get(api.address("/products/1"), limit);
            System.out.println("GET: " + found.statusCode() + " " + JsonExample.toProduct(found.body()).name());

            HttpResponse<String> created = post(api.address("/products"), new Product(0, "Chai", 8, List.of("tea")));
            System.out.println("POST: " + created.statusCode() + ", new id " + JsonExample.toProduct(created.body()).id());

            // A 404 is an answer, not an exception. If you do not check the status, you will not notice it.
            System.out.println("missing: " + get(api.address("/products/99"), limit).statusCode());

            try {
                get(api.address("/slow"), Duration.ofMillis(200));
            } catch (HttpTimeoutException e) {
                System.out.println("slow: gave up after 200 ms");
            }

            System.out.println("together: "
                    + statusesOf(List.of(api.address("/products/1"), api.address("/products/2"), api.address("/products/99"))));
        }
    }
}
