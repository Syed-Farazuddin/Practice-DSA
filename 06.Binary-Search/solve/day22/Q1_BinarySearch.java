package solve.day22;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 22 · Q1 · Binary Search · Easy
 * https://leetcode.com/problems/binary-search/
 *
 * Return the index of target in the sorted array nums, or -1.
 *
 * Hint (only after 25 min stuck): lo <= hi loop, mid = lo + (hi - lo) / 2.
 */
public class Q1_BinarySearch {

    public int search(int[] nums, int target) {
        // TODO
        return -1;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_BinarySearch();
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, 9), 4, "found");
        check(() -> s.search(new int[] {-1, 0, 3, 5, 9, 12}, 2), -1, "missing");
        summary();
    }
}
