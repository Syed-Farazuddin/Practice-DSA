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
        summary();
    }
}
