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
 * Example 1:
 *   Input:  points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 *   Output: 20
 *
 * Example 2:
 *   Input:  points = [[3,12],[-2,5],[-4,1]]
 *   Output: 18
 *
 * Constraints:
 *   - 1 <= points.length <= 1000
 *   - -10^6 <= x, y <= 10^6
 *   - all points are distinct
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
        check(() -> s.minCostConnectPoints(new int[][] {{0, 0}}), 0, "one point → 0");
        check(() -> s.minCostConnectPoints(new int[][] {{0, 0}, {1, 1}}), 2, "two points");
        check(() -> s.minCostConnectPoints(new int[][] {{-1000000, -1000000}, {1000000, 1000000}}),
                4000000, "far apart (4·10^6 still fits in int)");
        check(() -> s.minCostConnectPoints(new int[][] {{0, 0}, {1, 0}, {2, 0}, {3, 0}}), 3, "points on a line");
        check(() -> s.minCostConnectPoints(new int[][] {{0, 0}, {0, 1}, {1, 0}, {1, 1}}), 3, "unit square");
        check(() -> s.minCostConnectPoints(new int[][] {{2, -3}, {-17, -8}, {13, 8}, {-17, -15}}), 53, "4 points with negatives");
        check(() -> s.minCostConnectPoints(randGrid(1000, 2, -1000000, 1000000, 4)),
                52672014, "1000 random points (O(n^2) Prim is fine, O(n^2 log n) Kruskal too)");
        summary();
    }
}
