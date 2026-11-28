package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q3 · Find Eventual Safe States · Medium
 * https://leetcode.com/problems/find-eventual-safe-states/
 *
 * A node is safe if every path starting from it ends at a terminal node (no outgoing edges).
 * Return all safe nodes in ascending order.
 *
 * Hint (only after 25 min stuck): Unsafe = on or leading into a cycle. DFS with 3 colours, or Kahn
 * on the reversed graph.
 */
public class Q3_FindEventualSafeStates {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_FindEventualSafeStates();
        check(() -> s.eventualSafeNodes(new int[][] {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}), list(2, 4, 5, 6), "example 1");
        check(() -> s.eventualSafeNodes(new int[][] {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}), list(4), "example 2");
        summary();
    }
}
