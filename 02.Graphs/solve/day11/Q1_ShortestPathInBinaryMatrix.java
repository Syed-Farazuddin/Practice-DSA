package solve.day11;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 11 · Q1 · Shortest Path in Binary Matrix · Medium
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 *
 * Return the length (in cells) of the shortest path of 0s from top-left to bottom-right, moving in
 * 8 directions, or -1 if none exists.
 *
 * Hint (only after 25 min stuck): Unweighted shortest path = plain BFS.
 */
public class Q1_ShortestPathInBinaryMatrix {

    public int shortestPathBinaryMatrix(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ShortestPathInBinaryMatrix();
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 1}, {1, 0}}), 2, "diagonal");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}), 4, "around the wall");
        check(() -> s.shortestPathBinaryMatrix(new int[][] {{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}), -1, "start blocked");
        summary();
    }
}
