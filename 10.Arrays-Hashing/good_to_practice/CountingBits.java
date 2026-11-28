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
        summary();
    }
}
