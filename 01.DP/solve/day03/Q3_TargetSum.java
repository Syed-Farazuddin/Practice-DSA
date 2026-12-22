package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q3 · Target Sum · Medium
 * https://leetcode.com/problems/target-sum/
 *
 * Put + or - in front of every number. How many ways make the expression equal target?
 *
 * Example 1:
 *   Input:  nums = [1,1,1,1,1], target = 3
 *   Output: 5
 *   Why:    -1+1+1+1+1, +1-1+1+1+1, +1+1-1+1+1, +1+1+1-1+1, +1+1+1+1-1.
 *
 * Constraints:
 *   - 1 <= nums.length <= 20
 *   - 0 <= nums[i] <= 1000
 *   - sum(nums) <= 1000
 *   - -1000 <= target <= 1000
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Plus-set P and minus-set N: P - N = target and P + N = total, so
 * count subsets with sum (total + target) / 2.
 */
public class Q3_TargetSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int findTargetSumWaysRecursive(int[] nums, int target) {
        return helper(nums.length - 1, nums, target);
    }

    public int helper(int idx, int[] nums, int target) {
        if (idx < 0) return target == 0 ? 1 : 0;

        int plus = helper(idx - 1, nums, target - nums[idx]);
        int minus = helper(idx - 1, nums, target + nums[idx]);

        return plus + minus;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int findTargetSumWaysMemo(int[] nums, int target) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int findTargetSumWaysTabulation(int[] nums, int target) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int findTargetSumWaysSpaceOptimized(int[] nums, int target) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_TargetSum();
        Check.section("Step 1 · Recursion");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1}, 1), 1, "[1], target 1");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1}, -1), 1, "[1], target -1");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1}, 2), 0, "[1], target 2: impossible");
        check(() -> s.findTargetSumWaysRecursive(new int[] {0}, 0), 2, "[0], target 0: +0 and -0 both count");
        check(() -> s.findTargetSumWaysRecursive(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 1}, 1),
                256, "eight zeros double the count each time → 256");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1, 2, 3}, 7), 0, "target bigger than the total");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1, 2, 3}, -6), 1, "all minus");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1, 2, 3}, 0), 2, "1 + 2 - 3 and -1 - 2 + 3");
        check(() -> s.findTargetSumWaysRecursive(new int[] {2, 2, 2}, 1), 0, "parity can never match");
        check(() -> s.findTargetSumWaysRecursive(new int[] {100}, -200), 0, "target far below");
        check(() -> s.findTargetSumWaysRecursive(new int[] {7, 9, 3, 8, 0, 2, 4, 8, 3, 9}, 0), 0, "10 numbers with a zero");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 0),
                184756, "twenty 1s, target 0 → C(20, 10)");
        check(() -> s.findTargetSumWaysRecursive(new int[] {50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50}, 100),
                167960, "twenty 50s, target 100");
        Check.section("Step 2 · Memoization (top-down)");
        check(() -> s.findTargetSumWaysMemo(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysMemo(new int[] {1}, 1), 1, "[1], target 1");
        check(() -> s.findTargetSumWaysMemo(new int[] {1}, -1), 1, "[1], target -1");
        check(() -> s.findTargetSumWaysMemo(new int[] {1}, 2), 0, "[1], target 2: impossible");
        check(() -> s.findTargetSumWaysMemo(new int[] {0}, 0), 2, "[0], target 0: +0 and -0 both count");
        check(() -> s.findTargetSumWaysMemo(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 1}, 1),
                256, "eight zeros double the count each time → 256");
        check(() -> s.findTargetSumWaysMemo(new int[] {1, 2, 3}, 7), 0, "target bigger than the total");
        check(() -> s.findTargetSumWaysMemo(new int[] {1, 2, 3}, -6), 1, "all minus");
        check(() -> s.findTargetSumWaysMemo(new int[] {1, 2, 3}, 0), 2, "1 + 2 - 3 and -1 - 2 + 3");
        check(() -> s.findTargetSumWaysMemo(new int[] {2, 2, 2}, 1), 0, "parity can never match");
        check(() -> s.findTargetSumWaysMemo(new int[] {100}, -200), 0, "target far below");
        check(() -> s.findTargetSumWaysMemo(new int[] {7, 9, 3, 8, 0, 2, 4, 8, 3, 9}, 0), 0, "10 numbers with a zero");
        check(() -> s.findTargetSumWaysMemo(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 0),
                184756, "twenty 1s, target 0 → C(20, 10)");
        check(() -> s.findTargetSumWaysMemo(new int[] {50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50}, 100),
                167960, "twenty 50s, target 100");
        Check.section("Step 3 · Tabulation (bottom-up)");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1}, 1), 1, "[1], target 1");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1}, -1), 1, "[1], target -1");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1}, 2), 0, "[1], target 2: impossible");
        check(() -> s.findTargetSumWaysTabulation(new int[] {0}, 0), 2, "[0], target 0: +0 and -0 both count");
        check(() -> s.findTargetSumWaysTabulation(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 1}, 1),
                256, "eight zeros double the count each time → 256");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1, 2, 3}, 7), 0, "target bigger than the total");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1, 2, 3}, -6), 1, "all minus");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1, 2, 3}, 0), 2, "1 + 2 - 3 and -1 - 2 + 3");
        check(() -> s.findTargetSumWaysTabulation(new int[] {2, 2, 2}, 1), 0, "parity can never match");
        check(() -> s.findTargetSumWaysTabulation(new int[] {100}, -200), 0, "target far below");
        check(() -> s.findTargetSumWaysTabulation(new int[] {7, 9, 3, 8, 0, 2, 4, 8, 3, 9}, 0), 0, "10 numbers with a zero");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 0),
                184756, "twenty 1s, target 0 → C(20, 10)");
        check(() -> s.findTargetSumWaysTabulation(new int[] {50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50}, 100),
                167960, "twenty 50s, target 100");
        Check.section("Step 4 · Space optimization");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1}, 1), 1, "[1], target 1");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1}, -1), 1, "[1], target -1");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1}, 2), 0, "[1], target 2: impossible");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {0}, 0), 2, "[0], target 0: +0 and -0 both count");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 1}, 1),
                256, "eight zeros double the count each time → 256");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1, 2, 3}, 7), 0, "target bigger than the total");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1, 2, 3}, -6), 1, "all minus");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1, 2, 3}, 0), 2, "1 + 2 - 3 and -1 - 2 + 3");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {2, 2, 2}, 1), 0, "parity can never match");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {100}, -200), 0, "target far below");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {7, 9, 3, 8, 0, 2, 4, 8, 3, 9}, 0), 0, "10 numbers with a zero");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 0),
                184756, "twenty 1s, target 0 → C(20, 10)");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50}, 100),
                167960, "twenty 50s, target 100");
        summary();
    }
}
