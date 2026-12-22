package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q1 · Subset Sum · Medium
 * https://www.geeksforgeeks.org/problems/subset-sum-problem-1611555638/1
 *
 * Is there a subset of arr whose sum is exactly target? (All numbers are positive.)
 *
 * Example 1:
 *   Input:  arr = [3,34,4,12,5,2], target = 9
 *   Output: true
 *   Why:    The subset {4, 5} sums to 9.
 *
 * Example 2:
 *   Input:  arr = [3,34,4,12,5,2], target = 30
 *   Output: false
 *   Why:    No combination of these numbers adds up to 30.
 *
 * Constraints:
 *   - 1 <= arr.length <= 200
 *   - 1 <= arr[i] <= 200
 *   - 1 <= target <= 10^4 (the tests also try target = 0)
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): f(i, target) = f(i-1, target) || f(i-1, target - arr[i]). Step
 * 4: one boolean row.
 */
public class Q1_SubsetSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public boolean isSubsetSumRecursive(int[] arr, int target) {
        return helper(arr,arr.length - 1,target);
    }

    public boolean helper(int [] arr, int idx, int target){
        if(target == 0) return true;
        if(idx == 0) return target == arr[0];

        boolean notPick = helper(arr,idx - 1, target);
        boolean pick = false;
        if(arr[idx] <= target) pick = helper(arr,idx - 1, target - arr[idx]);

        return pick ||notPick;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public boolean isSubsetSumMemo(int[] arr, int target) {

        int sum = 0;
        for(int x : arr) sum += x;
        if(target > sum) return false;
        int [][] dp = new int[arr.length][sum + 1];
        for(int [] x : dp){
            Arrays.fill(x,-1);
        }
        return memoizedHelper(arr,arr.length - 1, target, dp);
    }

    public boolean memoizedHelper(int [] arr, int idx, int target, int [][] dp){
        if(target == 0) return true;
        if(idx == 0) return target == arr[0];
        if(dp[idx][target] != -1) return dp[idx][target] == 1;

        boolean notPick = memoizedHelper(arr,idx - 1, target,dp);
        boolean pick = false;
        if(arr[idx] <= target) pick = memoizedHelper(arr,idx - 1, target - arr[idx], dp);
        dp[idx][target] = (pick ||notPick) ? 1 : 0;
        return pick ||notPick;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public boolean isSubsetSumTabulation(int[] arr, int target) {
        // TODO
        return false;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public boolean isSubsetSumSpaceOptimized(int[] arr, int target) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_SubsetSum();
        Check.section("Step 1 · Recursion");
        check(() -> s.isSubsetSumRecursive(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumRecursive(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumRecursive(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        check(() -> s.isSubsetSumRecursive(new int[] {5}, 5), true, "one number equal to target");
        check(() -> s.isSubsetSumRecursive(new int[] {5}, 3), false, "one number, not equal");
        check(() -> s.isSubsetSumRecursive(new int[] {1, 2, 3}, 6), true, "needs every number");
        check(() -> s.isSubsetSumRecursive(new int[] {1, 2, 3}, 7), false, "target bigger than the total");
        check(() -> s.isSubsetSumRecursive(new int[] {2, 4, 6}, 5), false, "all even, odd target");
        check(() -> s.isSubsetSumRecursive(new int[] {3, 3, 3}, 6), true, "duplicates");
        check(() -> s.isSubsetSumRecursive(new int[] {10, 20, 30}, 25), false, "just between two sums");
        check(() -> s.isSubsetSumRecursive(new int[] {1, 1, 1, 1}, 3), true, "many ones");
        check(() -> s.isSubsetSumRecursive(new int[] {8, 7, 6, 5}, 4), false, "every number is bigger than target");
        check(() -> s.isSubsetSumRecursive(rand(20, 1, 200, 5), 777), true, "20 numbers, target 777");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.isSubsetSumMemo(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumMemo(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumMemo(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        check(() -> s.isSubsetSumMemo(new int[] {5}, 5), true, "one number equal to target");
        check(() -> s.isSubsetSumMemo(new int[] {5}, 3), false, "one number, not equal");
        check(() -> s.isSubsetSumMemo(new int[] {1, 2, 3}, 6), true, "needs every number");
        check(() -> s.isSubsetSumMemo(new int[] {1, 2, 3}, 7), false, "target bigger than the total");
        check(() -> s.isSubsetSumMemo(new int[] {2, 4, 6}, 5), false, "all even, odd target");
        check(() -> s.isSubsetSumMemo(new int[] {3, 3, 3}, 6), true, "duplicates");
        check(() -> s.isSubsetSumMemo(new int[] {10, 20, 30}, 25), false, "just between two sums");
        check(() -> s.isSubsetSumMemo(new int[] {1, 1, 1, 1}, 3), true, "many ones");
        check(() -> s.isSubsetSumMemo(new int[] {8, 7, 6, 5}, 4), false, "every number is bigger than target");
        check(() -> s.isSubsetSumMemo(rand(20, 1, 200, 5), 777), true, "20 numbers, target 777");
        check(() -> s.isSubsetSumMemo(rand(200, 50, 200, 8), 9999), true, "200 numbers, target 9999");
        check(() -> s.isSubsetSumMemo(filled(200, 200), 10000), true, "200 copies of 200, target 10000");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.isSubsetSumTabulation(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumTabulation(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumTabulation(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        check(() -> s.isSubsetSumTabulation(new int[] {5}, 5), true, "one number equal to target");
        check(() -> s.isSubsetSumTabulation(new int[] {5}, 3), false, "one number, not equal");
        check(() -> s.isSubsetSumTabulation(new int[] {1, 2, 3}, 6), true, "needs every number");
        check(() -> s.isSubsetSumTabulation(new int[] {1, 2, 3}, 7), false, "target bigger than the total");
        check(() -> s.isSubsetSumTabulation(new int[] {2, 4, 6}, 5), false, "all even, odd target");
        check(() -> s.isSubsetSumTabulation(new int[] {3, 3, 3}, 6), true, "duplicates");
        check(() -> s.isSubsetSumTabulation(new int[] {10, 20, 30}, 25), false, "just between two sums");
        check(() -> s.isSubsetSumTabulation(new int[] {1, 1, 1, 1}, 3), true, "many ones");
        check(() -> s.isSubsetSumTabulation(new int[] {8, 7, 6, 5}, 4), false, "every number is bigger than target");
        check(() -> s.isSubsetSumTabulation(rand(20, 1, 200, 5), 777), true, "20 numbers, target 777");
        check(() -> s.isSubsetSumTabulation(rand(200, 50, 200, 8), 9999), true, "200 numbers, target 9999");
        check(() -> s.isSubsetSumTabulation(filled(200, 200), 10000), true, "200 copies of 200, target 10000");
        Check.section("Step 4 · Space optimization");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {5}, 5), true, "one number equal to target");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {5}, 3), false, "one number, not equal");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {1, 2, 3}, 6), true, "needs every number");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {1, 2, 3}, 7), false, "target bigger than the total");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {2, 4, 6}, 5), false, "all even, odd target");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {3, 3, 3}, 6), true, "duplicates");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {10, 20, 30}, 25), false, "just between two sums");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {1, 1, 1, 1}, 3), true, "many ones");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {8, 7, 6, 5}, 4), false, "every number is bigger than target");
        check(() -> s.isSubsetSumSpaceOptimized(rand(20, 1, 200, 5), 777), true, "20 numbers, target 777");
        check(() -> s.isSubsetSumSpaceOptimized(rand(200, 50, 200, 8), 9999), true, "200 numbers, target 9999");
        check(() -> s.isSubsetSumSpaceOptimized(filled(200, 200), 10000), true, "200 copies of 200, target 10000");
        summary();
    }
}
