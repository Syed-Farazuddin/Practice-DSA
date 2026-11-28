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
        summary();
    }
}
