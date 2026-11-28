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
        summary();
    }
}
