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
 * Example 1:
 *   Input:  nums = [3,2,1,5,6,4], k = 2
 *   Output: 5
 *   Why:    Sorted descending: 6, 5, ... The 2nd largest is 5.
 *
 * Example 2:
 *   Input:  nums = [3,2,3,1,2,4,5,5,6], k = 4
 *   Output: 4
 *   Why:    Duplicates count: 6, 5, 5, 4 → 4.
 *
 * Constraints:
 *   - 1 <= k <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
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
        check(() -> s.findKthLargest(new int[] {1}, 1), 1, "one element");
        check(() -> s.findKthLargest(new int[] {2, 1}, 1), 2, "k = 1: the max");
        check(() -> s.findKthLargest(new int[] {2, 1}, 2), 1, "k = n: the min");
        check(() -> s.findKthLargest(new int[] {7, 7, 7, 7}, 3), 7, "all equal");
        check(() -> s.findKthLargest(new int[] {-1, -5, -3}, 2), -3, "negatives");
        check(() -> s.findKthLargest(new int[] {-10000, 10000, 0}, 3), -10000, "extreme values");
        check(() -> s.findKthLargest(new int[] {5, 2, 4, 1, 3, 6, 0}, 4), 3, "[5,2,4,1,3,6,0], k = 4");
        check(() -> s.findKthLargest(filled(100000, 1), 50000), 1, "100000 equal numbers (naive quickselect goes O(n^2) here)");
        check(() -> s.findKthLargest(range(0, 100000), 1), 99999, "100000 sorted numbers, k = 1");
        check(() -> s.findKthLargest(rand(100000, -10000, 10000, 2), 777), 9841, "100000 random numbers");
        summary();
    }
}
