package io.github.logeshlodi.javacore.lesson37_httpjson;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** A small product API inside this program, so the lesson needs no internet. */
public final class PracticeApi implements AutoCloseable {

    private final Map<Integer, Product> products = new ConcurrentHashMap<>(Map.of(
            1, new Product(1, "Green tea", 7, List.of("tea")),
            2, new Product(2, "Dark cocoa", 9, List.of("cocoa"))));
    private final ExecutorService threads = Executors.newVirtualThreadPerTaskExecutor();
    private final HttpServer server;

    public PracticeApi() throws IOException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0); // 0: any free port
        server.setExecutor(threads);
        server.createContext("/products", this::products);
        server.createContext("/slow", this::slow);
        server.start();
    }

    public URI address(String path) {
        return URI.create("http://127.0.0.1:" + server.getAddress().getPort() + path);
    }

    private void products(HttpExchange exchange) throws IOException {
        if (exchange.getRequestMethod().equals("POST")) {
            Product sent = JsonExample.toProduct(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            Product saved = new Product(products.size() + 1, sent.name(), sent.price(), sent.tags());
            products.put(saved.id(), saved);
            answer(exchange, 201, JsonExample.toJson(saved));
            return;
        }
        String id = exchange.getRequestURI().getPath().replaceFirst("/products/?", "");
        Product found = id.matches("\\d{1,9}") ? products.get(Integer.valueOf(id)) : null;
        if (found == null) {
            answer(exchange, 404, "{\"error\": \"no such product\"}");
        } else {
            answer(exchange, 200, JsonExample.toJson(found));
        }
    }

    private void slow(HttpExchange exchange) throws IOException {
        try {
            Thread.sleep(5_000);
            answer(exchange, 200, "{}");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // close() was called
        }
    }

    private static void answer(HttpExchange exchange, int status, String json) throws IOException {
        byte[] body = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, body.length);
        try (exchange) {
            exchange.getResponseBody().write(body);
        }
    }

    @Override
    public void close() {
        threads.shutdownNow();
        server.stop(0);
    }
}
