package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q2 · Two Sum II - Input Array Is Sorted · Medium
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 *
 * numbers is sorted. Return the 1-indexed positions [i, j] of the two numbers that add up to
 * target.
 *
 * Hint (only after 25 min stuck): Left and right pointers: sum too small → move left up; too big →
 * move right down.
 */
public class Q2_TwoSumIIInputArrayIsSorted {

    public int[] twoSum(int[] numbers, int target) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_TwoSumIIInputArrayIsSorted();
        check(() -> s.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {1, 2}, "example 1");
        check(() -> s.twoSum(new int[] {2, 3, 4}, 6), new int[] {1, 3}, "example 2");
        check(() -> s.twoSum(new int[] {-1, 0}, -1), new int[] {1, 2}, "negatives");
        summary();
    }
}
