package solve.day05;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 5 · Q2 · Best Time to Buy and Sell Stock II · Medium
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 *
 * You may buy and sell as many times as you like, holding at most one share at a time. Return the
 * maximum profit.
 *
 * Example 1:
 *   Input:  prices = [7,1,5,3,6,4]
 *   Output: 7
 *   Why:    Buy 1 sell 5 (+4), buy 3 sell 6 (+3) = 7.
 *
 * Example 2:
 *   Input:  prices = [1,2,3,4,5]
 *   Output: 4
 *   Why:    Buy on day 0, sell on day 4: +4.
 *
 * Constraints:
 *   - 1 <= prices.length <= 3 * 10^4
 *   - 0 <= prices[i] <= 10^4
 *
 * Hint (only after 25 min stuck): f(day, holding): if holding, sell or skip; if not, buy or skip.
 */
public class Q2_BestTimeToBuyAndSellStockII {

    public int maxProfit(int[] prices) {
        // TODO: solve it as DP with state (day, holding) even though a greedy exists
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_BestTimeToBuyAndSellStockII();
        check(() -> s.maxProfit(new int[] {7, 1, 5, 3, 6, 4}), 7, "two trades");
        check(() -> s.maxProfit(new int[] {1, 2, 3, 4, 5}), 4, "rising");
        check(() -> s.maxProfit(new int[] {7, 6, 4, 3, 1}), 0, "falling");
        check(() -> s.maxProfit(new int[] {5}), 0, "one day");
        check(() -> s.maxProfit(new int[] {1, 5}), 4, "two days");
        check(() -> s.maxProfit(new int[] {2, 2, 2, 2}), 0, "flat");
        check(() -> s.maxProfit(new int[] {1, 9, 1, 9, 1, 9}), 24, "saw-tooth: trade every swing");
        check(() -> s.maxProfit(new int[] {6, 1, 3, 2, 4, 7}), 7, "[6,1,3,2,4,7] → 7");
        check(() -> s.maxProfit(new int[] {0, 10000, 0, 10000}), 20000, "max swings");
        check(() -> s.maxProfit(rand(30000, 0, 10000, 77)), 49900882, "30000 random days");
        summary();
    }
}
