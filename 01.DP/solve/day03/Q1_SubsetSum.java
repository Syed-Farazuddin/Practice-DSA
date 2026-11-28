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
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): f(i, target) = f(i-1, target) || f(i-1, target - arr[i]). Step
 * 4: one boolean row.
 */
public class Q1_SubsetSum {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public boolean isSubsetSumRecursive(int[] arr, int target) {
        // TODO
        return false;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public boolean isSubsetSumMemo(int[] arr, int target) {
        // TODO
        return false;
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
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.isSubsetSumRecursive(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumRecursive(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumRecursive(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.isSubsetSumMemo(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumMemo(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumMemo(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.isSubsetSumTabulation(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumTabulation(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumTabulation(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {3, 34, 4, 12, 5, 2}, 9), true, "4 + 5 = 9");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {3, 34, 4, 12, 5, 2}, 30), false, "no subset makes 30");
        check(() -> s.isSubsetSumSpaceOptimized(new int[] {1, 2, 3}, 0), true, "empty subset makes 0");
        summary();
    }
}
