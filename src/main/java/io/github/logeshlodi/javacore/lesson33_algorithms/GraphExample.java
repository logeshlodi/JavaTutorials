package io.github.logeshlodi.javacore.lesson33_algorithms;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;

/**
 * Lesson 33.7: graphs. A graph is nodes and the edges between them, kept here as a map from each node to its
 * neighbours (an adjacency list). Test automation meets graphs more than it seems: page flows, service
 * dependencies, test ordering.
 *
 * <ul>
 *   <li>Breadth-first search (a queue) visits by distance, so it finds the path with the fewest hops.</li>
 *   <li>Depth-first search (recursion or a stack) goes deep first; it finds cycles in directed graphs.</li>
 * </ul>
 * Both visit each node and edge once: O(nodes + edges).
 */
public class GraphExample {

    private final Map<String, List<String>> edges = new LinkedHashMap<>();

    GraphExample edge(String from, String to) {
        edges.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
        edges.computeIfAbsent(to, k -> new ArrayList<>());
        return this;
    }

    List<String> breadthFirst(String start) {
        List<String> order = new ArrayList<>();
        Set<String> seen = new HashSet<>(Set.of(start));
        Queue<String> queue = new ArrayDeque<>(List.of(start));
        while (!queue.isEmpty()) {
            String node = queue.remove();
            order.add(node);
            for (String next : edges.getOrDefault(node, List.of())) {
                if (seen.add(next)) {
                    queue.add(next);
                }
            }
        }
        return order;
    }

    List<String> depthFirst(String start) {
        List<String> order = new ArrayList<>();
        visit(start, new HashSet<>(), order);
        return order;
    }

    private void visit(String node, Set<String> seen, List<String> order) {
        if (!seen.add(node)) {
            return;
        }
        order.add(node);
        for (String next : edges.getOrDefault(node, List.of())) {
            visit(next, seen, order);
        }
    }

    /** The path with the fewest edges from start to goal, if there is one. */
    Optional<List<String>> shortestPath(String start, String goal) {
        Map<String, String> cameFrom = new HashMap<>();
        Set<String> seen = new HashSet<>(Set.of(start));
        Queue<String> queue = new ArrayDeque<>(List.of(start));
        while (!queue.isEmpty()) {
            String node = queue.remove();
            if (node.equals(goal)) {
                List<String> path = new ArrayList<>();
                for (String n = goal; n != null; n = cameFrom.get(n)) {
                    path.add(0, n);
                }
                return Optional.of(path);
            }
            for (String next : edges.getOrDefault(node, List.of())) {
                if (seen.add(next)) {
                    cameFrom.put(next, node);
                    queue.add(next);
                }
            }
        }
        return Optional.empty();
    }

    /** A directed cycle means, for example, two services that wait for each other to start. */
    boolean hasCycle() {
        Set<String> done = new HashSet<>();
        Set<String> onPath = new LinkedHashSet<>();
        for (String node : edges.keySet()) {
            if (cycleFrom(node, done, onPath)) {
                return true;
            }
        }
        return false;
    }

    private boolean cycleFrom(String node, Set<String> done, Set<String> onPath) {
        if (onPath.contains(node)) {
            return true;
        }
        if (!done.add(node)) {
            return false;
        }
        onPath.add(node);
        for (String next : edges.getOrDefault(node, List.of())) {
            if (cycleFrom(next, done, onPath)) {
                return true;
            }
        }
        onPath.remove(node);
        return false;
    }

    public static void main(String[] args) {
        GraphExample flow = new GraphExample()
                .edge("login", "shop").edge("shop", "cart").edge("shop", "search")
                .edge("search", "product").edge("product", "cart").edge("cart", "checkout");
        System.out.println("breadth first from login: " + flow.breadthFirst("login"));
        System.out.println("depth first from login:   " + flow.depthFirst("login"));
        System.out.println("fewest steps login -> checkout: " + flow.shortestPath("login", "checkout").orElseThrow());
        System.out.println("page flow has a cycle: " + flow.hasCycle());
        GraphExample services = new GraphExample().edge("payments", "ledger").edge("ledger", "fx").edge("fx", "payments");
        System.out.println("service dependencies have a cycle: " + services.hasCycle());
    }
}
