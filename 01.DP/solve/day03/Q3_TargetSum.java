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
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Plus-set P and minus-set N: P - N = target and P + N = total, so
 * count subsets with sum (total + target) / 2.
 */
public class Q3_TargetSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int findTargetSumWaysRecursive(int[] nums, int target) {
        // TODO
        return 0;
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
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysRecursive(new int[] {1}, 1), 1, "[1], target 1");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.findTargetSumWaysMemo(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysMemo(new int[] {1}, 1), 1, "[1], target 1");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysTabulation(new int[] {1}, 1), 1, "[1], target 1");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1, 1, 1, 1, 1}, 3), 5, "five 1s, target 3");
        check(() -> s.findTargetSumWaysSpaceOptimized(new int[] {1}, 1), 1, "[1], target 1");
        summary();
    }
}
