package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q6 · Subarray Sum Equals K · Medium
 * https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Count the contiguous subarrays whose sum equals k (numbers may be negative).
 *
 * Hint (only after 25 min stuck): Prefix sums + HashMap of how often each prefix sum appeared.
 * Seed it with {0: 1}.
 */
public class Q6_SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_SubarraySumEqualsK();
        check(() -> s.subarraySum(new int[] {1, 1, 1}, 2), 2, "example 1");
        check(() -> s.subarraySum(new int[] {1, 2, 3}, 3), 2, "example 2");
        check(() -> s.subarraySum(new int[] {1, -1, 0}, 0), 3, "negatives");
        summary();
    }
}
