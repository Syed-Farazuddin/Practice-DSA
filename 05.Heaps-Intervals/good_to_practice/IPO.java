package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · IPO · Hard
 * https://leetcode.com/problems/ipo/
 *
 * Start with capital w and pick at most k projects. Project i needs capital[i] and earns
 * profits[i] (added to your capital). Return the maximum final capital.
 *
 * Example 1:
 *   Input:  k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]
 *   Output: 4
 *   Why:    Do project 0 (capital 0 → 1), then project 2 (1 → 4).
 *
 * Constraints:
 *   - 1 <= k <= 10^5
 *   - 0 <= w <= 10^9
 *   - 1 <= n <= 10^5
 *   - 0 <= profits[i] <= 10^4, 0 <= capital[i] <= 10^9
 *   - the answer fits in a 32-bit int
 *
 * Hint (only after 25 min stuck): Sort projects by capital; each round, push every affordable
 * project into a max-heap of profits and take the top.
 */
public class IPO {

    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new IPO();
        check(() -> s.findMaximizedCapital(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1}), 4, "example 1");
        check(() -> s.findMaximizedCapital(3, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2}), 6, "example 2");
        check(() -> s.findMaximizedCapital(1, 0, new int[] {1}, new int[] {1}), 0, "can not afford anything");
        check(() -> s.findMaximizedCapital(1, 5, new int[] {1}, new int[] {1}), 6, "one affordable project");
        check(() -> s.findMaximizedCapital(10, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2}),
                6, "k bigger than the number of projects");
        check(() -> s.findMaximizedCapital(1, 2, new int[] {1, 2, 3}, new int[] {1, 1, 2}),
                5, "pick the most profitable affordable one");
        check(() -> s.findMaximizedCapital(2, 0, new int[] {5, 1}, new int[] {1, 0}),
                6, "take the small one first to unlock the big one");
        check(() -> s.findMaximizedCapital(3, 1, new int[] {0, 0, 0}, new int[] {0, 0, 0}), 1, "zero-profit projects");
        check(() -> s.findMaximizedCapital(1, 1000000000, new int[] {10000}, new int[] {1000000000}), 1000010000, "huge capital");
        check(() -> s.findMaximizedCapital(100000, 0, rand(100000, 0, 10000, 3), rand(100000, 0, 10000, 4)),
                499762153, "100000 projects (needs heaps, not O(n·k))");
        summary();
    }
}
