package solve.day21;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 21 · Q2 · Kth Largest Element in an Array · Medium
 * https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * Return the kth largest element (in sorted order, not distinct).
 *
 * Hint (only after 25 min stuck): Min-heap of size k: its top is the answer. (Quickselect is O(n)
 * on average.)
 */
public class Q2_KthLargestElementInAnArray {

    public int findKthLargest(int[] nums, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_KthLargestElementInAnArray();
        check(() -> s.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2), 5, "k = 2");
        check(() -> s.findKthLargest(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4, "k = 4");
        summary();
    }
}
