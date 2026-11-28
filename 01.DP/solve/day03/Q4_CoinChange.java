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
 * Example 1:
 *   Input:  coins = [1,2,5], amount = 11
 *   Output: 3
 *   Why:    5 + 5 + 1 uses 3 coins.
 *
 * Example 2:
 *   Input:  coins = [2], amount = 3
 *   Output: -1
 *   Why:    Only 2s can never make an odd amount.
 *
 * Constraints:
 *   - 1 <= coins.length <= 12
 *   - 1 <= coins[i] <= 2^31 - 1
 *   - 0 <= amount <= 10^4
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
        check(() -> s.coinChangeRecursive(new int[] {1}, 1), 1, "one coin of 1");
        check(() -> s.coinChangeRecursive(new int[] {1}, 50), 50, "only 1s");
        check(() -> s.coinChangeRecursive(new int[] {7}, 7), 1, "exactly one coin");
        check(() -> s.coinChangeRecursive(new int[] {5, 10}, 3), -1, "every coin is bigger than amount");
        check(() -> s.coinChangeRecursive(new int[] {1, 3, 4}, 6), 2, "greedy fails: 4+1+1 is 3 coins, 3+3 is 2");
        check(() -> s.coinChangeRecursive(new int[] {2, 5, 10, 1}, 27), 4, "unsorted coins");
        check(() -> s.coinChangeRecursive(new int[] {186, 419, 83, 408}, 6249), 20, "amount 6249 with coins [186,419,83,408]");
        check(() -> s.coinChangeRecursive(new int[] {3, 7}, 11), -1, "11 can not be made from 3s and 7s");
        check(() -> s.coinChangeRecursive(new int[] {2147483647}, 2), -1, "coin near Integer.MAX_VALUE (watch for overflow)");
        check(() -> s.coinChangeRecursive(new int[] {1, 2147483647}, 2), 2, "huge coin plus 1s");
        check(() -> s.coinChangeRecursive(new int[] {1, 2, 5}, 100), 20, "amount 100");
        System.out.println("\n— Step 2 · Memoization (top-down) —");
        check(() -> s.coinChangeMemo(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeMemo(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeMemo(new int[] {1}, 0), 0, "amount 0");
        check(() -> s.coinChangeMemo(new int[] {1}, 1), 1, "one coin of 1");
        check(() -> s.coinChangeMemo(new int[] {1}, 50), 50, "only 1s");
        check(() -> s.coinChangeMemo(new int[] {7}, 7), 1, "exactly one coin");
        check(() -> s.coinChangeMemo(new int[] {5, 10}, 3), -1, "every coin is bigger than amount");
        check(() -> s.coinChangeMemo(new int[] {1, 3, 4}, 6), 2, "greedy fails: 4+1+1 is 3 coins, 3+3 is 2");
        check(() -> s.coinChangeMemo(new int[] {2, 5, 10, 1}, 27), 4, "unsorted coins");
        check(() -> s.coinChangeMemo(new int[] {186, 419, 83, 408}, 6249), 20, "amount 6249 with coins [186,419,83,408]");
        check(() -> s.coinChangeMemo(new int[] {3, 7}, 11), -1, "11 can not be made from 3s and 7s");
        check(() -> s.coinChangeMemo(new int[] {2147483647}, 2), -1, "coin near Integer.MAX_VALUE (watch for overflow)");
        check(() -> s.coinChangeMemo(new int[] {1, 2147483647}, 2), 2, "huge coin plus 1s");
        check(() -> s.coinChangeMemo(new int[] {1, 2, 5}, 100), 20, "amount 100");
        check(() -> s.coinChangeMemo(new int[] {1, 2, 5}, 10000), 2000, "amount 10000 (plain recursion is far too slow)");
        check(() -> s.coinChangeMemo(new int[] {3, 7, 405, 436}, 8839), 25, "[3,7,405,436], amount 8839");
        System.out.println("\n— Step 3 · Tabulation (bottom-up) —");
        check(() -> s.coinChangeTabulation(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeTabulation(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeTabulation(new int[] {1}, 0), 0, "amount 0");
        check(() -> s.coinChangeTabulation(new int[] {1}, 1), 1, "one coin of 1");
        check(() -> s.coinChangeTabulation(new int[] {1}, 50), 50, "only 1s");
        check(() -> s.coinChangeTabulation(new int[] {7}, 7), 1, "exactly one coin");
        check(() -> s.coinChangeTabulation(new int[] {5, 10}, 3), -1, "every coin is bigger than amount");
        check(() -> s.coinChangeTabulation(new int[] {1, 3, 4}, 6), 2, "greedy fails: 4+1+1 is 3 coins, 3+3 is 2");
        check(() -> s.coinChangeTabulation(new int[] {2, 5, 10, 1}, 27), 4, "unsorted coins");
        check(() -> s.coinChangeTabulation(new int[] {186, 419, 83, 408}, 6249), 20, "amount 6249 with coins [186,419,83,408]");
        check(() -> s.coinChangeTabulation(new int[] {3, 7}, 11), -1, "11 can not be made from 3s and 7s");
        check(() -> s.coinChangeTabulation(new int[] {2147483647}, 2), -1, "coin near Integer.MAX_VALUE (watch for overflow)");
        check(() -> s.coinChangeTabulation(new int[] {1, 2147483647}, 2), 2, "huge coin plus 1s");
        check(() -> s.coinChangeTabulation(new int[] {1, 2, 5}, 100), 20, "amount 100");
        check(() -> s.coinChangeTabulation(new int[] {1, 2, 5}, 10000), 2000, "amount 10000 (plain recursion is far too slow)");
        check(() -> s.coinChangeTabulation(new int[] {3, 7, 405, 436}, 8839), 25, "[3,7,405,436], amount 8839");
        System.out.println("\n— Step 4 · Space optimization —");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1, 2, 5}, 11), 3, "11 = 5 + 5 + 1");
        check(() -> s.coinChangeSpaceOptimized(new int[] {2}, 3), -1, "impossible");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1}, 0), 0, "amount 0");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1}, 1), 1, "one coin of 1");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1}, 50), 50, "only 1s");
        check(() -> s.coinChangeSpaceOptimized(new int[] {7}, 7), 1, "exactly one coin");
        check(() -> s.coinChangeSpaceOptimized(new int[] {5, 10}, 3), -1, "every coin is bigger than amount");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1, 3, 4}, 6), 2, "greedy fails: 4+1+1 is 3 coins, 3+3 is 2");
        check(() -> s.coinChangeSpaceOptimized(new int[] {2, 5, 10, 1}, 27), 4, "unsorted coins");
        check(() -> s.coinChangeSpaceOptimized(new int[] {186, 419, 83, 408}, 6249),
                20, "amount 6249 with coins [186,419,83,408]");
        check(() -> s.coinChangeSpaceOptimized(new int[] {3, 7}, 11), -1, "11 can not be made from 3s and 7s");
        check(() -> s.coinChangeSpaceOptimized(new int[] {2147483647}, 2),
                -1, "coin near Integer.MAX_VALUE (watch for overflow)");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1, 2147483647}, 2), 2, "huge coin plus 1s");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1, 2, 5}, 100), 20, "amount 100");
        check(() -> s.coinChangeSpaceOptimized(new int[] {1, 2, 5}, 10000),
                2000, "amount 10000 (plain recursion is far too slow)");
        check(() -> s.coinChangeSpaceOptimized(new int[] {3, 7, 405, 436}, 8839), 25, "[3,7,405,436], amount 8839");
        summary();
    }
}
