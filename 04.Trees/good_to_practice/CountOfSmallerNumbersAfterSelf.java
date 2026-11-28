package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Count of Smaller Numbers After Self · Hard
 * https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 *
 * For each nums[i], count how many numbers to its right are smaller.
 *
 * Hint (only after 25 min stuck): Go right to left inserting into a Fenwick tree over compressed
 * values, or use merge sort counting.
 */
public class CountOfSmallerNumbersAfterSelf {

    public List<Integer> countSmaller(int[] nums) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CountOfSmallerNumbersAfterSelf();
        check(() -> s.countSmaller(new int[] {5, 2, 6, 1}), list(2, 1, 1, 0), "[5,2,6,1]");
        check(() -> s.countSmaller(new int[] {-1}), list(0), "[-1]");
        check(() -> s.countSmaller(new int[] {-1, -1}), list(0, 0), "[-1,-1]");
        summary();
    }
}
