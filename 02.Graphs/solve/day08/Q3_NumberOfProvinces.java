package solve.day08;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 8 · Q3 · Number of Provinces · Medium
 * https://leetcode.com/problems/number-of-provinces/
 *
 * isConnected[i][j] == 1 means city i and city j are directly connected. A province is a group of
 * directly or indirectly connected cities. Return the number of provinces.
 *
 * Hint (only after 25 min stuck): Count how many times you start a new DFS from an unvisited city.
 * This is an adjacency matrix.
 */
public class Q3_NumberOfProvinces {

    public int findCircleNum(int[][] isConnected) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_NumberOfProvinces();
        check(() -> s.findCircleNum(new int[][] {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}), 2, "two provinces");
        check(() -> s.findCircleNum(new int[][] {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}), 3, "no connections");
        summary();
    }
}
