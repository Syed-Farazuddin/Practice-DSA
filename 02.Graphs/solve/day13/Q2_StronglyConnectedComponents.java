package solve.day13;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 13 · Q2 · Strongly Connected Components (Kosaraju) · Medium
 * https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1
 *
 * Count the strongly connected components of a directed graph with n nodes (0..n-1).
 *
 * Hint (only after 25 min stuck): 1) DFS and push nodes by finish time. 2) Reverse every edge. 3)
 * DFS in stack order; count the trees.
 */
public class Q2_StronglyConnectedComponents {

    public int kosaraju(int n, int[][] edges) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_StronglyConnectedComponents();
        check(() -> s.kosaraju(5, new int[][] {{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}), 3, "{0,1,2} {3} {4}");
        check(() -> s.kosaraju(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}), 1, "one cycle");
        summary();
    }
}
