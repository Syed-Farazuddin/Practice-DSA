package solve.day02;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 2 · Q3 · Minimum Path Sum · Medium
 * https://leetcode.com/problems/minimum-path-sum/
 *
 * Find the path from top-left to bottom-right (moving only right or down) with the smallest sum of
 * numbers.
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): f(i, j) = grid[i][j] + min(f(i-1, j), f(i, j-1)). Out of the
 * grid = a huge value.
 */
public class Q3_MinimumPathSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int minPathSumRecursive(int[][] grid) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int minPathSumMemo(int[][] grid) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int minPathSumTabulation(int[][] grid) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int minPathSumSpaceOptimized(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_MinimumPathSum();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.minPathSumMemo(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumMemo(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        summary();
    }
}
