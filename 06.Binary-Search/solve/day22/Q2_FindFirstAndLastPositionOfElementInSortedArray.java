package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q2 · Find First and Last Position of Element in Sorted Array · Medium
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Return [first, last] index of target in the sorted array, or [-1, -1]. O(log n).
 *
 * Hint (only after 25 min stuck): Two binary searches: lower bound of target, and lower bound of
 * target + 1, minus one.
 */
public class Q2_FindFirstAndLastPositionOfElementInSortedArray {

    public int[] searchRange(int[] nums, int target) {
        // TODO
        return new int[] {-1, -1};
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_FindFirstAndLastPositionOfElementInSortedArray();
        check(() -> s.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8), new int[] {3, 4}, "two 8s");
        check(() -> s.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 6), new int[] {-1, -1}, "missing");
        check(() -> s.searchRange(new int[] {}, 0), new int[] {-1, -1}, "empty");
        summary();
    }
}
