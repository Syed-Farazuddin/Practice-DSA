package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q3 · 3Sum · Medium
 * https://leetcode.com/problems/3sum/
 *
 * Return all unique triplets that sum to 0.
 *
 * Hint (only after 25 min stuck): Sort; fix i, then Two Sum II on the rest. Skip equal values to
 * avoid duplicates.
 */
public class Q3_ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_ThreeSum();
        checkUnorderedDeep(() -> s.threeSum(new int[] {-1, 0, 1, 2, -1, -4}), lists(new int[][] {{-1, -1, 2}, {-1, 0, 1}}), "example 1");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 1, 1}), lists(new int[][] {}), "none");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 0, 0}), lists(new int[][] {{0, 0, 0}}), "zeros");
        summary();
    }
}
