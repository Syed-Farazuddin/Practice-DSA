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
 * Example 1:
 *   Input:  heights = [2,1,5,6,2,3]
 *   Output: 10
 *   Why:    Bars 5 and 6 together make a 5 x 2 rectangle.
 *
 * Constraints:
 *   - 1 <= heights.length <= 10^5
 *   - 0 <= heights[i] <= 10^4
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
        check(() -> s.largestRectangleArea(new int[] {0}), 0, "single zero bar");
        check(() -> s.largestRectangleArea(new int[] {7}), 7, "single bar");
        check(() -> s.largestRectangleArea(new int[] {1, 1, 1, 1}), 4, "flat → width wins");
        check(() -> s.largestRectangleArea(new int[] {1, 2, 3, 4, 5}), 9, "increasing");
        check(() -> s.largestRectangleArea(new int[] {5, 4, 3, 2, 1}), 9, "decreasing");
        check(() -> s.largestRectangleArea(new int[] {2, 0, 2}), 2, "a zero splits the histogram");
        check(() -> s.largestRectangleArea(new int[] {4, 2, 0, 3, 2, 5}), 6, "[4,2,0,3,2,5] → 6");
        check(() -> s.largestRectangleArea(new int[] {6, 2, 5, 4, 5, 1, 6}), 12, "[6,2,5,4,5,1,6] → 12");
        check(() -> s.largestRectangleArea(new int[] {10000, 10000}), 20000, "max heights");
        check(() -> s.largestRectangleArea(range(1, 10001)), 25005000, "10000 increasing bars");
        check(() -> s.largestRectangleArea(filled(100000, 10000)),
                1000000000, "100000 bars of 10000: area 10^9 (O(n^2) is too slow)");
        summary();
    }
}
