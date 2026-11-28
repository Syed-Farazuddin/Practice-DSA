package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Minimum Cost to Make at Least One Valid Path in a Grid · Hard
 * https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/
 *
 * Each cell points right (1), left (2), down (3) or up (4). Changing a cell's sign costs 1. Return
 * the minimum cost to make a path from top-left to bottom-right.
 *
 * Hint (only after 25 min stuck): 0-1 BFS: following the arrow costs 0 (push front), any other
 * direction costs 1 (push back).
 */
public class MinimumCostToMakeValidPath {

    public int minCost(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MinimumCostToMakeValidPath();
        check(() -> s.minCost(new int[][] {{1, 1, 1, 1}, {2, 2, 2, 2}, {1, 1, 1, 1}, {2, 2, 2, 2}}), 3, "zig-zag");
        check(() -> s.minCost(new int[][] {{1, 1, 3}, {3, 2, 2}, {1, 1, 4}}), 0, "already valid");
        check(() -> s.minCost(new int[][] {{1, 2}, {4, 3}}), 1, "one change");
        summary();
    }
}
