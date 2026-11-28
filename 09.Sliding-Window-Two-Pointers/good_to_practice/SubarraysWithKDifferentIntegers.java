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
        summary();
    }
}
