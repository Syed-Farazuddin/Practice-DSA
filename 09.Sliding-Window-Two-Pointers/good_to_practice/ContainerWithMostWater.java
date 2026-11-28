package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Container With Most Water · Medium
 * https://leetcode.com/problems/container-with-most-water/
 *
 * Pick two lines that, with the x-axis, hold the most water. Return that amount.
 *
 * Example 1:
 *   Input:  height = [1,8,6,2,5,4,8,3,7]
 *   Output: 49
 *   Why:    Lines at index 1 (8) and 8 (7): min(8, 7) · 7 = 49.
 *
 * Constraints:
 *   - 2 <= n <= 10^5
 *   - 0 <= height[i] <= 10^4
 *
 * Hint (only after 25 min stuck): Two pointers; always move the shorter line inward.
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new ContainerWithMostWater();
        check(() -> s.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}), 49, "example 1");
        check(() -> s.maxArea(new int[] {1, 1}), 1, "example 2");
        check(() -> s.maxArea(new int[] {0, 0}), 0, "zero heights");
        check(() -> s.maxArea(new int[] {4, 3, 2, 1, 4}), 16, "the two ends");
        check(() -> s.maxArea(new int[] {1, 2, 1}), 2, "[1,2,1]");
        check(() -> s.maxArea(new int[] {1, 2, 4, 3}), 4, "[1,2,4,3]");
        check(() -> s.maxArea(new int[] {2, 3, 4, 5, 18, 17, 6}), 17, "two tall lines next to each other");
        check(() -> s.maxArea(new int[] {10000, 1, 1, 1, 10000}), 40000, "tall ends");
        check(() -> s.maxArea(new int[] {1, 10000, 10000, 1}), 10000, "tall middle");
        check(() -> s.maxArea(filled(100000, 10000)), 999990000, "100000 lines of 10000 → 999990000 (O(n^2) is too slow)");
        check(() -> s.maxArea(rand(100000, 0, 10000, 17)), 990522000, "100000 random lines");
        summary();
    }
}
