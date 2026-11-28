package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q4 · Combination Sum · Medium
 * https://leetcode.com/problems/combination-sum/
 *
 * Return all unique combinations of candidates (distinct, reusable) that sum to target.
 *
 * Hint (only after 25 min stuck): When you pick candidates[i], recurse with i again (reuse
 * allowed), not i + 1.
 */
public class Q4_CombinationSum {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_CombinationSum();
        checkUnorderedDeep(() -> s.combinationSum(new int[] {2, 3, 6, 7}, 7), lists(new int[][] {{2, 2, 3}, {7}}), "target 7");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {2, 3, 5}, 8),
                lists(new int[][] {{2, 2, 2, 2}, {2, 3, 3}, {3, 5}}), "target 8");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {2}, 1), lists(new int[][] {}), "impossible");
        summary();
    }
}
