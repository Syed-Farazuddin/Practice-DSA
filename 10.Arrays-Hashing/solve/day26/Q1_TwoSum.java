package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q1 · Two Sum · Easy
 * https://leetcode.com/problems/two-sum/
 *
 * Return the indices of the two numbers that add up to target (any order).
 *
 * Hint (only after 25 min stuck): HashMap from value to index; look up target - nums[i] before
 * inserting nums[i].
 */
public class Q1_TwoSum {

    public int[] twoSum(int[] nums, int target) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_TwoSum();
        checkUnorderedArray(() -> s.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {0, 1}, "example 1");
        checkUnorderedArray(() -> s.twoSum(new int[] {3, 2, 4}, 6), new int[] {1, 2}, "example 2");
        checkUnorderedArray(() -> s.twoSum(new int[] {3, 3}, 6), new int[] {0, 1}, "duplicates");
        summary();
    }
}
