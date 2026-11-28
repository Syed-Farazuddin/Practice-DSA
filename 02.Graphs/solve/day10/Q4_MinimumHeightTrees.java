package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q4 · Minimum Height Trees · Medium
 * https://leetcode.com/problems/minimum-height-trees/
 *
 * A tree has n nodes. Return every node that, chosen as the root, gives the minimum height.
 *
 * Hint (only after 25 min stuck): Peel leaves layer by layer (like Kahn with degree 1). The last 1
 * or 2 nodes are the answer.
 */
public class Q4_MinimumHeightTrees {

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_MinimumHeightTrees();
        checkUnordered(() -> s.findMinHeightTrees(4, new int[][] {{1, 0}, {1, 2}, {1, 3}}), list(1), "star");
        checkUnordered(() -> s.findMinHeightTrees(6, new int[][] {{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}}),
                list(3, 4), "two centres");
        checkUnordered(() -> s.findMinHeightTrees(1, new int[][] {}), list(0), "one node");
        summary();
    }
}
