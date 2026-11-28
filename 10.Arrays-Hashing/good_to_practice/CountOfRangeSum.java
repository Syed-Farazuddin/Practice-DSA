package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Count of Range Sum · Hard
 * https://leetcode.com/problems/count-of-range-sum/
 *
 * Count the subarrays whose sum lies in [lower, upper].
 *
 * Hint (only after 25 min stuck): Prefix sums (long), then merge sort counting pairs j > i with
 * lower <= P[j] - P[i] <= upper.
 */
public class CountOfRangeSum {

    public int countRangeSum(int[] nums, int lower, int upper) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CountOfRangeSum();
        check(() -> s.countRangeSum(new int[] {-2, 5, -1}, -2, 2), 3, "example 1");
        check(() -> s.countRangeSum(new int[] {0}, 0, 0), 1, "example 2");
        summary();
    }
}
