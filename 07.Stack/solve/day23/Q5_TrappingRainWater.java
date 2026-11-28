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
 * Example 1:
 *   Input:  height = [0,1,0,2,1,0,1,3,2,1,2,1]
 *   Output: 6
 *   Why:    6 units of water sit in the dips.
 *
 * Constraints:
 *   - 1 <= n <= 2 * 10^4
 *   - 0 <= height[i] <= 10^5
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
        check(() -> s.trap(new int[] {5}), 0, "one bar");
        check(() -> s.trap(new int[] {5, 5}), 0, "two bars");
        check(() -> s.trap(new int[] {3, 0, 3}), 3, "one pit");
        check(() -> s.trap(new int[] {0, 0, 0}), 0, "flat ground");
        check(() -> s.trap(new int[] {1, 2, 3, 4}), 0, "increasing: nothing trapped");
        check(() -> s.trap(new int[] {4, 3, 2, 1}), 0, "decreasing: nothing trapped");
        check(() -> s.trap(new int[] {5, 0, 0, 0, 1}), 3, "low right wall limits the water");
        check(() -> s.trap(new int[] {2, 0, 2, 0, 2}), 4, "two pits");
        check(() -> s.trap(new int[] {5, 2, 1, 2, 1, 5}), 14, "[5,2,1,2,1,5] → 14");
        check(() -> s.trap(new int[] {100000, 0, 100000}), 100000, "max heights");
        check(() -> s.trap(rand(20000, 0, 100000, 8)), 998112323, "20000 random bars (O(n^2) is too slow)");
        summary();
    }
}
