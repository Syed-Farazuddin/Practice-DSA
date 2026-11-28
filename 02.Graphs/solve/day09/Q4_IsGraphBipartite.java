package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q4 · Is Graph Bipartite? · Medium
 * https://leetcode.com/problems/is-graph-bipartite/
 *
 * graph[i] lists the neighbours of node i (undirected). Can the nodes be split into two groups so
 * that every edge goes between the groups?
 *
 * Hint (only after 25 min stuck): Colour with BFS/DFS: neighbours must get the opposite colour.
 * The graph may be disconnected.
 */
public class Q4_IsGraphBipartite {

    public boolean isBipartite(int[][] graph) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_IsGraphBipartite();
        check(() -> s.isBipartite(new int[][] {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}), false, "has a triangle");
        check(() -> s.isBipartite(new int[][] {{1, 3}, {0, 2}, {1, 3}, {0, 2}}), true, "square");
        summary();
    }
}
