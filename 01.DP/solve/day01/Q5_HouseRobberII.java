package solve.day01;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 1 · Q5 · House Robber II · Medium
 * https://leetcode.com/problems/house-robber-ii/
 *
 * Same as House Robber, but the houses are in a circle: the first and last house are neighbours.
 *
 * Example 1:
 *   Input:  nums = [2,3,2]
 *   Output: 3
 *   Why:    Houses 0 and 2 are neighbours (circle), so rob just house 1.
 *
 * Example 2:
 *   Input:  nums = [1,2,3,1]
 *   Output: 4
 *   Why:    Rob house 0 (1) and house 2 (3).
 *
 * Constraints:
 *   - 1 <= nums.length <= 100
 *   - 0 <= nums[i] <= 1000
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Run House Robber twice: once without the last house, once
 * without the first. Take the max.
 */
public class Q5_HouseRobberII {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int robRecursive(int[] nums) {
        if(nums.length == 1) return nums[0];
        return Math.max(recursiveSolution(nums,0,nums.length - 2), recursiveSolution(nums, 1, nums.length - 1));
    }

    public int recursiveSolution(int [] nums, int i , int last){
        if(i >= nums.length || i > last) return  0;
        if(i == nums.length - 1 || i == last) return nums[i];

        int pick = nums[i] + recursiveSolution(nums,i+2, last);
        int notPick = recursiveSolution(nums,i+1,last);

        return Math.max(pick,notPick);
    }


    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int robMemo(int[] nums) {
        if(nums.length == 1) return nums[0];

        int [] dp = new int[nums.length + 1];
        int [] dp1  = new int[nums.length + 1];
                Arrays.fill(dp1,-1);
        Arrays.fill(dp,-1);
        return Math.max(memoizedSolution(nums,0,nums.length - 2,dp), memoizedSolution(nums, 1, nums.length - 1,dp1));
    }

