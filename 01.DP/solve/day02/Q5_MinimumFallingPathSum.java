package solve.day02;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 2 · Q5 · Minimum Falling Path Sum · Medium
 * https://leetcode.com/problems/minimum-falling-path-sum/
 *
 * Start anywhere in the first row and move down one row at a time, to the cell straight below or
 * diagonally left/right. Return the minimum sum of a falling path.
 *
 * Example 1:
 *   Input:  matrix = [[2,1,3],[6,5,4],[7,8,9]]
 *   Output: 13
 *   Why:    1 → 5 → 7 or 1 → 4 → 8, both 13.
 *
 * Example 2:
 *   Input:  matrix = [[-19,57],[-40,-5]]
 *   Output: -59
 *   Why:    -19 → -40 = -59.
 *
 * Constraints:
 *   - n == matrix.length == matrix[i].length
 *   - 1 <= n <= 100
 *   - -100 <= matrix[i][j] <= 100
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Variable start and variable end: try every start column in row 0
 * and take the min.
 */
public class Q5_MinimumFallingPathSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int minFallingPathSumRecursive(int[][] matrix) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int minFallingPathSumMemo(int[][] matrix) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int minFallingPathSumTabulation(int[][] matrix) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int minFallingPathSumSpaceOptimized(int[][] matrix) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_MinimumFallingPathSum();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{7}}), 7, "1 x 1");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{-7}}), -7, "1 x 1 negative");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{1, 2}, {3, 4}}), 4, "2 x 2 positives");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{100, -100, 100}, {-100, 100, 100}, {100, 100, -100}}),
                -100, "the diagonal jump matters");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}), 3, "all equal");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{1, 99, 99}, {99, 99, 1}, {99, 1, 99}}),
                101, "can not jump two columns: 1 → ? → ?");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}}),
                -400, "all -100");
        check(() -> s.minFallingPathSumRecursive(new int[][] {{17, 82}, {1, -44}}), -27, "[[17,82],[1,-44]]");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.minFallingPathSumMemo(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumMemo(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        check(() -> s.minFallingPathSumMemo(new int[][] {{7}}), 7, "1 x 1");
        check(() -> s.minFallingPathSumMemo(new int[][] {{-7}}), -7, "1 x 1 negative");
        check(() -> s.minFallingPathSumMemo(new int[][] {{1, 2}, {3, 4}}), 4, "2 x 2 positives");
        check(() -> s.minFallingPathSumMemo(new int[][] {{100, -100, 100}, {-100, 100, 100}, {100, 100, -100}}),
                -100, "the diagonal jump matters");
        check(() -> s.minFallingPathSumMemo(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}), 3, "all equal");
        check(() -> s.minFallingPathSumMemo(new int[][] {{1, 99, 99}, {99, 99, 1}, {99, 1, 99}}),
                101, "can not jump two columns: 1 → ? → ?");
        check(() -> s.minFallingPathSumMemo(new int[][] {{-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}}),
                -400, "all -100");
        check(() -> s.minFallingPathSumMemo(new int[][] {{17, 82}, {1, -44}}), -27, "[[17,82],[1,-44]]");
        check(() -> s.minFallingPathSumMemo(new int[][] {{-100, -89, -78, -67, -56, -45, -34, -23, -12, -1}, {-63, -52, -41, -30, -19, -8, 3, 14, 25, 36}, {-26, -15, -4, 7, 18, 29, 40, 51, 62, 73}, {11, 22, 33, 44, 55, 66, 77, 88, 99, -91}, {48, 59, 70, 81, 92, -98, -87, -76, -65, -54}, {85, 96, -94, -83, -72, -61, -50, -39, -28, -17}, {-79, -68, -57, -46, -35, -24, -13, -2, 9, 20}, {-42, -31, -20, -9, 2, 13, 24, 35, 46, 57}, {-5, 6, 17, 28, 39, 50, 61, 72, 83, 94}, {32, 43, 54, 65, 76, 87, 98, -92, -81, -70}}),
                -296, "10 x 10");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{7}}), 7, "1 x 1");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{-7}}), -7, "1 x 1 negative");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{1, 2}, {3, 4}}), 4, "2 x 2 positives");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{100, -100, 100}, {-100, 100, 100}, {100, 100, -100}}),
                -100, "the diagonal jump matters");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}), 3, "all equal");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{1, 99, 99}, {99, 99, 1}, {99, 1, 99}}),
                101, "can not jump two columns: 1 → ? → ?");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}}),
                -400, "all -100");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{17, 82}, {1, -44}}), -27, "[[17,82],[1,-44]]");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{-100, -89, -78, -67, -56, -45, -34, -23, -12, -1}, {-63, -52, -41, -30, -19, -8, 3, 14, 25, 36}, {-26, -15, -4, 7, 18, 29, 40, 51, 62, 73}, {11, 22, 33, 44, 55, 66, 77, 88, 99, -91}, {48, 59, 70, 81, 92, -98, -87, -76, -65, -54}, {85, 96, -94, -83, -72, -61, -50, -39, -28, -17}, {-79, -68, -57, -46, -35, -24, -13, -2, 9, 20}, {-42, -31, -20, -9, 2, 13, 24, 35, 46, 57}, {-5, 6, 17, 28, 39, 50, 61, 72, 83, 94}, {32, 43, 54, 65, 76, 87, 98, -92, -81, -70}}),
                -296, "10 x 10");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{7}}), 7, "1 x 1");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{-7}}), -7, "1 x 1 negative");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{1, 2}, {3, 4}}), 4, "2 x 2 positives");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{100, -100, 100}, {-100, 100, 100}, {100, 100, -100}}),
                -100, "the diagonal jump matters");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}), 3, "all equal");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{1, 99, 99}, {99, 99, 1}, {99, 1, 99}}),
                101, "can not jump two columns: 1 → ? → ?");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}, {-100, -100, -100, -100}}),
                -400, "all -100");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{17, 82}, {1, -44}}), -27, "[[17,82],[1,-44]]");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{-100, -89, -78, -67, -56, -45, -34, -23, -12, -1}, {-63, -52, -41, -30, -19, -8, 3, 14, 25, 36}, {-26, -15, -4, 7, 18, 29, 40, 51, 62, 73}, {11, 22, 33, 44, 55, 66, 77, 88, 99, -91}, {48, 59, 70, 81, 92, -98, -87, -76, -65, -54}, {85, 96, -94, -83, -72, -61, -50, -39, -28, -17}, {-79, -68, -57, -46, -35, -24, -13, -2, 9, 20}, {-42, -31, -20, -9, 2, 13, 24, 35, 46, 57}, {-5, 6, 17, 28, 39, 50, 61, 72, 83, 94}, {32, 43, 54, 65, 76, 87, 98, -92, -81, -70}}),
                -296, "10 x 10");
        summary();
    }
}
