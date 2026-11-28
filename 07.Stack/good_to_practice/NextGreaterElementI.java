package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Next Greater Element I · Easy
 * https://leetcode.com/problems/next-greater-element-i/
 *
 * For each value in nums1 (a subset of nums2), find the first greater value to its right in nums2,
 * or -1.
 *
 * Hint (only after 25 min stuck): Monotonic stack over nums2 filling a map value → next greater.
 */
public class NextGreaterElementI {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new NextGreaterElementI();
        check(() -> s.nextGreaterElement(new int[] {4, 1, 2}, new int[] {1, 3, 4, 2}), new int[] {-1, 3, -1}, "example 1");
        check(() -> s.nextGreaterElement(new int[] {2, 4}, new int[] {1, 2, 3, 4}), new int[] {3, -1}, "example 2");
        summary();
    }
}
