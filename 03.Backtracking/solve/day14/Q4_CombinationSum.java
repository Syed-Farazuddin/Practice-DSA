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
 * Example 1:
 *   Input:  candidates = [2,3,6,7], target = 7
 *   Output: [[2,2,3],[7]]
 *   Why:    2 + 2 + 3 and 7. A number can be reused.
 *
 * Example 2:
 *   Input:  candidates = [2], target = 1
 *   Output: []
 *   Why:    Every candidate is bigger than the target.
 *
 * Constraints:
 *   - 1 <= candidates.length <= 30
 *   - 2 <= candidates[i] <= 40, all distinct
 *   - 1 <= target <= 40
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
        checkUnorderedDeep(() -> s.combinationSum(new int[] {2}, 2), lists(new int[][] {{2}}), "one candidate equals target");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {2}, 8),
                lists(new int[][] {{2, 2, 2, 2}}), "one candidate reused 4 times");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {3, 5}, 7), lists(new int[][] {}), "no combination works");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {7, 3, 2}, 18),
                lists(new int[][] {{2, 2, 2, 2, 2, 2, 2, 2, 2}, {2, 2, 2, 2, 2, 2, 3, 3}, {2, 2, 2, 2, 3, 7}, {2, 2, 2, 3, 3, 3, 3}, {2, 2, 7, 7}, {2, 3, 3, 3, 7}, {3, 3, 3, 3, 3, 3}}), "unsorted candidates");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {8, 7, 4, 3}, 11),
                lists(new int[][] {{3, 4, 4}, {3, 8}, {4, 7}}), "[8,7,4,3], target 11");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {5, 10, 8, 4, 3, 12, 9}, 27),
                lists(new int[][] {{3, 3, 3, 3, 3, 3, 3, 3, 3}, {3, 3, 3, 3, 3, 3, 4, 5}, {3, 3, 3, 3, 3, 3, 9}, {3, 3, 3, 3, 3, 4, 4, 4}, {3, 3, 3, 3, 3, 4, 8}, {3, 3, 3, 3, 3, 12}, {3, 3, 3, 3, 5, 5, 5}, {3, 3, 3, 3, 5, 10}, {3, 3, 3, 4, 4, 5, 5}, {3, 3, 3, 4, 4, 10}, {3, 3, 3, 4, 5, 9}, {3, 3, 3, 5, 5, 8}, {3, 3, 3, 8, 10}, {3, 3, 3, 9, 9}, {3, 3, 4, 4, 4, 4, 5}, {3, 3, 4, 4, 4, 9}, {3, 3, 4, 4, 5, 8}, {3, 3, 4, 5, 12}, {3, 3, 4, 8, 9}, {3, 3, 5, 8, 8}, {3, 3, 9, 12}, {3, 4, 4, 4, 4, 4, 4}, {3, 4, 4, 4, 4, 8}, {3, 4, 4, 4, 12}, {3, 4, 4, 8, 8}, {3, 4, 5, 5, 5, 5}, {3, 4, 5, 5, 10}, {3, 4, 8, 12}, {3, 4, 10, 10}, {3, 5, 5, 5, 9}, {3, 5, 9, 10}, {3, 8, 8, 8}, {3, 12, 12}, {4, 4, 4, 5, 5, 5}, {4, 4, 4, 5, 10}, {4, 4, 5, 5, 9}, {4, 4, 9, 10}, {4, 5, 5, 5, 8}, {4, 5, 8, 10}, {4, 5, 9, 9}, {5, 5, 5, 12}, {5, 5, 8, 9}, {5, 10, 12}, {8, 9, 10}, {9, 9, 9}}), "7 candidates, target 27");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {40}, 40), lists(new int[][] {{40}}), "max values");
        checkUnorderedDeep(() -> s.combinationSum(new int[] {2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, 15),
                lists(new int[][] {{2, 2, 2, 2, 2, 2, 3}, {2, 2, 2, 2, 2, 5}, {2, 2, 2, 2, 3, 4}, {2, 2, 2, 2, 7}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 6}, {2, 2, 2, 4, 5}, {2, 2, 2, 9}, {2, 2, 3, 3, 5}, {2, 2, 3, 4, 4}, {2, 2, 3, 8}, {2, 2, 4, 7}, {2, 2, 5, 6}, {2, 2, 11}, {2, 3, 3, 3, 4}, {2, 3, 3, 7}, {2, 3, 4, 6}, {2, 3, 5, 5}, {2, 3, 10}, {2, 4, 4, 5}, {2, 4, 9}, {2, 5, 8}, {2, 6, 7}, {3, 3, 3, 3, 3}, {3, 3, 3, 6}, {3, 3, 4, 5}, {3, 3, 9}, {3, 4, 4, 4}, {3, 4, 8}, {3, 5, 7}, {3, 6, 6}, {4, 4, 7}, {4, 5, 6}, {4, 11}, {5, 5, 5}, {5, 10}, {6, 9}, {7, 8}}), "10 candidates, target 15");
        summary();
    }
}
