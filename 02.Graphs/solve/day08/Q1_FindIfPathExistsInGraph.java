package solve.day08;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 8 · Q1 · Find if Path Exists in Graph · Easy
 * https://leetcode.com/problems/find-if-path-exists-in-graph/
 *
 * An undirected graph has n nodes (0..n-1) and the given edges. Is there a path from source to
 * destination?
 *
 * Hint (only after 25 min stuck): Adjacency list + visited array. Start a BFS at source.
 */
public class Q1_FindIfPathExistsInGraph {

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // TODO: build an adjacency list, then BFS or DFS
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_FindIfPathExistsInGraph();
        check(() -> s.validPath(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}, 0, 2), true, "triangle");
        check(() -> s.validPath(6, new int[][] {{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}}, 0, 5), false, "two components");
        summary();
    }
}
