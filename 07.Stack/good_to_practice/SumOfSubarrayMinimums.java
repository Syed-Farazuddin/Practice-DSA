package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Sum of Subarray Minimums · Medium
 * https://leetcode.com/problems/sum-of-subarray-minimums/
 *
 * Return the sum of min(b) over every contiguous subarray b, modulo 1_000_000_007.
 *
 * Hint (only after 25 min stuck): Contribution: arr[i] is the min of (left count) * (right count)
 * subarrays. Find them with monotonic stacks.
 */
public class SumOfSubarrayMinimums {

    public int sumSubarrayMins(int[] arr) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new SumOfSubarrayMinimums();
        check(() -> s.sumSubarrayMins(new int[] {3, 1, 2, 4}), 17, "example 1");
        check(() -> s.sumSubarrayMins(new int[] {11, 81, 94, 43, 3}), 444, "example 2");
        summary();
    }
}
