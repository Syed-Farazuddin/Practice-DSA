package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q2 · 01 Matrix · Medium
 * https://leetcode.com/problems/01-matrix/
 *
 * For every cell, return the distance to the nearest 0 (moving up/down/left/right).
 *
 * Example 1:
 *   Input:  mat = [[0,0,0],[0,1,0],[0,0,0]]
 *   Output: [[0,0,0],[0,1,0],[0,0,0]]
 *   Why:    The 1 is next to a 0, so its distance is 1.
 *
 * Example 2:
 *   Input:  mat = [[0,0,0],[0,1,0],[1,1,1]]
 *   Output: [[0,0,0],[0,1,0],[1,2,1]]
 *   Why:    The middle of the bottom row is two steps from the nearest 0.
 *
 * Constraints:
 *   - 1 <= m, n <= 10^4, m * n <= 10^4
 *   - mat[i][j] is 0 or 1
 *   - there is at least one 0
 *
 * Hint (only after 25 min stuck): Multi-source BFS starting from every 0 at once.
 */
public class Q2_ZeroOneMatrix {

    public int[][] updateMatrix(int[][] mat) {
        // TODO
        return mat;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_ZeroOneMatrix();
        check(() -> s.updateMatrix(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}),
                new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}, "one 1 in the middle");
        check(() -> s.updateMatrix(new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}),
                new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 2, 1}}, "bottom row");
        check(() -> s.updateMatrix(new int[][] {{0}}), new int[][] {{0}}, "1 x 1");
        check(() -> s.updateMatrix(new int[][] {{0, 1}}), new int[][] {{0, 1}}, "1 x 2");
        check(() -> s.updateMatrix(new int[][] {{1, 1, 1, 0}}), new int[][] {{3, 2, 1, 0}}, "single row, 0 at the end");
        check(() -> s.updateMatrix(new int[][] {{1}, {1}, {0}, {1}}), new int[][] {{2}, {1}, {0}, {1}}, "single column");
        check(() -> s.updateMatrix(new int[][] {{0, 0}, {0, 0}}), new int[][] {{0, 0}, {0, 0}}, "all zeros");
        check(() -> s.updateMatrix(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 0}}),
                new int[][] {{4, 3, 2}, {3, 2, 1}, {2, 1, 0}}, "only one 0, in the corner");
        check(() -> s.updateMatrix(new int[][] {{1, 0, 1, 1, 0, 0, 1, 0, 0, 1}, {0, 1, 1, 0, 1, 0, 1, 0, 1, 1}, {0, 0, 1, 0, 1, 0, 0, 1, 0, 0}, {1, 0, 1, 0, 1, 1, 1, 1, 1, 1}, {0, 1, 0, 1, 1, 0, 0, 0, 0, 1}, {0, 0, 1, 0, 1, 1, 1, 0, 1, 0}, {0, 1, 0, 1, 0, 1, 0, 0, 1, 1}, {1, 0, 0, 0, 1, 1, 1, 1, 0, 1}, {1, 1, 1, 1, 1, 1, 1, 0, 1, 0}, {1, 1, 1, 1, 0, 1, 0, 0, 1, 1}}),
                new int[][] {{1, 0, 1, 1, 0, 0, 1, 0, 0, 1}, {0, 1, 1, 0, 1, 0, 1, 0, 1, 1}, {0, 0, 1, 0, 1, 0, 0, 1, 0, 0}, {1, 0, 1, 0, 1, 1, 1, 1, 1, 1}, {0, 1, 0, 1, 1, 0, 0, 0, 0, 1}, {0, 0, 1, 0, 1, 1, 1, 0, 1, 0}, {0, 1, 0, 1, 0, 1, 0, 0, 1, 1}, {1, 0, 0, 0, 1, 2, 1, 1, 0, 1}, {2, 1, 1, 1, 1, 2, 1, 0, 1, 0}, {3, 2, 2, 1, 0, 1, 0, 0, 1, 1}}, "10 x 10");
        check(() -> s.updateMatrix(new int[][] {{1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 0}}),
                new int[][] {{10, 9, 8, 7, 6, 5}, {9, 8, 7, 6, 5, 4}, {8, 7, 6, 5, 4, 3}, {7, 6, 5, 4, 3, 2}, {6, 5, 4, 3, 2, 1}, {5, 4, 3, 2, 1, 0}}, "6 x 6, far corner");
        summary();
    }
}
