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
        summary();
    }
}
