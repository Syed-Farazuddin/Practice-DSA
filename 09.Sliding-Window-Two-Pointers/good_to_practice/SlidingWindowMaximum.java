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
 * Example 1:
 *   Input:  nums = [1,3,-1,-3,5,3,6,7], k = 3
 *   Output: [3,3,5,5,6,7]
 *   Why:    Windows [1,3,-1] → 3, [3,-1,-3] → 3, [-1,-3,5] → 5, ...
 *
 * Constraints:
 *   - 1 <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *   - 1 <= k <= nums.length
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
        check(() -> s.maxSlidingWindow(new int[] {1, -1}, 1), new int[] {1, -1}, "k = 1: the array itself");
        check(() -> s.maxSlidingWindow(new int[] {9, 11}, 2), new int[] {11}, "k = n: one window");
        check(() -> s.maxSlidingWindow(new int[] {4, -2}, 2), new int[] {4}, "k = n, max first");
        check(() -> s.maxSlidingWindow(new int[] {1, 2, 3, 4, 5}, 2), new int[] {2, 3, 4, 5}, "increasing");
        check(() -> s.maxSlidingWindow(new int[] {5, 4, 3, 2, 1}, 2), new int[] {5, 4, 3, 2}, "decreasing");
        check(() -> s.maxSlidingWindow(new int[] {2, 2, 2, 2}, 3), new int[] {2, 2}, "all equal");
        check(() -> s.maxSlidingWindow(new int[] {7, 2, 4}, 2), new int[] {7, 4}, "[7,2,4], k = 2");
        check(() -> s.maxSlidingWindow(new int[] {1, 3, 1, 2, 0, 5}, 3), new int[] {3, 3, 2, 5}, "[1,3,1,2,0,5], k = 3");
        check(() -> s.maxSlidingWindow(new int[] {-7, -8, 7, 5, 7, 1, 6, 0}, 4), new int[] {7, 7, 7, 7, 7}, "negatives, k = 4");
        check(() -> Arrays.hashCode(s.maxSlidingWindow(rand(100000, -10000, 10000, 6), 1000)),
                741158753, "100000 numbers, k = 1000 (O(n·k) is too slow; compares Arrays.hashCode)");
        summary();
    }
}
