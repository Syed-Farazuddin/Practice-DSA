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
 * Example 1:
 *   Input:  arr = [3,1,2,4]
 *   Output: 17
 *   Why:    Minimums of all 10 subarrays: 3,1,2,4,1,1,2,1,1,1 → 17.
 *
 * Constraints:
 *   - 1 <= arr.length <= 3 * 10^4
 *   - 1 <= arr[i] <= 3 * 10^4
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
        check(() -> s.sumSubarrayMins(new int[] {5}), 5, "one element");
        check(() -> s.sumSubarrayMins(new int[] {1, 1}), 3, "duplicates (count each subarray once!)");
        check(() -> s.sumSubarrayMins(new int[] {2, 2, 2}), 12, "all equal");
        check(() -> s.sumSubarrayMins(new int[] {1, 2, 3}), 10, "increasing");
        check(() -> s.sumSubarrayMins(new int[] {3, 2, 1}), 10, "decreasing");
        check(() -> s.sumSubarrayMins(new int[] {71, 55, 82, 55}), 593, "equal minimums far apart");
        check(() -> s.sumSubarrayMins(new int[] {30000, 30000, 30000, 30000, 30000, 30000, 30000, 30000, 30000, 30000}),
                1650000, "max values");
        check(() -> s.sumSubarrayMins(filled(30000, 30000)), 449905500, "30000 copies of 30000: needs the modulo and long math");
        check(() -> s.sumSubarrayMins(rand(30000, 1, 30000, 1)), 247361363, "30000 random numbers (O(n^2) is too slow)");
        summary();
    }
}
