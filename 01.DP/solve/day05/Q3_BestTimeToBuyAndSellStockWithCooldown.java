package solve.day05;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 5 · Q3 · Best Time to Buy and Sell Stock with Cooldown · Medium
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 *
 * Same as II, but after you sell you must wait one day before buying again.
 *
 * Example 1:
 *   Input:  prices = [1,2,3,0,2]
 *   Output: 3
 *   Why:    buy 1, sell 2, cooldown, buy 0, sell 2 → 1 + 2 = 3.
 *
 * Constraints:
 *   - 1 <= prices.length <= 5000
 *   - 0 <= prices[i] <= 1000
 *
 * Hint (only after 25 min stuck): Same states as II; selling jumps to day + 2 instead of day + 1.
 */
public class Q3_BestTimeToBuyAndSellStockWithCooldown {

    public int maxProfit(int[] prices) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_BestTimeToBuyAndSellStockWithCooldown();
        check(() -> s.maxProfit(new int[] {1, 2, 3, 0, 2}), 3, "buy, sell, cooldown, buy, sell");
        check(() -> s.maxProfit(new int[] {1}), 0, "one day");
        check(() -> s.maxProfit(new int[] {1, 2}), 1, "two days");
        check(() -> s.maxProfit(new int[] {2, 1}), 0, "two days falling");
        check(() -> s.maxProfit(new int[] {1, 2, 4}), 3, "one long trade beats two short ones");
        check(() -> s.maxProfit(new int[] {5, 4, 3, 2, 1}), 0, "falling");
        check(() -> s.maxProfit(new int[] {1, 4, 2, 7}), 6, "cooldown blocks buying at 2: 6 not 3 + 5");
        check(() -> s.maxProfit(new int[] {6, 1, 6, 4, 3, 0, 2}), 7, "[6,1,6,4,3,0,2] → 7");
        check(() -> s.maxProfit(new int[] {1, 2, 3, 0, 2, 3, 1, 4, 2, 5}), 7, "10 days");
        check(() -> s.maxProfit(new int[] {3, 3, 3}), 0, "flat");
        check(() -> s.maxProfit(rand(5000, 0, 1000, 19)), 661053, "5000 random days (needs O(n))");
        summary();
    }
}
