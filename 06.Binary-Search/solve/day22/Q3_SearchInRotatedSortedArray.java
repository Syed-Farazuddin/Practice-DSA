package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q3 · Search in Rotated Sorted Array · Medium
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * A sorted array of distinct values was rotated. Return the index of target, or -1. O(log n).
 *
 * Hint (only after 25 min stuck): One half around mid is always sorted. Check whether target lies
 * inside that half.
 */
public class Q3_SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {
        // TODO
        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_SearchInRotatedSortedArray();
        check(() -> s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0), 4, "found 0");
        check(() -> s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3), -1, "missing");
        check(() -> s.search(new int[] {1}, 0), -1, "one element");
        summary();
    }
}
