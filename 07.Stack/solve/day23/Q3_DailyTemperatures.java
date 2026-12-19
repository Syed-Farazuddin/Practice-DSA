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
 * Example 1:
 *   Input:  temperatures = [73,74,75,71,69,72,76,73]
 *   Output: [1,1,4,2,1,1,0,0]
 *   Why:    Day 2 (75) waits 4 days for 76.
 *
 * Constraints:
 *   - 1 <= temperatures.length <= 10^5
 *   - 30 <= temperatures[i] <= 100
 *
 * Hint (only after 25 min stuck): Monotonic decreasing stack of indexes: a warmer day pops and
 * answers every cooler day on the stack.
 */
public class Q3_DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<Integer>();
        int [] ans = new int[temperatures.length];

        for(int i = 0 ; i < temperatures.length; i++){
            while(!st.isEmpty() && temperatures[st.peek()] < temperatures[i]){
                int j = st.pop();
                ans[j] = i - j;
            }
            st.push(i);
        }

        return ans;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_DailyTemperatures();
        check(() -> s.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}),
                new int[] {1, 1, 4, 2, 1, 1, 0, 0}, "example 1");
        check(() -> s.dailyTemperatures(new int[] {30, 40, 50, 60}), new int[] {1, 1, 1, 0}, "rising");
        check(() -> s.dailyTemperatures(new int[] {30, 60, 90}), new int[] {1, 1, 0}, "three days");
        check(() -> s.dailyTemperatures(new int[] {50}), new int[] {0}, "one day");
        check(() -> s.dailyTemperatures(new int[] {60, 50, 40, 30}), new int[] {0, 0, 0, 0}, "falling → all 0");
        check(() -> s.dailyTemperatures(new int[] {70, 70, 70}), new int[] {0, 0, 0}, "equal is not warmer");
        check(() -> s.dailyTemperatures(new int[] {70, 70, 71}), new int[] {2, 1, 0}, "equal then warmer");
        check(() -> s.dailyTemperatures(new int[] {89, 62, 70, 58, 47, 47, 46, 76, 100, 70}),
                new int[] {8, 1, 5, 4, 3, 2, 1, 1, 0, 0}, "10 days");
        check(() -> s.dailyTemperatures(new int[] {100, 30, 30, 30, 100}), new int[] {0, 3, 2, 1, 0}, "the hottest day first");
        check(() -> s.dailyTemperatures(new int[] {30, 100, 30, 100}), new int[] {1, 0, 1, 0}, "alternating");
        check(() -> s.dailyTemperatures(range(30, 101)),
                new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0}, "71 rising days");
        check(() -> Arrays.stream(s.dailyTemperatures(filled(100000, 50))).sum(), 0, "100000 equal days");
        check(() -> Arrays.hashCode(s.dailyTemperatures(rand(100000, 30, 100, 4))),
                -584250934, "100000 random days (O(n^2) is too slow; compares Arrays.hashCode)");
        summary();
    }
}
