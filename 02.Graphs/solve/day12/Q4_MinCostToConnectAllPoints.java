package solve.day12;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 12 · Q4 · Min Cost to Connect All Points · Medium
 * https://leetcode.com/problems/min-cost-to-connect-all-points/
 *
 * Connecting two points costs their Manhattan distance. Return the minimum cost to connect all
 * points.
 *
 * Hint (only after 25 min stuck): Minimum spanning tree on a complete graph.
 */
public class Q4_MinCostToConnectAllPoints {

    public int minCostConnectPoints(int[][] points) {
        // TODO: solve it with Prim, then again with Kruskal
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_MinCostToConnectAllPoints();
        check(() -> s.minCostConnectPoints(new int[][] {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}), 20, "5 points");
        check(() -> s.minCostConnectPoints(new int[][] {{3, 12}, {-2, 5}, {-4, 1}}), 18, "3 points");
        summary();
    }
}
