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
 * Example 1:
 *   Input:  grid = [[1,3,1],[1,5,1],[4,2,1]]
 *   Output: 7
 *   Why:    1 → 3 → 1 → 1 → 1 = 7.
 *
 * Example 2:
 *   Input:  grid = [[1,2,3],[4,5,6]]
 *   Output: 12
 *   Why:    1 → 2 → 3 → 6 = 12.
 *
 * Constraints:
 *   - 1 <= m, n <= 200
 *   - 0 <= grid[i][j] <= 200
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
        int m = grid.length;
        int n = 0;
        if(m != 0) n = grid[0].length;

        return helper(grid,m-1,n-1);
    }

    public int helper(int [][] grid, int i , int j){
        if (i < 0 || j < 0) return Integer.MAX_VALUE;   // out of grid: never pick this
        if(i == 0 && j == 0) return grid[i][j];

        int left =  helper(grid, i -1 ,j);
        int down =  helper(grid, i , j - 1);

        return grid[i][j] +Math.min(left , down);
    }

    public int recursionHelper(int [][] grid, int i , int j , int [][] dp){
        if (i < 0 || j < 0) return Integer.MAX_VALUE;   // out of grid: never pick this
        if(i == 0 && j == 0) return grid[i][j];
        if(dp[i][j] != -1) return dp[i][j];

        int left =  recursionHelper(grid, i -1 ,j,dp);
        int down =  recursionHelper(grid, i , j - 1,dp);

        return dp[i][j] = grid[i][j] +Math.min(left , down);
    }


    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int minPathSumMemo(int[][] grid) {
        int m = grid.length;
        int n = grid.length > 0 ? grid[0].length : 0;
        int [][] dp = new int[m][n];

        for(int [] d : dp) Arrays.fill(d,-1);
        return recursionHelper(grid, m - 1, n - 1, dp);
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
        Check.section("Step 1 · Recursion");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        check(() -> s.minPathSumRecursive(new int[][] {{5}}), 5, "1 x 1: just that cell");
        check(() -> s.minPathSumRecursive(new int[][] {{0}}), 0, "1 x 1 zero");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 2, 3, 4}}), 10, "single row: sum of the row");
        check(() -> s.minPathSumRecursive(new int[][] {{1}, {2}, {3}}), 6, "single column: sum of the column");
        check(() -> s.minPathSumRecursive(new int[][] {{0, 0}, {0, 0}}), 0, "all zeros");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 100, 1}, {1, 100, 1}, {1, 1, 1}}),
                5, "go down the left, then across the bottom");
        check(() -> s.minPathSumRecursive(new int[][] {{1, 1, 1}, {100, 100, 1}, {100, 100, 1}}),
                5, "go across the top, then down the right");
        check(() -> s.minPathSumRecursive(new int[][] {{9, 1, 4, 8}, {6, 2, 7, 3}, {5, 3, 1, 9}}), 25, "3 x 4");
        check(() -> s.minPathSumRecursive(new int[][] {{200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}}),
                1400, "all max values");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.minPathSumMemo(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumMemo(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        check(() -> s.minPathSumMemo(new int[][] {{5}}), 5, "1 x 1: just that cell");
        check(() -> s.minPathSumMemo(new int[][] {{0}}), 0, "1 x 1 zero");
        check(() -> s.minPathSumMemo(new int[][] {{1, 2, 3, 4}}), 10, "single row: sum of the row");
        check(() -> s.minPathSumMemo(new int[][] {{1}, {2}, {3}}), 6, "single column: sum of the column");
        check(() -> s.minPathSumMemo(new int[][] {{0, 0}, {0, 0}}), 0, "all zeros");
        check(() -> s.minPathSumMemo(new int[][] {{1, 100, 1}, {1, 100, 1}, {1, 1, 1}}),
                5, "go down the left, then across the bottom");
        check(() -> s.minPathSumMemo(new int[][] {{1, 1, 1}, {100, 100, 1}, {100, 100, 1}}),
                5, "go across the top, then down the right");
        check(() -> s.minPathSumMemo(new int[][] {{9, 1, 4, 8}, {6, 2, 7, 3}, {5, 3, 1, 9}}), 25, "3 x 4");
        check(() -> s.minPathSumMemo(new int[][] {{200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}}),
                1400, "all max values");
        check(() -> s.minPathSumMemo(new int[][] {{0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9}, {7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6}, {4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3}, {1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0}, {8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7}, {5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4}, {2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1}, {9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8}, {6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5}, {3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2}, {0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9}, {7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6}, {4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3}, {1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0}}),
                39, "14 x 14");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        check(() -> s.minPathSumTabulation(new int[][] {{5}}), 5, "1 x 1: just that cell");
        check(() -> s.minPathSumTabulation(new int[][] {{0}}), 0, "1 x 1 zero");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 2, 3, 4}}), 10, "single row: sum of the row");
        check(() -> s.minPathSumTabulation(new int[][] {{1}, {2}, {3}}), 6, "single column: sum of the column");
        check(() -> s.minPathSumTabulation(new int[][] {{0, 0}, {0, 0}}), 0, "all zeros");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 100, 1}, {1, 100, 1}, {1, 1, 1}}),
                5, "go down the left, then across the bottom");
        check(() -> s.minPathSumTabulation(new int[][] {{1, 1, 1}, {100, 100, 1}, {100, 100, 1}}),
                5, "go across the top, then down the right");
        check(() -> s.minPathSumTabulation(new int[][] {{9, 1, 4, 8}, {6, 2, 7, 3}, {5, 3, 1, 9}}), 25, "3 x 4");
        check(() -> s.minPathSumTabulation(new int[][] {{200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}}),
                1400, "all max values");
        check(() -> s.minPathSumTabulation(new int[][] {{0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9}, {7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6}, {4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3}, {1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0}, {8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7}, {5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4}, {2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1}, {9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8}, {6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5}, {3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2}, {0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9}, {7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6}, {4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3}, {1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0}}),
                39, "14 x 14");
        Check.section("Step 4 · Space optimization");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "3 x 3");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 2, 3}, {4, 5, 6}}), 12, "2 x 3");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{5}}), 5, "1 x 1: just that cell");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{0}}), 0, "1 x 1 zero");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 2, 3, 4}}), 10, "single row: sum of the row");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1}, {2}, {3}}), 6, "single column: sum of the column");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{0, 0}, {0, 0}}), 0, "all zeros");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 100, 1}, {1, 100, 1}, {1, 1, 1}}),
                5, "go down the left, then across the bottom");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{1, 1, 1}, {100, 100, 1}, {100, 100, 1}}),
                5, "go across the top, then down the right");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{9, 1, 4, 8}, {6, 2, 7, 3}, {5, 3, 1, 9}}), 25, "3 x 4");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}, {200, 200, 200, 200}}),
                1400, "all max values");
        check(() -> s.minPathSumSpaceOptimized(new int[][] {{0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9}, {7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6}, {4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3}, {1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0}, {8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7}, {5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4}, {2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1}, {9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5, 8}, {6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2, 5}, {3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9, 2}, {0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6, 9}, {7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3, 6}, {4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0, 3}, {1, 4, 7, 0, 3, 6, 9, 2, 5, 8, 1, 4, 7, 0}}),
                39, "14 x 14");
        summary();
    }
}