    public int memoizedSolution(int [] nums, int i , int last , int [] dp){
        if(i >= nums.length || i > last) return 0;
        if(i == nums.length - 1 || i == last) return nums[i];
        if(dp[i] != -1) return dp[i];

        int pick = nums[i] + memoizedSolution(nums, i+2,last,dp);
        int notPick = memoizedSolution(nums, i+1, last,dp);

        return dp[i] = Math.max(pick, notPick);
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int robTabulation(int[] nums) {
        if(nums.length == 1) return nums[0];

        int [] withoutFirst = Arrays.copyOfRange(nums,1,nums.length);
        int [] withoutLast = Arrays.copyOfRange(nums,0,nums.length - 1);

        return Math.max(tabulatedSol(withoutFirst), tabulatedSol(withoutLast));
    }

    public int tabulatedSol(int [] a){
        if(a.length == 0) return 0;
        if(a.length == 1) return a[0];
        int [] dp = new int[a.length + 1];

        dp[0] = a[0];
        dp[1] = Math.max(a[0], a[1]);

        for(int i= 2; i < a.length ; i++) {
            dp[i] = Math.max(dp[i-2] + a[i], dp[i-1]);
        }
        return dp[a.length - 1];
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int robSpaceOptimized(int[] nums) {
        if(nums.length == 1) return nums[0];

        int [] withoutFirst = Arrays.copyOfRange(nums,1,nums.length);
        int [] withoutLast = Arrays.copyOfRange(nums,0,nums.length - 1);


        return Math.max(spacedOptimizedSol(withoutFirst), spacedOptimizedSol(withoutLast));
    }

    public int spacedOptimizedSol(int [] a){
        if(a.length == 0) return 0;
        if(a.length == 1) return a[0];

       int first = a[0];
        int second = Math.max(a[0], a[1]);

        for(int i= 2; i < a.length ; i++) {
            int temp = Math.max(first + a[i], second);
            first = second;
            second = temp;
        }
        return second;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_HouseRobberII();
        Check.section("Step 1 · Recursion");
        check(() -> s.robRecursive(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robRecursive(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robRecursive(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robRecursive(new int[] {7}), 7, "one house: rob it");
        check(() -> s.robRecursive(new int[] {1, 2}), 2, "two houses: they touch, take the bigger");
        check(() -> s.robRecursive(new int[] {3, 3}), 3, "two equal houses");
        check(() -> s.robRecursive(new int[] {5, 1, 1, 5}), 6, "[5,1,1,5]: first and last touch, so 6 not 10");
        check(() -> s.robRecursive(new int[] {200, 3, 140, 20, 10}), 340, "[200,3,140,20,10] → 340");
        check(() -> s.robRecursive(new int[] {1, 3, 1, 3, 100}), 103, "best set uses the last house, so skip the first");
        check(() -> s.robRecursive(new int[] {0, 0, 0, 0}), 0, "all zero");
        check(() -> s.robRecursive(new int[] {4, 1, 2, 7, 5, 3, 1}), 14, "7 houses");
        check(() -> s.robRecursive(new int[] {1000, 1, 1, 1000}), 1001, "two big houses at both ends");
        check(() -> s.robRecursive(rand(30, 0, 1000, 17)), 9267, "30 random houses");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.robMemo(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robMemo(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robMemo(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robMemo(new int[] {7}), 7, "one house: rob it");
        check(() -> s.robMemo(new int[] {1, 2}), 2, "two houses: they touch, take the bigger");
        check(() -> s.robMemo(new int[] {3, 3}), 3, "two equal houses");
        check(() -> s.robMemo(new int[] {5, 1, 1, 5}), 6, "[5,1,1,5]: first and last touch, so 6 not 10");
        check(() -> s.robMemo(new int[] {200, 3, 140, 20, 10}), 340, "[200,3,140,20,10] → 340");
        check(() -> s.robMemo(new int[] {1, 3, 1, 3, 100}), 103, "best set uses the last house, so skip the first");
        check(() -> s.robMemo(new int[] {0, 0, 0, 0}), 0, "all zero");
        check(() -> s.robMemo(new int[] {4, 1, 2, 7, 5, 3, 1}), 14, "7 houses");
        check(() -> s.robMemo(new int[] {1000, 1, 1, 1000}), 1001, "two big houses at both ends");
        check(() -> s.robMemo(rand(30, 0, 1000, 17)), 9267, "30 random houses");
        check(() -> s.robMemo(rand(100, 0, 1000, 23)), 29351, "100 random houses");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.robTabulation(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robTabulation(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robTabulation(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robTabulation(new int[] {7}), 7, "one house: rob it");
        check(() -> s.robTabulation(new int[] {1, 2}), 2, "two houses: they touch, take the bigger");
        check(() -> s.robTabulation(new int[] {3, 3}), 3, "two equal houses");
        check(() -> s.robTabulation(new int[] {5, 1, 1, 5}), 6, "[5,1,1,5]: first and last touch, so 6 not 10");
        check(() -> s.robTabulation(new int[] {200, 3, 140, 20, 10}), 340, "[200,3,140,20,10] → 340");
        check(() -> s.robTabulation(new int[] {1, 3, 1, 3, 100}), 103, "best set uses the last house, so skip the first");
        check(() -> s.robTabulation(new int[] {0, 0, 0, 0}), 0, "all zero");
        check(() -> s.robTabulation(new int[] {4, 1, 2, 7, 5, 3, 1}), 14, "7 houses");
        check(() -> s.robTabulation(new int[] {1000, 1, 1, 1000}), 1001, "two big houses at both ends");
        check(() -> s.robTabulation(rand(30, 0, 1000, 17)), 9267, "30 random houses");
        check(() -> s.robTabulation(rand(100, 0, 1000, 23)), 29351, "100 random houses");
        Check.section("Step 4 · Space optimization");
        check(() -> s.robSpaceOptimized(new int[] {2, 3, 2}), 3, "[2,3,2]");
        check(() -> s.robSpaceOptimized(new int[] {1, 2, 3, 1}), 4, "[1,2,3,1]");
        check(() -> s.robSpaceOptimized(new int[] {1, 2, 3}), 3, "[1,2,3]");
        check(() -> s.robSpaceOptimized(new int[] {7}), 7, "one house: rob it");
        check(() -> s.robSpaceOptimized(new int[] {1, 2}), 2, "two houses: they touch, take the bigger");
        check(() -> s.robSpaceOptimized(new int[] {3, 3}), 3, "two equal houses");
        check(() -> s.robSpaceOptimized(new int[] {5, 1, 1, 5}), 6, "[5,1,1,5]: first and last touch, so 6 not 10");
        check(() -> s.robSpaceOptimized(new int[] {200, 3, 140, 20, 10}), 340, "[200,3,140,20,10] → 340");
        check(() -> s.robSpaceOptimized(new int[] {1, 3, 1, 3, 100}), 103, "best set uses the last house, so skip the first");
        check(() -> s.robSpaceOptimized(new int[] {0, 0, 0, 0}), 0, "all zero");
        check(() -> s.robSpaceOptimized(new int[] {4, 1, 2, 7, 5, 3, 1}), 14, "7 houses");
        check(() -> s.robSpaceOptimized(new int[] {1000, 1, 1, 1000}), 1001, "two big houses at both ends");
        check(() -> s.robSpaceOptimized(rand(30, 0, 1000, 17)), 9267, "30 random houses");
        check(() -> s.robSpaceOptimized(rand(100, 0, 1000, 23)), 29351, "100 random houses");
        summary();
    }
}
