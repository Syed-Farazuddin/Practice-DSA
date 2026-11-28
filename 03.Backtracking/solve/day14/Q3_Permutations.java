package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q3 · Permutations · Medium
 * https://leetcode.com/problems/permutations/
 *
 * Return all permutations of distinct integers nums, in any order.
 *
 * Hint (only after 25 min stuck): A used[] array, or swap elements into place.
 */
public class Q3_Permutations {

    public List<List<Integer>> permute(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_Permutations();
        checkUnordered(() -> s.permute(new int[] {1, 2, 3}),
                lists(new int[][] {{1, 2, 3}, {1, 3, 2}, {2, 1, 3}, {2, 3, 1}, {3, 1, 2}, {3, 2, 1}}), "[1,2,3]");
        checkUnordered(() -> s.permute(new int[] {0, 1}), lists(new int[][] {{0, 1}, {1, 0}}), "[0,1]");
        checkUnordered(() -> s.permute(new int[] {1}), lists(new int[][] {{1}}), "[1]");
        summary();
    }
}
