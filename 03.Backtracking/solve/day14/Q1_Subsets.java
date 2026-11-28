package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q1 · Subsets · Medium
 * https://leetcode.com/problems/subsets/
 *
 * Return all subsets (the power set) of nums, whose elements are distinct. Any order.
 *
 * Hint (only after 25 min stuck): At each index: take it or skip it. Add the current list at every
 * leaf.
 */
public class Q1_Subsets {

    public List<List<Integer>> subsets(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_Subsets();
        checkUnorderedDeep(() -> s.subsets(new int[] {1, 2, 3}),
                lists(new int[][] {{}, {1}, {2}, {1, 2}, {3}, {1, 3}, {2, 3}, {1, 2, 3}}), "[1,2,3]");
        checkUnorderedDeep(() -> s.subsets(new int[] {0}), lists(new int[][] {{}, {0}}), "[0]");
        summary();
    }
}
