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
        summary();
    }
}
