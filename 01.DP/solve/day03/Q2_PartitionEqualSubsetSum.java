package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q2 · Partition Equal Subset Sum · Medium
 * https://leetcode.com/problems/partition-equal-subset-sum/
 *
 * Can nums be split into two subsets with equal sums?
 *
 * Example 1:
 *   Input:  nums = [1,5,11,5]
 *   Output: true
 *   Why:    [1, 5, 5] and [11] both sum to 11.
 *
 * Example 2:
 *   Input:  nums = [1,2,3,5]
 *   Output: false
 *   Why:    Total is 11 (odd), so it can never be split evenly.
 *
 * Constraints:
 *   - 1 <= nums.length <= 200
 *   - 1 <= nums[i] <= 100
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): If the total is odd: false. Otherwise it is Subset Sum with
 * target = total / 2.
 */
public class Q2_PartitionEqualSubsetSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public boolean canPartitionRecursive(int[] nums) {
        int sum = 0;
        for(int x : nums) sum += x;

        if(sum % 2 != 0) return false;
        int target = sum / 2;

        return helper(nums, target, nums.length - 1);
    }

    public boolean helper(int [] nums, int target, int i){
        if(target == 0) return true;
        if(i == 0) return nums[i] == target;
        if(i < 0) return false;

        boolean notPick = helper(nums,target, i - 1);
        boolean pick = false;
        if(nums[i] <= target) {
            pick =  helper(nums,target - nums[i], i - 1);
        }
        return pick || notPick;
    }

    public boolean memoizedHelper(int [] nums, int target, int i,int [][] dp){
        if(target == 0) return true;
        if(i == 0) return nums[i] == target;
        if(i < 0) return false;
        if(dp[i][target] != -1) return dp[i][target] == 1;

        boolean notPick = memoizedHelper(nums,target, i - 1,dp);
        boolean pick = false;
        if(nums[i] <= target) {
            pick =  memoizedHelper(nums,target - nums[i], i - 1,dp);
        }
        boolean result = (pick || notPick);
        dp[i][target] = result ? 1 : 0;
        return result;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public boolean canPartitionMemo(int[] nums) {
        int sum = 0;
        for(int x : nums) sum += x;

        if(sum % 2 != 0) return false;
        int target = sum / 2;

        int [][] dp = new int[nums.length][target + 1];
        for(int []x : dp) Arrays.fill(x,-1);
        return memoizedHelper(nums, target, nums.length - 1, dp);
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public boolean canPartitionTabulation(int[] nums) {
        // TODO
        return false;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public boolean canPartitionSpaceOptimized(int[] nums) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_PartitionEqualSubsetSum();
        Check.section("Step 1 · Recursion");
        check(() -> s.canPartitionRecursive(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionRecursive(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        check(() -> s.canPartitionRecursive(new int[] {1}), false, "one number: can not split");
        check(() -> s.canPartitionRecursive(new int[] {2, 2}), true, "two equal numbers");
        check(() -> s.canPartitionRecursive(new int[] {1, 2}), false, "two different numbers");
        check(() -> s.canPartitionRecursive(new int[] {1, 1, 1, 1}), true, "four ones");
        check(() -> s.canPartitionRecursive(new int[] {2, 2, 3, 5}), false, "even total (12) but no half (6) exists");
        check(() -> s.canPartitionRecursive(new int[] {3, 3, 3, 4, 5}), true, "[3,3,3,4,5] → 9 + 9");
        check(() -> s.canPartitionRecursive(new int[] {100, 100, 100, 100, 100, 100, 100, 100}), true, "eight 100s");
        check(() -> s.canPartitionRecursive(new int[] {1, 2, 5}), false, "one number bigger than everything else combined");
        check(() -> s.canPartitionRecursive(new int[] {14, 9, 8, 4, 3, 2}), true, "[14,9,8,4,3,2] → 20 + 20");
        check(() -> s.canPartitionRecursive(rand(20, 1, 100, 13)), true, "20 random numbers");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.canPartitionMemo(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionMemo(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        check(() -> s.canPartitionMemo(new int[] {1}), false, "one number: can not split");
        check(() -> s.canPartitionMemo(new int[] {2, 2}), true, "two equal numbers");
        check(() -> s.canPartitionMemo(new int[] {1, 2}), false, "two different numbers");
        check(() -> s.canPartitionMemo(new int[] {1, 1, 1, 1}), true, "four ones");
        check(() -> s.canPartitionMemo(new int[] {2, 2, 3, 5}), false, "even total (12) but no half (6) exists");
        check(() -> s.canPartitionMemo(new int[] {3, 3, 3, 4, 5}), true, "[3,3,3,4,5] → 9 + 9");
        check(() -> s.canPartitionMemo(new int[] {100, 100, 100, 100, 100, 100, 100, 100}), true, "eight 100s");
        check(() -> s.canPartitionMemo(new int[] {1, 2, 5}), false, "one number bigger than everything else combined");
        check(() -> s.canPartitionMemo(new int[] {14, 9, 8, 4, 3, 2}), true, "[14,9,8,4,3,2] → 20 + 20");
        check(() -> s.canPartitionMemo(rand(20, 1, 100, 13)), true, "20 random numbers");
        check(() -> s.canPartitionMemo(rand(200, 1, 100, 21)), true, "200 random numbers");
        check(() -> s.canPartitionMemo(new int[] {100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 99}),
                false, "199 hundreds and a 99 (odd total)");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.canPartitionTabulation(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionTabulation(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        check(() -> s.canPartitionTabulation(new int[] {1}), false, "one number: can not split");
        check(() -> s.canPartitionTabulation(new int[] {2, 2}), true, "two equal numbers");
        check(() -> s.canPartitionTabulation(new int[] {1, 2}), false, "two different numbers");
        check(() -> s.canPartitionTabulation(new int[] {1, 1, 1, 1}), true, "four ones");
        check(() -> s.canPartitionTabulation(new int[] {2, 2, 3, 5}), false, "even total (12) but no half (6) exists");
        check(() -> s.canPartitionTabulation(new int[] {3, 3, 3, 4, 5}), true, "[3,3,3,4,5] → 9 + 9");
        check(() -> s.canPartitionTabulation(new int[] {100, 100, 100, 100, 100, 100, 100, 100}), true, "eight 100s");
        check(() -> s.canPartitionTabulation(new int[] {1, 2, 5}), false, "one number bigger than everything else combined");
        check(() -> s.canPartitionTabulation(new int[] {14, 9, 8, 4, 3, 2}), true, "[14,9,8,4,3,2] → 20 + 20");
        check(() -> s.canPartitionTabulation(rand(20, 1, 100, 13)), true, "20 random numbers");
        check(() -> s.canPartitionTabulation(rand(200, 1, 100, 21)), true, "200 random numbers");
        check(() -> s.canPartitionTabulation(new int[] {100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 99}),
                false, "199 hundreds and a 99 (odd total)");
        Check.section("Step 4 · Space optimization");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 5, 11, 5}), true, "[1,5,11,5]");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 2, 3, 5}), false, "[1,2,3,5]");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1}), false, "one number: can not split");
        check(() -> s.canPartitionSpaceOptimized(new int[] {2, 2}), true, "two equal numbers");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 2}), false, "two different numbers");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 1, 1, 1}), true, "four ones");
        check(() -> s.canPartitionSpaceOptimized(new int[] {2, 2, 3, 5}), false, "even total (12) but no half (6) exists");
        check(() -> s.canPartitionSpaceOptimized(new int[] {3, 3, 3, 4, 5}), true, "[3,3,3,4,5] → 9 + 9");
        check(() -> s.canPartitionSpaceOptimized(new int[] {100, 100, 100, 100, 100, 100, 100, 100}), true, "eight 100s");
        check(() -> s.canPartitionSpaceOptimized(new int[] {1, 2, 5}), false, "one number bigger than everything else combined");
        check(() -> s.canPartitionSpaceOptimized(new int[] {14, 9, 8, 4, 3, 2}), true, "[14,9,8,4,3,2] → 20 + 20");
        check(() -> s.canPartitionSpaceOptimized(rand(20, 1, 100, 13)), true, "20 random numbers");
        check(() -> s.canPartitionSpaceOptimized(rand(200, 1, 100, 21)), true, "200 random numbers");
        check(() -> s.canPartitionSpaceOptimized(new int[] {100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 99}),
                false, "199 hundreds and a 99 (odd total)");
        summary();
    }
}
