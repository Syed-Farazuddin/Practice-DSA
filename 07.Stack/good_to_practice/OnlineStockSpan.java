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
 * Example 1:
 *   Input:  ["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
 *           [[], [100], [80], [60], [70], [60], [75], [85]]
 *   Output: [null, 1, 1, 1, 2, 1, 4, 6]
 *
 * Constraints:
 *   - 1 <= price <= 10^5
 *   - at most 10^4 calls to next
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
        System.out.println("\n— LeetCode example —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(100), 1, "next(100) → 1");
            check(() -> sp.next(80), 1, "next(80) → 1");
            check(() -> sp.next(60), 1, "next(60) → 1");
            check(() -> sp.next(70), 2, "next(70) → 2");
            check(() -> sp.next(60), 1, "next(60) → 1");
            check(() -> sp.next(75), 4, "next(75) → 4");
            check(() -> sp.next(85), 6, "next(85) → 6");
        }
        System.out.println("\n— first day is always 1 —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(5), 1, "next(5) → 1");
        }
        System.out.println("\n— rising prices: span grows —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(1), 1, "next(1) → 1");
            check(() -> sp.next(2), 2, "next(2) → 2");
            check(() -> sp.next(3), 3, "next(3) → 3");
            check(() -> sp.next(4), 4, "next(4) → 4");
            check(() -> sp.next(5), 5, "next(5) → 5");
        }
        System.out.println("\n— falling prices: always 1 —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(5), 1, "next(5) → 1");
            check(() -> sp.next(4), 1, "next(4) → 1");
            check(() -> sp.next(3), 1, "next(3) → 1");
            check(() -> sp.next(2), 1, "next(2) → 1");
            check(() -> sp.next(1), 1, "next(1) → 1");
        }
        System.out.println("\n— equal prices count (<=) —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(7), 1, "next(7) → 1");
            check(() -> sp.next(7), 2, "next(7) → 2");
            check(() -> sp.next(7), 3, "next(7) → 3");
            check(() -> sp.next(7), 4, "next(7) → 4");
        }
        System.out.println("\n— dip then a new high —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(31), 1, "next(31) → 1");
            check(() -> sp.next(41), 2, "next(41) → 2");
            check(() -> sp.next(48), 3, "next(48) → 3");
            check(() -> sp.next(59), 4, "next(59) → 4");
            check(() -> sp.next(79), 5, "next(79) → 5");
            check(() -> sp.next(29), 1, "next(29) → 1");
            check(() -> sp.next(30), 2, "next(30) → 2");
            check(() -> sp.next(100), 8, "next(100) → 8");
        }
        System.out.println("\n— big values —");
        {
            var sp = new OnlineStockSpan();
            check(() -> sp.next(100000), 1, "next(100000) → 1");
            check(() -> sp.next(1), 1, "next(1) → 1");
            check(() -> sp.next(100000), 3, "next(100000) → 3");
        }
        summary();
    }
}
