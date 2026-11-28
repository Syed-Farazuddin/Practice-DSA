package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q5 · Median of Two Sorted Arrays · Hard
 * https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * Return the median of the two sorted arrays combined, in O(log(m + n)).
 *
 * Example 1:
 *   Input:  nums1 = [1,3], nums2 = [2]
 *   Output: 2.0
 *   Why:    Merged: [1,2,3] → 2.
 *
 * Example 2:
 *   Input:  nums1 = [1,2], nums2 = [3,4]
 *   Output: 2.5
 *   Why:    Merged: [1,2,3,4] → (2 + 3) / 2 = 2.5.
 *
 * Constraints:
 *   - 0 <= m, n <= 1000, 1 <= m + n <= 2000
 *   - -10^6 <= values <= 10^6
 *   - both arrays are sorted
 *
 * Hint (only after 25 min stuck): Binary search the cut in the smaller array so that both left
 * halves together hold half the elements.
 */
public class Q5_MedianOfTwoSortedArrays {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // TODO
        return 0.0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_MedianOfTwoSortedArrays();
        checkClose(() -> s.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}), 2.0, "odd total");
        checkClose(() -> s.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}), 2.5, "even total");
        checkClose(() -> s.findMedianSortedArrays(new int[] {}, new int[] {1}), 1.0, "first empty");
        checkClose(() -> s.findMedianSortedArrays(new int[] {2}, new int[] {}), 2.0, "second empty");
        checkClose(() -> s.findMedianSortedArrays(new int[] {}, new int[] {2, 3}), 2.5, "first empty, even");
        checkClose(() -> s.findMedianSortedArrays(new int[] {1, 1}, new int[] {1, 1}), 1.0, "all equal");
        checkClose(() -> s.findMedianSortedArrays(new int[] {1, 2}, new int[] {-1, 3}), 1.5, "interleaved");
        checkClose(() -> s.findMedianSortedArrays(new int[] {1, 3, 5, 7}, new int[] {2, 4, 6}), 4.0, "alternating");
        checkClose(() -> s.findMedianSortedArrays(new int[] {1, 2, 3}, new int[] {4, 5, 6, 7, 8}), 4.5, "no overlap");
        checkClose(() -> s.findMedianSortedArrays(new int[] {10, 20, 30}, new int[] {1}), 15.0, "short second array");
        checkClose(() -> s.findMedianSortedArrays(new int[] {-1000000, 1000000}, new int[] {1000000}),
                1000000.0, "extreme values");
        checkClose(() -> s.findMedianSortedArrays(new int[] {1000000}, new int[] {1000000}), 1000000.0, "two equal max values");
        checkClose(() -> s.findMedianSortedArrays(range(0, 1000), range(1000, 2000)), 999.5, "1000 + 1000 numbers");
        summary();
    }
}
