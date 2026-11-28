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
 * Example 1:
 *   Input:  stones = [2,7,4,1,8,1]
 *   Output: 1
 *   Why:    8 vs 7 → 1; 4 vs 2 → 2; 2 vs 1 → 1; 1 vs 1 → 0; one stone of 1 is left.
 *
 * Constraints:
 *   - 1 <= stones.length <= 30
 *   - 1 <= stones[i] <= 1000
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
        check(() -> s.lastStoneWeight(new int[] {3, 3}), 0, "two equal stones → 0");
        check(() -> s.lastStoneWeight(new int[] {10, 4}), 6, "two different stones");
        check(() -> s.lastStoneWeight(new int[] {2, 2, 2}), 2, "three equal stones");
        check(() -> s.lastStoneWeight(new int[] {5, 5, 5, 5}), 0, "four equal stones → 0");
        check(() -> s.lastStoneWeight(new int[] {1, 3}), 2, "[1,3] → 2");
        check(() -> s.lastStoneWeight(new int[] {9, 3, 2, 10}), 0, "[9,3,2,10]");
        check(() -> s.lastStoneWeight(new int[] {1000, 1, 1, 1}), 997, "one giant stone");
        check(() -> s.lastStoneWeight(new int[] {31, 26, 33, 21, 40}), 9, "[31,26,33,21,40]");
        check(() -> s.lastStoneWeight(rand(30, 1, 1000, 13)), 1, "30 random stones");
        summary();
    }
}
