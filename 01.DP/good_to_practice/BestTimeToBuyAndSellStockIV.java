package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Best Time to Buy and Sell Stock IV · Hard
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 *
 * You may complete at most k transactions (buy then sell). Return the maximum profit.
 *
 * Hint (only after 25 min stuck): State (day, holding, transactions left). A sale uses up one
 * transaction.
 */
public class BestTimeToBuyAndSellStockIV {

    public int maxProfit(int k, int[] prices) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new BestTimeToBuyAndSellStockIV();
        check(() -> s.maxProfit(2, new int[] {2, 4, 1}), 2, "k = 2, [2,4,1]");
        check(() -> s.maxProfit(2, new int[] {3, 2, 6, 5, 0, 3}), 7, "k = 2, [3,2,6,5,0,3]");
        summary();
    }
}
