package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Find Minimum in Rotated Sorted Array · Medium
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 *
 * Return the minimum of a rotated sorted array of distinct values. O(log n).
 *
 * Hint (only after 25 min stuck): Compare nums[mid] with nums[hi].
 */
public class FindMinimumInRotatedSortedArray {

    public int findMin(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FindMinimumInRotatedSortedArray();
        check(() -> s.findMin(new int[] {3, 4, 5, 1, 2}), 1, "example 1");
        check(() -> s.findMin(new int[] {4, 5, 6, 7, 0, 1, 2}), 0, "example 2");
        check(() -> s.findMin(new int[] {11, 13, 15, 17}), 11, "not rotated");
        summary();
    }
}
