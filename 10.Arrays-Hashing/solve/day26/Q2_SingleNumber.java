package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q2 · Single Number · Easy
 * https://leetcode.com/problems/single-number/
 *
 * Every element appears twice except one. Find it in O(n) time and O(1) space.
 *
 * Hint (only after 25 min stuck): a ^ a = 0 and a ^ 0 = a. XOR everything.
 */
public class Q2_SingleNumber {

    public int singleNumber(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_SingleNumber();
        check(() -> s.singleNumber(new int[] {2, 2, 1}), 1, "example 1");
        check(() -> s.singleNumber(new int[] {4, 1, 2, 1, 2}), 4, "example 2");
        check(() -> s.singleNumber(new int[] {1}), 1, "one element");
        summary();
    }
}
