package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Online Stock Span · Medium
 * https://leetcode.com/problems/online-stock-span/
 *
 * next(price) returns how many consecutive days (ending today) had a price <= today's price.
 *
 * Hint (only after 25 min stuck): Stack of (price, span); pop and add spans while the top price is
 * <= today.
 */
public class OnlineStockSpan {

    public OnlineStockSpan() {
        // TODO
    }

    public int next(int price) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var sp = new OnlineStockSpan();
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] spans = {1, 1, 1, 2, 1, 4, 6};
        for (int i = 0; i < prices.length; i++) {
            int p = prices[i];
            check(() -> sp.next(p), spans[i], "next(" + p + ")");
        }
        summary();
    }
}
