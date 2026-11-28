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
        summary();
    }
}
