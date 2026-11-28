package solve.day23;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 23 · Q4 · Largest Rectangle in Histogram · Hard
 * https://leetcode.com/problems/largest-rectangle-in-histogram/
 *
 * Return the area of the largest rectangle that fits in the histogram (bar width 1).
 *
 * Hint (only after 25 min stuck): For each bar, find the previous and next smaller bar with a
 * monotonic increasing stack.
 */
public class Q4_LargestRectangleInHistogram {

    public int largestRectangleArea(int[] heights) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LargestRectangleInHistogram();
        check(() -> s.largestRectangleArea(new int[] {2, 1, 5, 6, 2, 3}), 10, "5 and 6 → 10");
        check(() -> s.largestRectangleArea(new int[] {2, 4}), 4, "[2,4]");
        summary();
    }
}
