package solve.day21;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 21 · Q1 · Last Stone Weight · Easy
 * https://leetcode.com/problems/last-stone-weight/
 *
 * Repeatedly smash the two heaviest stones: equal stones both vanish, otherwise the difference
 * stays. Return the last stone's weight, or 0.
 *
 * Hint (only after 25 min stuck): Max-heap: PriorityQueue<Integer>(Collections.reverseOrder()).
 */
public class Q1_LastStoneWeight {

    public int lastStoneWeight(int[] stones) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_LastStoneWeight();
        check(() -> s.lastStoneWeight(new int[] {2, 7, 4, 1, 8, 1}), 1, "example 1");
        check(() -> s.lastStoneWeight(new int[] {1}), 1, "one stone");
        summary();
    }
}
