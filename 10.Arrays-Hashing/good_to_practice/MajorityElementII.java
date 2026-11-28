package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Majority Element II · Medium
 * https://leetcode.com/problems/majority-element-ii/
 *
 * Return every element that appears more than n/3 times, in O(1) extra space.
 *
 * Example 1:
 *   Input:  nums = [1,2]
 *   Output: [1,2]
 *   Why:    n/3 = 0, so both appear "more than n/3" times.
 *
 * Constraints:
 *   - 1 <= nums.length <= 5 * 10^4
 *   - -10^9 <= nums[i] <= 10^9
 *
 * Hint (only after 25 min stuck): Boyer-Moore voting with two candidates, then a second pass to
 * verify the counts.
 */
public class MajorityElementII {

    public List<Integer> majorityElement(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MajorityElementII();
        checkUnordered(() -> s.majorityElement(new int[] {3, 2, 3}), list(3), "example 1");
        checkUnordered(() -> s.majorityElement(new int[] {1}), list(1), "example 2");
        checkUnordered(() -> s.majorityElement(new int[] {1, 2}), list(1, 2), "example 3");
        checkUnordered(() -> s.majorityElement(new int[] {1, 2, 3}), list(), "three distinct → none");
        checkUnordered(() -> s.majorityElement(new int[] {2, 2}), list(2), "one value, twice");
        checkUnordered(() -> s.majorityElement(new int[] {1, 1, 1, 3, 3, 2, 2, 2}), list(1, 2), "[1,1,1,3,3,2,2,2] → [1,2]");
        checkUnordered(() -> s.majorityElement(new int[] {1, 2, 3, 4}), list(), "four distinct → none");
        checkUnordered(() -> s.majorityElement(new int[] {4, 4, 4, 4, 1, 2, 3}), list(4), "one clear majority");
        checkUnordered(() -> s.majorityElement(new int[] {0, 0, 0}), list(0), "zeros");
        checkUnordered(() -> s.majorityElement(new int[] {1, 1, 2, 2, 3, 3}), list(), "exactly n/3 is not enough");
        checkUnordered(() -> s.majorityElement(new int[] {-1000000000, -1000000000, 1000000000}),
                list(-1000000000), "extreme values");
        checkUnordered(() -> s.majorityElement(new int[] {2, 1, 1, 3, 1, 4, 5, 6}), list(1), "1 appears 3 of 8 times");
        summary();
    }
}
