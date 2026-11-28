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
 * Example 1:
 *   Input:  ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
 *           [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
 *   Output: [null, null, null, 1, null, -1, null, -1, 3, 4]
 *
 * Constraints:
 *   - 1 <= capacity <= 3000
 *   - 0 <= key <= 10^4, 0 <= value <= 10^5
 *   - at most 2 * 10^5 calls to get and put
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
        System.out.println("\n— LeetCode example —");
        {
            var cache = new Q5_LRUCache(2);
            cache.put(1, 1);
            cache.put(2, 2);
            check(() -> cache.get(1), 1, "get(1) → 1");
            cache.put(3, 3);
            check(() -> cache.get(2), -1, "get(2) → -1");
            cache.put(4, 4);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(3), 3, "get(3) → 3");
            check(() -> cache.get(4), 4, "get(4) → 4");
        }
        System.out.println("\n— capacity 1 —");
        {
            var cache = new Q5_LRUCache(1);
            cache.put(2, 1);
            check(() -> cache.get(2), 1, "get(2) → 1");
            cache.put(3, 2);
            check(() -> cache.get(2), -1, "get(2) → -1");
            check(() -> cache.get(3), 2, "get(3) → 2");
        }
        System.out.println("\n— get on an empty cache —");
        {
            var cache = new Q5_LRUCache(3);
            check(() -> cache.get(1), -1, "get(1) → -1");
        }
        System.out.println("\n— updating a key refreshes it and does not evict —");
        {
            var cache = new Q5_LRUCache(2);
            cache.put(1, 1);
            cache.put(2, 2);
            cache.put(1, 10);
            cache.put(3, 3);
            check(() -> cache.get(1), 10, "get(1) → 10");
            check(() -> cache.get(2), -1, "get(2) → -1");
            check(() -> cache.get(3), 3, "get(3) → 3");
        }
        System.out.println("\n— get refreshes recency —");
        {
            var cache = new Q5_LRUCache(2);
            cache.put(2, 1);
            cache.put(1, 1);
            cache.put(2, 3);
            cache.put(4, 1);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(2), 3, "get(2) → 3");
        }
        System.out.println("\n— a miss does not change the order —");
        {
            var cache = new Q5_LRUCache(2);
            cache.put(1, 1);
            cache.put(2, 2);
            check(() -> cache.get(9), -1, "get(9) → -1");
            cache.put(3, 3);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(2), 2, "get(2) → 2");
            check(() -> cache.get(3), 3, "get(3) → 3");
        }
        System.out.println("\n— value 0 is a real value, not 'missing' —");
        {
            var cache = new Q5_LRUCache(2);
            cache.put(1, 0);
            check(() -> cache.get(1), 0, "get(1) → 0");
            cache.put(0, 5);
            check(() -> cache.get(0), 5, "get(0) → 5");
        }
        System.out.println("\n— longer sequence —");
        {
            var cache = new Q5_LRUCache(3);
            cache.put(1, 1);
            cache.put(2, 2);
            cache.put(3, 3);
            cache.put(4, 4);
            check(() -> cache.get(4), 4, "get(4) → 4");
            check(() -> cache.get(3), 3, "get(3) → 3");
            check(() -> cache.get(2), 2, "get(2) → 2");
            check(() -> cache.get(1), -1, "get(1) → -1");
            cache.put(5, 5);
            check(() -> cache.get(1), -1, "get(1) → -1");
            check(() -> cache.get(2), 2, "get(2) → 2");
            check(() -> cache.get(3), 3, "get(3) → 3");
            check(() -> cache.get(4), -1, "get(4) → -1");
            check(() -> cache.get(5), 5, "get(5) → 5");
        }
        summary();
    }
}
