package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q5 · Coin Change II · Medium
 * https://leetcode.com/problems/coin-change-ii/
 *
 * Return the number of combinations of coins that make up amount (unlimited coins of each kind).
 *
 * Example 1:
 *   Input:  amount = 5, coins = [1,2,5]
 *   Output: 4
 *   Why:    5, 2+2+1, 2+1+1+1, 1+1+1+1+1. Order does not matter.
 *
 * Constraints:
 *   - 1 <= coins.length <= 300
 *   - 1 <= coins[i] <= 5000, all distinct
 *   - 0 <= amount <= 5000
 *   - the answer fits in a 32-bit int
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Same shape as Coin Change, but add the counts instead of taking
 * the min.
 */
public class Q5_CoinChangeII {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int changeRecursive(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int changeMemo(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int changeTabulation(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int changeSpaceOptimized(int amount, int[] coins) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_CoinChangeII();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.changeRecursive(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeRecursive(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeRecursive(10, new int[] {10}), 1, "amount 10");
        check(() -> s.changeRecursive(0, new int[] {7}), 1, "amount 0: one way (take nothing)");
        check(() -> s.changeRecursive(0, new int[] {1, 2, 3}), 1, "amount 0 with several coins");
        check(() -> s.changeRecursive(1, new int[] {2, 3}), 0, "every coin bigger than amount");
        check(() -> s.changeRecursive(4, new int[] {1, 2, 3}), 4, "1111, 112, 22, 13 → 4 (not 7: order does not matter)");
        check(() -> s.changeRecursive(10, new int[] {1}), 1, "only 1s");
        check(() -> s.changeRecursive(10, new int[] {5, 2, 3}), 4, "unsorted coins");
        check(() -> s.changeRecursive(100, new int[] {1, 5, 10, 25, 50}), 292, "make 100 cents");
        check(() -> s.changeRecursive(500, new int[] {3, 5, 7, 8, 9, 10, 11}), 35502874, "amount 500, 7 coins");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.changeMemo(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeMemo(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeMemo(10, new int[] {10}), 1, "amount 10");
        check(() -> s.changeMemo(0, new int[] {7}), 1, "amount 0: one way (take nothing)");
        check(() -> s.changeMemo(0, new int[] {1, 2, 3}), 1, "amount 0 with several coins");
        check(() -> s.changeMemo(1, new int[] {2, 3}), 0, "every coin bigger than amount");
        check(() -> s.changeMemo(4, new int[] {1, 2, 3}), 4, "1111, 112, 22, 13 → 4 (not 7: order does not matter)");
        check(() -> s.changeMemo(10, new int[] {1}), 1, "only 1s");
        check(() -> s.changeMemo(10, new int[] {5, 2, 3}), 4, "unsorted coins");
        check(() -> s.changeMemo(100, new int[] {1, 5, 10, 25, 50}), 292, "make 100 cents");
        check(() -> s.changeMemo(500, new int[] {3, 5, 7, 8, 9, 10, 11}), 35502874, "amount 500, 7 coins");
        check(() -> s.changeMemo(5000, new int[] {11, 24, 37, 50, 63, 76, 89, 102}), 992951208, "amount 5000 (needs DP)");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.changeTabulation(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeTabulation(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeTabulation(10, new int[] {10}), 1, "amount 10");
        check(() -> s.changeTabulation(0, new int[] {7}), 1, "amount 0: one way (take nothing)");
        check(() -> s.changeTabulation(0, new int[] {1, 2, 3}), 1, "amount 0 with several coins");
        check(() -> s.changeTabulation(1, new int[] {2, 3}), 0, "every coin bigger than amount");
        check(() -> s.changeTabulation(4, new int[] {1, 2, 3}), 4, "1111, 112, 22, 13 → 4 (not 7: order does not matter)");
        check(() -> s.changeTabulation(10, new int[] {1}), 1, "only 1s");
        check(() -> s.changeTabulation(10, new int[] {5, 2, 3}), 4, "unsorted coins");
        check(() -> s.changeTabulation(100, new int[] {1, 5, 10, 25, 50}), 292, "make 100 cents");
        check(() -> s.changeTabulation(500, new int[] {3, 5, 7, 8, 9, 10, 11}), 35502874, "amount 500, 7 coins");
        check(() -> s.changeTabulation(5000, new int[] {11, 24, 37, 50, 63, 76, 89, 102}), 992951208, "amount 5000 (needs DP)");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.changeSpaceOptimized(5, new int[] {1, 2, 5}), 4, "amount 5");
        check(() -> s.changeSpaceOptimized(3, new int[] {2}), 0, "amount 3 with only 2s");
        check(() -> s.changeSpaceOptimized(10, new int[] {10}), 1, "amount 10");
        check(() -> s.changeSpaceOptimized(0, new int[] {7}), 1, "amount 0: one way (take nothing)");
        check(() -> s.changeSpaceOptimized(0, new int[] {1, 2, 3}), 1, "amount 0 with several coins");
        check(() -> s.changeSpaceOptimized(1, new int[] {2, 3}), 0, "every coin bigger than amount");
        check(() -> s.changeSpaceOptimized(4, new int[] {1, 2, 3}), 4, "1111, 112, 22, 13 → 4 (not 7: order does not matter)");
        check(() -> s.changeSpaceOptimized(10, new int[] {1}), 1, "only 1s");
        check(() -> s.changeSpaceOptimized(10, new int[] {5, 2, 3}), 4, "unsorted coins");
        check(() -> s.changeSpaceOptimized(100, new int[] {1, 5, 10, 25, 50}), 292, "make 100 cents");
        check(() -> s.changeSpaceOptimized(500, new int[] {3, 5, 7, 8, 9, 10, 11}), 35502874, "amount 500, 7 coins");
        check(() -> s.changeSpaceOptimized(5000, new int[] {11, 24, 37, 50, 63, 76, 89, 102}),
                992951208, "amount 5000 (needs DP)");
        summary();
    }
}
