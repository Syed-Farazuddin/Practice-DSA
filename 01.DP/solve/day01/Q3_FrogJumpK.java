package solve.day01;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 1 · Q3 · Frog Jump with K Distances · Medium
 * https://www.geeksforgeeks.org/problems/minimal-cost/1
 *
 * Same as Frog Jump, but from stair i the frog can jump to any of i+1, i+2, ..., i+k. A jump from
 * i to j costs |heights[i] - heights[j]|. Return the minimum total cost to reach stair n-1.
 *
 * Example 1:
 *   Input:  heights = [10,30,40,50,20], k = 3
 *   Output: 30
 *   Why:    0→1 costs 20, then 1→4 costs |30-20| = 10. Total 30.
 *
 * Example 2:
 *   Input:  heights = [10,20,10], k = 1
 *   Output: 20
 *   Why:    k = 1: every stair must be visited. 10 + 10 = 20.
 *
 * Constraints:
 *   - 1 <= n <= 10000
 *   - 1 <= k <= 100
 *   - 1 <= heights[i] <= 10000
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Same as Frog Jump with a loop over the last k stairs. Space
 * optimization doesn't apply cleanly: for step 4, keep only the last k values (or explain why the
 * full array is needed).
 */
public class Q3_FrogJumpK {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int minCostRecursive(int[] heights, int k) {
        // TODO
        if(heights.length <= 1) return 0;
        return recursiveSolution(heights,k, 0);
    }

