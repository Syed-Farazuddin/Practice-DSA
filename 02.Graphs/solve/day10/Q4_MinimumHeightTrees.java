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
 * Example 1:
 *   Input:  n = 4, edges = [[1,0],[1,2],[1,3]]
 *   Output: [1]
 *   Why:    Rooting at 1 gives height 1. Any other root gives height 2.
 *
 * Constraints:
 *   - 1 <= n <= 2 * 10^4
 *   - edges.length == n - 1
 *   - the input is a tree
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
        checkUnordered(() -> s.findMinHeightTrees(2, new int[][] {{0, 1}}), list(0, 1), "two nodes: both are centres");
        checkUnordered(() -> s.findMinHeightTrees(3, new int[][] {{0, 1}, {1, 2}}), list(1), "path of 3");
        checkUnordered(() -> s.findMinHeightTrees(4, new int[][] {{0, 1}, {1, 2}, {2, 3}}), list(1, 2), "path of 4: two centres");
        checkUnordered(() -> s.findMinHeightTrees(7, new int[][] {{0, 1}, {1, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 6}}),
                list(1, 2), "7 nodes");
        checkUnordered(() -> s.findMinHeightTrees(5, new int[][] {{0, 1}, {0, 2}, {0, 3}, {3, 4}}), list(0, 3), "one long arm");
        checkUnordered(() -> s.findMinHeightTrees(10, new int[][] {{0, 3}, {1, 3}, {2, 3}, {4, 3}, {5, 4}, {5, 6}, {5, 7}, {6, 8}, {8, 9}}),
                list(5), "10 nodes");
        checkUnordered(() -> s.findMinHeightTrees(20000, chain(20000)),
                list(9999, 10000), "path of 20000 nodes (O(n^2) is too slow)");
        summary();
    }
}
