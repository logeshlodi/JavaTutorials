package io.github.logeshlodi.javacore.lesson32_lowleveldesign;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Lesson 32.3: design an LRU (least recently used) cache.
 *
 * <p>A cache holds at most {@code capacity} entries; when it is full, the entry used longest ago goes. Both
 * {@code get} and {@code put} must be O(1). The usual answer is a hash map plus a doubly linked list; Java's
 * {@link LinkedHashMap} is exactly that, in access order, and {@code removeEldestEntry} is its hook for the
 * eviction rule. Use cases to test: a read refreshes an entry, the oldest goes on overflow, updating an entry
 * does not grow the cache.
 */
public class LruCacheExample {

    static final class LruCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        LruCache(int capacity) {
            super(16, 0.75f, true); // true: iteration order is access order, not insertion order
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;
        }
    }

    public static void main(String[] args) {
        LruCache<String, String> tokens = new LruCache<>(2);
        tokens.put("asha", "token-a");
        tokens.put("ravi", "token-r");
        tokens.get("asha");             // asha is now the most recently used
        tokens.put("meena", "token-m"); // full: ravi, used longest ago, goes
        System.out.println("cached users: " + tokens.keySet());
    }
}
