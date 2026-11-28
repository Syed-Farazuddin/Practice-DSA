package solve.day23;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 23 · Q3 · Daily Temperatures · Medium
 * https://leetcode.com/problems/daily-temperatures/
 *
 * For each day, return how many days until a warmer temperature (0 if never).
 *
 * Hint (only after 25 min stuck): Monotonic decreasing stack of indexes: a warmer day pops and
 * answers every cooler day on the stack.
 */
public class Q3_DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_DailyTemperatures();
        check(() -> s.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}), new int[] {1, 1, 4, 2, 1, 1, 0, 0}, "example 1");
        check(() -> s.dailyTemperatures(new int[] {30, 40, 50, 60}), new int[] {1, 1, 1, 0}, "rising");
        check(() -> s.dailyTemperatures(new int[] {30, 60, 90}), new int[] {1, 1, 0}, "three days");
        summary();
    }
}
