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
 * Example 1:
 *   Input:  nums = [1,1,1,2,2,3], k = 2
 *   Output: [1,2]
 *   Why:    1 appears 3 times, 2 appears twice.
 *
 * Constraints:
 *   - 1 <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *   - k is in [1, number of distinct elements]
 *   - the answer is unique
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
        checkUnorderedArray(() -> s.topKFrequent(new int[] {1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2),
                new int[] {1, 2}, "[1,2,1,2,1,2,3,1,3,2], k = 2");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {4, 4, 4, 5}, 1), new int[] {4}, "one clear winner");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {5, 3, 1, 1, 1, 3, 73, 1}, 2),
                new int[] {1, 3}, "[5,3,1,1,1,3,73,1], k = 2");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {-1, -1, -2}, 1), new int[] {-1}, "negatives");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {3, 0, 1, 0}, 1), new int[] {0}, "zero is the answer");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {1, 2, 3}, 3), new int[] {1, 2, 3}, "k = number of distinct values");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {6, 6, 6, 6, 2, 2, 2, 9, 9, 7}, 3),
                new int[] {6, 2, 9}, "[6,6,6,6,2,2,2,9,9,7], k = 3");
        checkUnorderedArray(() -> s.topKFrequent(new int[] {7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129}, 2),
                new int[] {7, 8}, "70 elements, k = 2");
        summary();
    }
}
