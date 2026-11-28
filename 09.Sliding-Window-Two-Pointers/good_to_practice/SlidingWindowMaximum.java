package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Sliding Window Maximum · Hard
 * https://leetcode.com/problems/sliding-window-maximum/
 *
 * Return the maximum of every window of size k.
 *
 * Hint (only after 25 min stuck): Monotonic deque of indexes with decreasing values; drop the
 * front when it leaves the window.
 */
public class SlidingWindowMaximum {

    public int[] maxSlidingWindow(int[] nums, int k) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new SlidingWindowMaximum();
        check(() -> s.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3), new int[] {3, 3, 5, 5, 6, 7}, "k = 3");
        check(() -> s.maxSlidingWindow(new int[] {1}, 1), new int[] {1}, "k = 1");
        summary();
    }
}
