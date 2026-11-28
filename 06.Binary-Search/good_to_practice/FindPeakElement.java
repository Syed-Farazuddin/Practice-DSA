package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Find Peak Element · Medium
 * https://leetcode.com/problems/find-peak-element/
 *
 * Return the index of any element strictly greater than its neighbours (outside the array is
 * -infinity).
 *
 * Hint (only after 25 min stuck): If nums[mid] < nums[mid + 1], a peak exists to the right.
 */
public class FindPeakElement {

    public int findPeakElement(int[] nums) {
        // TODO
        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FindPeakElement();
        check(() -> s.findPeakElement(new int[] {1, 2, 3, 1}), 2, "peak at 3");
        check(() -> isPeak(new int[] {1, 2, 1, 3, 5, 6, 4}, s.findPeakElement(new int[] {1, 2, 1, 3, 5, 6, 4})), true, "any peak");
        check(() -> s.findPeakElement(new int[] {1}), 0, "one element");
        summary();
    }

    // ---------------------------------------------------------- helpers for the tests

    static boolean isPeak(int[] nums, int i) {
        if (i < 0 || i >= nums.length) return false;
        boolean left = i == 0 || nums[i] > nums[i - 1];
        boolean right = i == nums.length - 1 || nums[i] > nums[i + 1];
        return left && right;
    }
}
