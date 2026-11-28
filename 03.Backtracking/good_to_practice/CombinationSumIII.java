package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Combination Sum III · Medium
 * https://leetcode.com/problems/combination-sum-iii/
 *
 * Find all combinations of k distinct numbers from 1-9 that sum to n.
 *
 * Example 1:
 *   Input:  k = 3, n = 7
 *   Output: [[1,2,4]]
 *   Why:    Only 1 + 2 + 4.
 *
 * Example 2:
 *   Input:  k = 4, n = 1
 *   Output: []
 *   Why:    Four distinct numbers from 1-9 sum to at least 10.
 *
 * Constraints:
 *   - 2 <= k <= 9
 *   - 1 <= n <= 60
 *
 * Hint (only after 25 min stuck): Combinations of 1..9 with two stopping conditions: size k and
 * sum n.
 */
public class CombinationSumIII {

    public List<List<Integer>> combinationSum3(int k, int n) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CombinationSumIII();
        checkUnorderedDeep(() -> s.combinationSum3(3, 7), lists(new int[][] {{1, 2, 4}}), "k = 3, n = 7");
        checkUnorderedDeep(() -> s.combinationSum3(3, 9), lists(new int[][] {{1, 2, 6}, {1, 3, 5}, {2, 3, 4}}), "k = 3, n = 9");
        checkUnorderedDeep(() -> s.combinationSum3(4, 1), lists(new int[][] {}), "impossible");
        checkUnorderedDeep(() -> s.combinationSum3(2, 3), lists(new int[][] {{1, 2}}), "k = 2, n = 3");
        checkUnorderedDeep(() -> s.combinationSum3(2, 18), lists(new int[][] {}), "k = 2, n = 18: 9 + 9 is not allowed");
        checkUnorderedDeep(() -> s.combinationSum3(2, 17), lists(new int[][] {{8, 9}}), "k = 2, n = 17");
        checkUnorderedDeep(() -> s.combinationSum3(9, 45),
                lists(new int[][] {{1, 2, 3, 4, 5, 6, 7, 8, 9}}), "k = 9: all of 1..9");
        checkUnorderedDeep(() -> s.combinationSum3(9, 46), lists(new int[][] {}), "k = 9, n = 46: impossible");
        checkUnorderedDeep(() -> s.combinationSum3(3, 15),
                lists(new int[][] {{1, 5, 9}, {1, 6, 8}, {2, 4, 9}, {2, 5, 8}, {2, 6, 7}, {3, 4, 8}, {3, 5, 7}, {4, 5, 6}}), "k = 3, n = 15");
        checkUnorderedDeep(() -> s.combinationSum3(4, 24),
                lists(new int[][] {{1, 6, 8, 9}, {2, 5, 8, 9}, {2, 6, 7, 9}, {3, 4, 8, 9}, {3, 5, 7, 9}, {3, 6, 7, 8}, {4, 5, 6, 9}, {4, 5, 7, 8}}), "k = 4, n = 24");
        checkUnorderedDeep(() -> s.combinationSum3(5, 60), lists(new int[][] {}), "n bigger than any possible sum");
        summary();
    }
}
