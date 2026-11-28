package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Subarrays with K Different Integers · Hard
 * https://leetcode.com/problems/subarrays-with-k-different-integers/
 *
 * Count the subarrays with exactly k distinct integers.
 *
 * Example 1:
 *   Input:  nums = [1,2,1,2,3], k = 2
 *   Output: 7
 *   Why:    [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2].
 *
 * Constraints:
 *   - 1 <= nums.length <= 2 * 10^4
 *   - 1 <= nums[i], k <= nums.length
 *
 * Hint (only after 25 min stuck): exactly(k) = atMost(k) - atMost(k - 1).
 */
public class SubarraysWithKDifferentIntegers {

    public int subarraysWithKDistinct(int[] nums, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new SubarraysWithKDifferentIntegers();
        check(() -> s.subarraysWithKDistinct(new int[] {1, 2, 1, 2, 3}, 2), 7, "k = 2");
        check(() -> s.subarraysWithKDistinct(new int[] {1, 2, 1, 3, 4}, 3), 3, "k = 3");
        check(() -> s.subarraysWithKDistinct(new int[] {1}, 1), 1, "one element");
        check(() -> s.subarraysWithKDistinct(new int[] {1, 1, 1}, 1), 6, "all equal, k = 1 → every subarray");
        check(() -> s.subarraysWithKDistinct(new int[] {1, 1, 1}, 2), 0, "all equal, k = 2 → 0");
        check(() -> s.subarraysWithKDistinct(new int[] {1, 2, 3}, 3), 1, "k = n distinct");
        check(() -> s.subarraysWithKDistinct(new int[] {1, 2, 3}, 1), 3, "k = 1, all distinct → n");
        check(() -> s.subarraysWithKDistinct(new int[] {2, 1, 1, 1, 2}, 1), 8, "[2,1,1,1,2], k = 1");
        check(() -> s.subarraysWithKDistinct(new int[] {1, 2, 1, 2, 1, 2}, 2), 15, "alternating, k = 2");
        check(() -> s.subarraysWithKDistinct(new int[] {2, 2, 1, 2, 2, 2, 1, 1}, 2), 23, "[2,2,1,2,2,2,1,1], k = 2");
        check(() -> s.subarraysWithKDistinct(rand(20000, 1, 50, 3), 10),
                24945, "20000 random numbers, k = 10 (O(n^2) is too slow)");
        summary();
    }
}
