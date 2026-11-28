package solve.day14;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 14 · Q2 · Subsets II · Medium
 * https://leetcode.com/problems/subsets-ii/
 *
 * Same as Subsets, but nums may contain duplicates. The answer must not contain duplicate subsets.
 *
 * Example 1:
 *   Input:  nums = [1,2,2]
 *   Output: [[],[1],[2],[1,2],[2,2],[1,2,2]]
 *   Why:    [2] and [1,2] appear only once even though there are two 2s.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10
 *   - -10 <= nums[i] <= 10
 *
 * Hint (only after 25 min stuck): Sort first. In the loop, skip nums[i] when i > start and nums[i]
 * == nums[i-1].
 */
public class Q2_SubsetsII {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_SubsetsII();
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {1, 2, 2}),
                lists(new int[][] {{}, {1}, {2}, {1, 2}, {2, 2}, {1, 2, 2}}), "[1,2,2]");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {0}), lists(new int[][] {{}, {0}}), "[0]");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {1, 1}), lists(new int[][] {{}, {1}, {1, 1}}), "[1,1]");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {2, 2, 2}),
                lists(new int[][] {{}, {2}, {2, 2}, {2, 2, 2}}), "all the same");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {4, 4, 4, 1, 4}),
                lists(new int[][] {{}, {1}, {4}, {1, 4}, {4, 4}, {1, 4, 4}, {4, 4, 4}, {1, 4, 4, 4}, {4, 4, 4, 4}, {1, 4, 4, 4, 4}}), "[4,4,4,1,4]");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {2, 1, 2}),
                lists(new int[][] {{}, {1}, {2}, {1, 2}, {2, 2}, {1, 2, 2}}), "duplicates not adjacent in the input");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {1, 2, 3}),
                lists(new int[][] {{}, {1}, {2}, {3}, {1, 2}, {1, 3}, {2, 3}, {1, 2, 3}}), "no duplicates at all");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {-1, 1, -1, 1}),
                lists(new int[][] {{}, {-1}, {1}, {-1, -1}, {-1, 1}, {1, 1}, {-1, -1, 1}, {-1, 1, 1}, {-1, -1, 1, 1}}), "[-1,1,-1,1]");
        checkUnorderedDeep(() -> s.subsetsWithDup(new int[] {5, 5, 5, 5, 5, 5, 5, 5, 5, 5}),
                lists(new int[][] {{}, {5}, {5, 5}, {5, 5, 5}, {5, 5, 5, 5}, {5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5, 5, 5, 5}}), "ten 5s → 11 subsets");
        check(() -> s.subsetsWithDup(new int[] {1, 1, 2, 2, 3, 3, 4, 4, 5, 5}).size(), 243, "five pairs → 3^5 = 243 subsets");
        summary();
    }
}
