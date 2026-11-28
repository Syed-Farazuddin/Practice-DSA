package solve.day23;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 23 · Q5 · Trapping Rain Water · Hard
 * https://leetcode.com/problems/trapping-rain-water/
 *
 * Given bar heights, return how much rain water is trapped.
 *
 * Hint (only after 25 min stuck): Water at i = min(maxLeft, maxRight) - height[i]. Two pointers
 * move the side with the smaller max.
 */
public class Q5_TrappingRainWater {

    public int trap(int[] height) {
        // TODO: solve with a stack, then with two pointers
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_TrappingRainWater();
        check(() -> s.trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6, "example 1");
        check(() -> s.trap(new int[] {4, 2, 0, 3, 2, 5}), 9, "example 2");
        summary();
    }
}
