package solve.day21;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 21 · Q3 · Top K Frequent Elements · Medium
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Return the k most frequent elements, in any order.
 *
 * Hint (only after 25 min stuck): Count with a HashMap, then a size-k min-heap by count, or bucket
 * sort by frequency (O(n)).
 */
public class Q3_TopKFrequentElements {

    public int[] topKFrequent(int[] nums, int k) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_TopKFrequentElements();
        checkUnorderedArray(() -> s.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2), new int[] {1, 2}, "k = 2");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {1}, 1), new int[] {1}, "k = 1");
        summary();
    }
}
