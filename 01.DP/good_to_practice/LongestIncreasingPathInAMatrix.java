package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Longest Increasing Path in a Matrix · Hard
 * https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
 *
 * Return the length of the longest strictly increasing path (moving up/down/left/right).
 *
 * Hint (only after 25 min stuck): DFS from every cell with memo: no visited set needed, because a
 * strictly increasing path cannot loop.
 */
public class LongestIncreasingPathInAMatrix {

    public int longestIncreasingPath(int[][] matrix) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new LongestIncreasingPathInAMatrix();
        check(() -> s.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}), 4, "1 → 2 → 6 → 9");
        check(() -> s.longestIncreasingPath(new int[][] {{3, 4, 5}, {3, 2, 6}, {2, 2, 1}}), 4, "3 → 4 → 5 → 6");
        check(() -> s.longestIncreasingPath(new int[][] {{1}}), 1, "1 x 1");
        summary();
    }
}
