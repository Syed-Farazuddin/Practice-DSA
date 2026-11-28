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
 * Example 1:
 *   Input:  ["LFUCache", "put", "put", "get", "put", "get", "get", "put", "get", "get", "get"]
 *           [[2], [1, 1], [2, 2], [1], [3, 3], [2], [3], [4, 4], [1], [3], [4]]
 *   Output: [null, null, null, 1, null, -1, 3, null, -1, 3, 4]
 *
 * Constraints:
 *   - 1 <= capacity <= 10^4
 *   - 0 <= key <= 10^5, 0 <= value <= 10^9
 *   - at most 2 * 10^5 calls to get and put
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
        System.out.println("\n— LeetCode example —");
        {
            var cache = new LFUCache(2);
            cache.put(1, 1);
            cache.put(2, 2);
            check(() -> cache.get(1), 1, "get(1) → 1");
            cache.put(3, 3);
            check(() -> cache.get(2), -1, "get(2) → -1");
            check(() -> cache.get(3), 3, "get(3) → 3");
            cache.put(4, 4);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(3), 3, "get(3) → 3");
            check(() -> cache.get(4), 4, "get(4) → 4");
        }
        System.out.println("\n— capacity 1 —");
        {
            var cache = new LFUCache(1);
            cache.put(1, 1);
            check(() -> cache.get(1), 1, "get(1) → 1");
            cache.put(2, 2);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(2), 2, "get(2) → 2");
        }
        System.out.println("\n— get on an empty cache —");
        {
            var cache = new LFUCache(2);
            check(() -> cache.get(1), -1, "get(1) → -1");
        }
        System.out.println("\n— put on an existing key counts as a use —");
        {
            var cache = new LFUCache(2);
            cache.put(1, 1);
            cache.put(2, 2);
            cache.put(1, 10);
            cache.put(3, 3);
            check(() -> cache.get(1), 10, "get(1) → 10");
            check(() -> cache.get(2), -1, "get(2) → -1");
            check(() -> cache.get(3), 3, "get(3) → 3");
        }
        System.out.println("\n— frequency tie → evict the least recently used —");
        {
            var cache = new LFUCache(2);
            cache.put(1, 1);
            cache.put(2, 2);
            check(() -> cache.get(1), 1, "get(1) → 1");
            check(() -> cache.get(2), 2, "get(2) → 2");
            cache.put(3, 3);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(2), 2, "get(2) → 2");
            check(() -> cache.get(3), 3, "get(3) → 3");
        }
        System.out.println("\n— a new key starts at frequency 1 and is evicted first —");
        {
            var cache = new LFUCache(2);
            cache.put(1, 1);
            check(() -> cache.get(1), 1, "get(1) → 1");
            check(() -> cache.get(1), 1, "get(1) → 1");
            cache.put(2, 2);
            cache.put(3, 3);
            check(() -> cache.get(2), -1, "get(2) → -1");
            check(() -> cache.get(3), 3, "get(3) → 3");
            check(() -> cache.get(1), 1, "get(1) → 1");
        }
        System.out.println("\n— longer sequence —");
        {
            var cache = new LFUCache(3);
            cache.put(2, 2);
            cache.put(1, 1);
            check(() -> cache.get(2), 2, "get(2) → 2");
            check(() -> cache.get(1), 1, "get(1) → 1");
            check(() -> cache.get(2), 2, "get(2) → 2");
            cache.put(3, 3);
            cache.put(4, 4);
            check(() -> cache.get(3), -1, "get(3) → -1");
            check(() -> cache.get(2), 2, "get(2) → 2");
            check(() -> cache.get(1), 1, "get(1) → 1");
            check(() -> cache.get(4), 4, "get(4) → 4");
        }
        summary();
    }
}
