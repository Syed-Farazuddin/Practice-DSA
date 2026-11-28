package solve.day05;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 5 · Q1 · Best Time to Buy and Sell Stock · Easy
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * Buy on one day and sell on a later day. Return the maximum profit (0 if you can't profit).
 *
 * Example 1:
 *   Input:  prices = [7,1,5,3,6,4]
 *   Output: 5
 *   Why:    Buy on day 1 (price 1), sell on day 4 (price 6): 6 - 1 = 5.
 *
 * Example 2:
 *   Input:  prices = [7,6,4,3,1]
 *   Output: 0
 *   Why:    No profitable trade, so 0.
 *
 * Constraints:
 *   - 1 <= prices.length <= 10^5
 *   - 0 <= prices[i] <= 10^4
 *
 * Hint (only after 25 min stuck): Track the cheapest price so far.
 */
public class Q1_BestTimeToBuyAndSellStock {

    public int maxProfit(int[] prices) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_BestTimeToBuyAndSellStock();
        check(() -> s.maxProfit(new int[] {7, 1, 5, 3, 6, 4}), 5, "buy 1, sell 6");
        check(() -> s.maxProfit(new int[] {7, 6, 4, 3, 1}), 0, "prices only fall");
        check(() -> s.maxProfit(new int[] {5}), 0, "one day: can not trade");
        check(() -> s.maxProfit(new int[] {1, 2}), 1, "two days rising");
        check(() -> s.maxProfit(new int[] {2, 1}), 0, "two days falling");
        check(() -> s.maxProfit(new int[] {3, 3, 3}), 0, "flat prices");
        check(() -> s.maxProfit(new int[] {2, 4, 1}), 2, "min comes after the max: still 2");
        check(() -> s.maxProfit(new int[] {3, 2, 6, 5, 0, 3}), 4, "new low later but smaller gap");
        check(() -> s.maxProfit(new int[] {2, 1, 2, 1, 0, 1, 2}), 2, "best low is near the end");
        check(() -> s.maxProfit(new int[] {0, 10000}), 10000, "max values");
        check(() -> s.maxProfit(range(0, 100000)), 99999, "100000 rising days (needs O(n))");
        check(() -> s.maxProfit(rand(100000, 0, 10000, 31)), 10000, "100000 random days");
        summary();
    }
}
