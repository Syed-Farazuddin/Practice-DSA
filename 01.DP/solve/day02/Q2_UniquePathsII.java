package solve.day02;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 2 · Q2 · Unique Paths II · Medium
 * https://leetcode.com/problems/unique-paths-ii/
 *
 * Same as Unique Paths, but grid[i][j] == 1 is an obstacle the robot can't step on.
 *
 * Example 1:
 *   Input:  grid = [[0,0,0],[0,1,0],[0,0,0]]
 *   Output: 2
 *   Why:    Only the two paths around the edge avoid the 1.
 *
 * Constraints:
 *   - 1 <= m, n <= 100
 *   - grid[i][j] is 0 or 1
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): An obstacle cell has 0 ways.
 */
public class  Q2_UniquePathsII {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int uniquePathsWithObstaclesRecursive(int[][] grid) {
        int m = grid.length;
        int n = 0;
        if(m != 0) n = grid[0].length;

        return helper(grid,m-1,n-1);
    }

    public int helper(int [][] grid, int i , int j){
       if(i < 0 || j < 0) return 0;
       if(grid[i][j] == 1) return 0;
       if(i == 0 && j == 0) return 1;

       int left = helper(grid, i -1 ,j);
       int down = helper(grid, i , j - 1);

       return left + down;
    }

    public int memoizedHelper(int [][] grid, int i , int j, int [][] dp){
        if(i < 0 || j < 0) return 0;
        if(grid[i][j] == 1) return dp[i][j] = 0;
        if(i == 0 && j == 0) return 1;

        int left = memoizedHelper(grid, i -1 ,j,dp);
        int down = memoizedHelper(grid, i , j - 1,dp);

        return dp[i][j] = left + down;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int uniquePathsWithObstaclesMemo(int[][] grid) {
        int m = grid.length;
        int n = 0;
        if(m != 0) n = grid[0].length;
        int [][] dp = new int[m][n];

        for(int [] a : dp) Arrays.fill(a,-1);

        return memoizedHelper(grid ,m -1 ,n -1,dp);
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int uniquePathsWithObstaclesTabulation(int[][] grid) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int uniquePathsWithObstaclesSpaceOptimized(int[][] grid) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_UniquePathsII();
        Check.section("Step 1 · Recursion");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}),
                2, "obstacle in the middle");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 1}, {0, 0}}), 1, "2 x 2");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{1}}), 0, "start is blocked");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0}}), 1, "1 x 1 open cell");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 0}, {0, 1}}), 0, "goal is blocked");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{1, 0}, {0, 0}}), 0, "start blocked in a bigger grid");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 0, 0, 0}}), 1, "single row, no obstacle");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 1, 0, 0}}), 0, "single row with an obstacle");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0}, {0}, {1}, {0}}), 0, "single column with an obstacle");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 1}, {1, 0}}), 0, "both routes blocked");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}}),
                1, "wall forces the path right");
        check(() -> s.uniquePathsWithObstaclesRecursive(new int[][] {{0, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 1}, {1, 0, 0, 0}}),
                3, "4 x 4 scattered obstacles");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}), 2, "obstacle in the middle");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 1}, {0, 0}}), 1, "2 x 2");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{1}}), 0, "start is blocked");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0}}), 1, "1 x 1 open cell");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 0}, {0, 1}}), 0, "goal is blocked");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{1, 0}, {0, 0}}), 0, "start blocked in a bigger grid");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 0, 0, 0}}), 1, "single row, no obstacle");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 1, 0, 0}}), 0, "single row with an obstacle");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0}, {0}, {1}, {0}}), 0, "single column with an obstacle");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 1}, {1, 0}}), 0, "both routes blocked");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}}),
                1, "wall forces the path right");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 1}, {1, 0, 0, 0}}),
                3, "4 x 4 scattered obstacles");
        check(() -> s.uniquePathsWithObstaclesMemo(new int[][] {{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}}),
                705432, "12 x 12 no obstacles");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}),
                2, "obstacle in the middle");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 1}, {0, 0}}), 1, "2 x 2");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{1}}), 0, "start is blocked");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0}}), 1, "1 x 1 open cell");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 0}, {0, 1}}), 0, "goal is blocked");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{1, 0}, {0, 0}}), 0, "start blocked in a bigger grid");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 0, 0, 0}}), 1, "single row, no obstacle");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 1, 0, 0}}), 0, "single row with an obstacle");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0}, {0}, {1}, {0}}), 0, "single column with an obstacle");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 1}, {1, 0}}), 0, "both routes blocked");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}}),
                1, "wall forces the path right");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 1}, {1, 0, 0, 0}}),
                3, "4 x 4 scattered obstacles");
        check(() -> s.uniquePathsWithObstaclesTabulation(new int[][] {{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}}),
                705432, "12 x 12 no obstacles");
        Check.section("Step 4 · Space optimization");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}),
                2, "obstacle in the middle");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 1}, {0, 0}}), 1, "2 x 2");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{1}}), 0, "start is blocked");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0}}), 1, "1 x 1 open cell");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 0}, {0, 1}}), 0, "goal is blocked");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{1, 0}, {0, 0}}), 0, "start blocked in a bigger grid");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 0, 0, 0}}), 1, "single row, no obstacle");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 1, 0, 0}}), 0, "single row with an obstacle");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0}, {0}, {1}, {0}}),
                0, "single column with an obstacle");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 1}, {1, 0}}), 0, "both routes blocked");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}}),
                1, "wall forces the path right");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 1}, {1, 0, 0, 0}}),
                3, "4 x 4 scattered obstacles");
        check(() -> s.uniquePathsWithObstaclesSpaceOptimized(new int[][] {{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}}),
                705432, "12 x 12 no obstacles");
        summary();
    }
}
