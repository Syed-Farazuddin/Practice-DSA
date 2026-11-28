package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Counting Bits · Easy
 * https://leetcode.com/problems/counting-bits/
 *
 * Return ans where ans[i] is the number of 1 bits in i, for 0 <= i <= n.
 *
 * Example 1:
 *   Input:  n = 2
 *   Output: [0,1,1]
 *   Why:    0 → 0, 1 → 1, 2 (10) → 1.
 *
 * Constraints:
 *   - 0 <= n <= 10^5
 *
 * Hint (only after 25 min stuck): bits[i] = bits[i >> 1] + (i & 1).
 */
public class CountingBits {

    public int[] countBits(int n) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CountingBits();
        check(() -> s.countBits(2), new int[] {0, 1, 1}, "n = 2");
        check(() -> s.countBits(5), new int[] {0, 1, 1, 2, 1, 2}, "n = 5");
        check(() -> s.countBits(0), new int[] {0}, "n = 0");
        check(() -> s.countBits(1), new int[] {0, 1}, "n = 1");
        check(() -> s.countBits(8), new int[] {0, 1, 1, 2, 1, 2, 2, 3, 1}, "n = 8: powers of two have one bit");
        check(() -> s.countBits(15), new int[] {0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2, 3, 2, 3, 3, 4}, "n = 15");
        check(() -> s.countBits(16), new int[] {0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2, 3, 2, 3, 3, 4, 1}, "n = 16");
        check(() -> Arrays.hashCode(s.countBits(100000)), -1167021355, "n = 100000 (compares Arrays.hashCode)");
        summary();
    }
}
