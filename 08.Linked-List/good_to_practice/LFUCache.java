package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · LFU Cache · Hard
 * https://leetcode.com/problems/lfu-cache/
 *
 * Like LRU Cache, but evict the least FREQUENTLY used key; ties go to the least recently used.
 * O(1).
 *
 * Hint (only after 25 min stuck): Map key → node, map frequency → doubly linked list, and track
 * the current min frequency.
 */
public class LFUCache {

    public LFUCache(int capacity) {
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
        var cache = new LFUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        check(() -> cache.get(1), 1, "get(1) → 1");
        cache.put(3, 3);
        check(() -> cache.get(2), -1, "2 was least frequent");
        check(() -> cache.get(3), 3, "get(3) → 3");
        cache.put(4, 4);
        check(() -> cache.get(1), -1, "1 was least recently used among ties");
        check(() -> cache.get(3), 3, "get(3) → 3");
        check(() -> cache.get(4), 4, "get(4) → 4");
        summary();
    }
}
