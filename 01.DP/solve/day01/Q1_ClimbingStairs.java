package solve.day01;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 1 · Q1 · Climbing Stairs · Easy
 * https://leetcode.com/problems/climbing-stairs/
 *
 * You climb a staircase of n steps, 1 or 2 steps at a time. In how many distinct ways can you
 * reach the top?
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): ways(n) = ways(n-1) + ways(n-2). It is Fibonacci.
 */
public class Q1_ClimbingStairs {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.

    public int climbStairsRecursive(int n) {
        if(n == 0) return 1;
        if(n < 0) return 0;

        int oneStep = climbStairsRecursive(n - 1);
        int twoSteps = climbStairsRecursive(n-2);

        return oneStep + twoSteps;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int climbStairsMemo(int n) {
        // TODO
        int [] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return memoizedSolution(n,dp);
    }

    public int memoizedSolution(int n , int [] dp){
        if(n < 0) return 0;
        if(n == 0) return 1;

        if(dp[n] != -1) return dp[n];

     int oneStep = memoizedSolution(n -1  , dp);
     int twoSteps = memoizedSolution(n - 2, dp);
     return dp[n] = oneStep + twoSteps;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int climbStairsTabulation(int n) {
        // TODO

        int [] dp = new int[n+1];
        Arrays.fill(dp,-1);
        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2; i < n + 1; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int climbStairsSpaceOptimized(int n) {
        int first = 1;
        int second= 1;

        for(int i = 2; i < n + 1; i++){
            int temp = first + second;
            first = second;
            second = temp;
        }
        return second;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ClimbingStairs();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.climbStairsRecursive(2), 2, "n = 2");
        check(() -> s.climbStairsRecursive(3), 3, "n = 3");
        check(() -> s.climbStairsRecursive(5), 8, "n = 5");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.climbStairsMemo(2), 2, "n = 2");
        check(() -> s.climbStairsMemo(3), 3, "n = 3");
        check(() -> s.climbStairsMemo(5), 8, "n = 5");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.climbStairsTabulation(2), 2, "n = 2");
        check(() -> s.climbStairsTabulation(3), 3, "n = 3");
        check(() -> s.climbStairsTabulation(5), 8, "n = 5");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.climbStairsSpaceOptimized(2), 2, "n = 2");
        check(() -> s.climbStairsSpaceOptimized(3), 3, "n = 3");
        check(() -> s.climbStairsSpaceOptimized(5), 8, "n = 5");
        summary();
    }
}
