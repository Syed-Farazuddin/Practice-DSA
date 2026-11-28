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
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.minFallingPathSumMemo(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumMemo(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumTabulation(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}), 13, "3 x 3");
        check(() -> s.minFallingPathSumSpaceOptimized(new int[][] {{-19, 57}, {-40, -5}}), -59, "2 x 2");
        summary();
    }
}