    public int recursiveSolution(int []a, int k, int i){
        if(i == a.length - 1) return 0;
        if(i >= a.length) return Integer.MAX_VALUE;

        int min = Integer.MAX_VALUE;
        for(int j = 1; j <= k ; j++) {
            int curr = Integer.MAX_VALUE;
            if(i + j < a.length) {
                curr = recursiveSolution(a,k,i+j) + Math.abs(a[i] - a[i + j]);
            }
            min = Math.min(curr, min);
        }

        return min;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int minCostMemo(int[] heights, int k) {

        int [] dp = new int[heights.length];
        Arrays.fill(dp,-1);
        return   memoizedSolution(heights,dp,k,0);
    }


    public int memoizedSolution(int [] a, int [] dp, int k, int i){
        if(i == a.length - 1) return 0;
        if(i >= a.length) return Integer.MAX_VALUE;
        if(dp[i] != -1) return dp[i];

        int min = Integer.MAX_VALUE;
        for(int j = 1; j <= k ; j++) {
            int curr = Integer.MAX_VALUE;
            if(i + j < a.length) {
                curr = recursiveSolution(a,k,i+j) + Math.abs(a[i] - a[i + j]);
            }
            min = Math.min(curr, min);
        }

        return dp[i] = min;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int minCostTabulation(int[] heights, int k) {

        int[] dp = new int[heights.length];

        if (heights.length <= 1) return 0;

        dp[0] = 0;

        for (int i = 1; i < heights.length; i++) {

            int curr = Integer.MAX_VALUE;

            for (int j = 1; j <= k; j++) {

                if (i - j >= 0) {

                    int jumpCost = dp[i - j] +
                            Math.abs(heights[i] - heights[i - j]);

                    curr = Math.min(curr, jumpCost);
                }
            }

            dp[i] = curr;
        }

        return dp[heights.length - 1];
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int minCostSpaceOptimized(int[] heights, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_FrogJumpK();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.minCostRecursive(new int[] {10, 30, 40, 50, 20}, 3), 30, "[10,30,40,50,20], 3");
        check(() -> s.minCostRecursive(new int[] {10, 20, 10}, 1), 20, "[10,20,10], 1");
        check(() -> s.minCostRecursive(new int[] {5}, 3), 0, "one stair → 0");
        check(() -> s.minCostRecursive(new int[] {10, 20, 10}, 2), 0, "k = 2: jump straight over the middle");
        check(() -> s.minCostRecursive(new int[] {10, 30, 40, 50, 20}, 4), 10, "k reaches the last stair in one jump");
        check(() -> s.minCostRecursive(new int[] {10, 30, 40, 50, 20}, 100), 10, "k much bigger than n");
        check(() -> s.minCostRecursive(new int[] {40, 10, 20, 70, 80, 10, 20, 70, 80, 60}, 4), 40, "10 stairs, k = 4");
        check(() -> s.minCostRecursive(new int[] {4, 4, 4, 4}, 2), 0, "all equal → 0");
        check(() -> s.minCostRecursive(new int[] {1, 5, 1, 5, 1, 5, 1}, 1), 24, "k = 1 zig-zag: pay every step");
        check(() -> s.minCostRecursive(new int[] {1, 5, 1, 5, 1, 5, 1}, 2), 0, "k = 2 zig-zag: hop over every peak");
        check(() -> s.minCostRecursive(rand(20, 1, 100, 3), 3), 197, "20 random stairs, k = 3");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.minCostMemo(new int[] {10, 30, 40, 50, 20}, 3), 30, "[10,30,40,50,20], 3");
        check(() -> s.minCostMemo(new int[] {10, 20, 10}, 1), 20, "[10,20,10], 1");
        check(() -> s.minCostMemo(new int[] {5}, 3), 0, "one stair → 0");
        check(() -> s.minCostMemo(new int[] {10, 20, 10}, 2), 0, "k = 2: jump straight over the middle");
        check(() -> s.minCostMemo(new int[] {10, 30, 40, 50, 20}, 4), 10, "k reaches the last stair in one jump");
        check(() -> s.minCostMemo(new int[] {10, 30, 40, 50, 20}, 100), 10, "k much bigger than n");
        check(() -> s.minCostMemo(new int[] {40, 10, 20, 70, 80, 10, 20, 70, 80, 60}, 4), 40, "10 stairs, k = 4");
        check(() -> s.minCostMemo(new int[] {4, 4, 4, 4}, 2), 0, "all equal → 0");
        check(() -> s.minCostMemo(new int[] {1, 5, 1, 5, 1, 5, 1}, 1), 24, "k = 1 zig-zag: pay every step");
        check(() -> s.minCostMemo(new int[] {1, 5, 1, 5, 1, 5, 1}, 2), 0, "k = 2 zig-zag: hop over every peak");
        check(() -> s.minCostMemo(rand(20, 1, 100, 3), 3), 197, "20 random stairs, k = 3");
        check(() -> s.minCostMemo(rand(10000, 1, 10000, 5), 100), 7981, "10000 stairs, k = 100");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.minCostTabulation(new int[] {10, 30, 40, 50, 20}, 3), 30, "[10,30,40,50,20], 3");
        check(() -> s.minCostTabulation(new int[] {10, 20, 10}, 1), 20, "[10,20,10], 1");
        check(() -> s.minCostTabulation(new int[] {5}, 3), 0, "one stair → 0");
        check(() -> s.minCostTabulation(new int[] {10, 20, 10}, 2), 0, "k = 2: jump straight over the middle");
        check(() -> s.minCostTabulation(new int[] {10, 30, 40, 50, 20}, 4), 10, "k reaches the last stair in one jump");
        check(() -> s.minCostTabulation(new int[] {10, 30, 40, 50, 20}, 100), 10, "k much bigger than n");
        check(() -> s.minCostTabulation(new int[] {40, 10, 20, 70, 80, 10, 20, 70, 80, 60}, 4), 40, "10 stairs, k = 4");
        check(() -> s.minCostTabulation(new int[] {4, 4, 4, 4}, 2), 0, "all equal → 0");
        check(() -> s.minCostTabulation(new int[] {1, 5, 1, 5, 1, 5, 1}, 1), 24, "k = 1 zig-zag: pay every step");
        check(() -> s.minCostTabulation(new int[] {1, 5, 1, 5, 1, 5, 1}, 2), 0, "k = 2 zig-zag: hop over every peak");
        check(() -> s.minCostTabulation(rand(20, 1, 100, 3), 3), 197, "20 random stairs, k = 3");
        check(() -> s.minCostTabulation(rand(10000, 1, 10000, 5), 100), 7981, "10000 stairs, k = 100");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 30, 40, 50, 20}, 3), 30, "[10,30,40,50,20], 3");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 20, 10}, 1), 20, "[10,20,10], 1");
        check(() -> s.minCostSpaceOptimized(new int[] {5}, 3), 0, "one stair → 0");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 20, 10}, 2), 0, "k = 2: jump straight over the middle");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 30, 40, 50, 20}, 4), 10, "k reaches the last stair in one jump");
        check(() -> s.minCostSpaceOptimized(new int[] {10, 30, 40, 50, 20}, 100), 10, "k much bigger than n");
        check(() -> s.minCostSpaceOptimized(new int[] {40, 10, 20, 70, 80, 10, 20, 70, 80, 60}, 4), 40, "10 stairs, k = 4");
        check(() -> s.minCostSpaceOptimized(new int[] {4, 4, 4, 4}, 2), 0, "all equal → 0");
        check(() -> s.minCostSpaceOptimized(new int[] {1, 5, 1, 5, 1, 5, 1}, 1), 24, "k = 1 zig-zag: pay every step");
        check(() -> s.minCostSpaceOptimized(new int[] {1, 5, 1, 5, 1, 5, 1}, 2), 0, "k = 2 zig-zag: hop over every peak");
        check(() -> s.minCostSpaceOptimized(rand(20, 1, 100, 3), 3), 197, "20 random stairs, k = 3");
        check(() -> s.minCostSpaceOptimized(rand(10000, 1, 10000, 5), 100), 7981, "10000 stairs, k = 100");
        summary();
    }
}
