package solve.day03;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 3 · Q4 · Coin Change · Medium
 * https://leetcode.com/problems/coin-change/
 *
 * Return the fewest coins that make up amount (unlimited coins of each kind), or -1 if impossible.
 *
 * Solve it 4 times, one method per step: recursion → memoization → tabulation → space optimized.
 * Each step has its own tests below. See ../../study/02-recursion-to-space-optimized.md.
 *
 * Hint (only after 25 min stuck): Unbounded knapsack: when you take coin i, stay on index i (you
 * may take it again).
 */
public class Q4_CoinChange {

    // Step 1 · Recursion: Brute force. Write the base case first, then try every choice.
    public int coinChangeRecursive(int[] coins, int amount) {
        // TODO
        return 0;
    }

    // Step 2 · Memoization (top-down): Same recursion + a dp array (or map) so each state is solved once.
    public int coinChangeMemo(int[] coins, int amount) {
        // TODO
        return 0;
    }

    // Step 3 · Tabulation (bottom-up): Loops instead of recursion. Base cases become the starting values.
    public int coinChangeTabulation(int[] coins, int amount) {
        // TODO
        return 0;
    }

    // Step 4 · Space optimization: Keep only what the next step needs: two variables or the previous row.
    public int coinChangeSpaceOptimized(int[] coins, int amount) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_CoinChange();
        System.out.println("\n— Step 1 · Recursion —");
        check(() -> s.coinChangeRecursive(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeRecursive(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeRecursive(new int[] {1}, 0), 0, "amount 0");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.coinChangeMemo(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeMemo(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeMemo(new int[] {1}, 0), 0, "amount 0");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.coinChangeTabulation(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeTabulation(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeTabulation(new int[] {1}, 0), 0, "amount 0");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeSpaceOptimized(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1}, 0), 0, "amount 0");
        summary();
    }
}
