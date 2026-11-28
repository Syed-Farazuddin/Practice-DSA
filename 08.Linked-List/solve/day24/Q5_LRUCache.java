package solve.day24;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 24 · Q5 · LRU Cache · Medium
 * https://leetcode.com/problems/lru-cache/
 *
 * A cache with fixed capacity: get(key) returns the value or -1; put(key, value) inserts or
 * updates and evicts the least recently used key when full. Both O(1).
 *
 * Hint (only after 25 min stuck): HashMap<key, node> + your own doubly linked list (most recent at
 * the head). Don't use LinkedHashMap.
 */
public class Q5_LRUCache {

    public Q5_LRUCache(int capacity) {
        // TODO
    }

    public int get(int key) {
        // TODO
        return -1;
    }

    public void put(int key, int value) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var cache = new Q5_LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        check(() -> cache.get(1), 1, "get(1) → 1");
        cache.put(3, 3);
        check(() -> cache.get(2), -1, "2 was evicted");
        cache.put(4, 4);
        check(() -> cache.get(1), -1, "1 was evicted");
        check(() -> cache.get(3), 3, "get(3) → 3");
        check(() -> cache.get(4), 4, "get(4) → 4");
        summary();
    }
}
