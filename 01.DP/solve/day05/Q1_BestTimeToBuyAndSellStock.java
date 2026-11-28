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
        summary();
    }
}
