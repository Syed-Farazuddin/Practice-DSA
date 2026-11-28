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
 * Example 1:
 *   Input:  k = 2, prices = [2,4,1]
 *   Output: 2
 *   Why:    Buy at 2, sell at 4.
 *
 * Example 2:
 *   Input:  k = 2, prices = [3,2,6,5,0,3]
 *   Output: 7
 *   Why:    Buy 2 sell 6 (+4), buy 0 sell 3 (+3).
 *
 * Constraints:
 *   - 1 <= k <= 100
 *   - 1 <= prices.length <= 1000
 *   - 0 <= prices[i] <= 1000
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
        check(() -> s.maxProfit(1, new int[] {5}), 0, "one day");
        check(() -> s.maxProfit(1, new int[] {1, 5, 2, 8}), 7, "k = 1: only the single best trade");
        check(() -> s.maxProfit(2, new int[] {1, 5, 2, 8}), 10, "k = 2: both swings");
        check(() -> s.maxProfit(100, new int[] {1, 5, 2, 8}), 10, "k bigger than the number of swings");
        check(() -> s.maxProfit(3, new int[] {5, 4, 3, 2, 1}), 0, "falling prices → 0");
        check(() -> s.maxProfit(2, new int[] {1, 2, 4, 2, 5, 7, 2, 4, 9, 0}), 13, "k = 2, 10 days");
        check(() -> s.maxProfit(4, new int[] {1, 2, 4, 2, 5, 7, 2, 4, 9, 0}), 15, "k = 4, 10 days");
        check(() -> s.maxProfit(2, new int[] {3, 3, 5, 0, 0, 3, 1, 4}), 6, "k = 2, [3,3,5,0,0,3,1,4] → 6");
        check(() -> s.maxProfit(1, new int[] {0, 1000}), 1000, "max prices");
        check(() -> s.maxProfit(100, rand(1000, 0, 1000, 99)), 84883, "k = 100, 1000 days");
        summary();
    }
}
