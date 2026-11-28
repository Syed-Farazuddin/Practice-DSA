package solve.day12;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 12 · Q1 · Redundant Connection · Medium
 * https://leetcode.com/problems/redundant-connection/
 *
 * A tree with one extra edge added. Return the edge that can be removed to leave a tree (if
 * several, the one that appears last in the input).
 *
 * Hint (only after 25 min stuck): Union-Find: the first edge whose two ends are already in the
 * same set.
 */
public class Q1_RedundantConnection {

    public int[] findRedundantConnection(int[][] edges) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_RedundantConnection();
        check(() -> s.findRedundantConnection(new int[][] {{1, 2}, {1, 3}, {2, 3}}), new int[] {2, 3}, "triangle");
        check(() -> s.findRedundantConnection(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}), new int[] {1, 4}, "square");
        summary();
    }
}
