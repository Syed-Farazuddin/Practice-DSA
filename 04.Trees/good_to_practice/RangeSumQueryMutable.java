package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Range Sum Query - Mutable · Medium
 * https://leetcode.com/problems/range-sum-query-mutable/
 *
 * Support update(index, val) and sumRange(left, right) (inclusive) efficiently.
 *
 * Hint (only after 25 min stuck): Segment tree or Fenwick tree: both give O(log n) per operation.
 * Write both.
 */
public class RangeSumQueryMutable {

    public RangeSumQueryMutable(int[] nums) {
        // TODO
    }

    public void update(int index, int val) {
        // TODO
    }

    public int sumRange(int left, int right) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var arr = new RangeSumQueryMutable(new int[] {1, 3, 5});
        check(() -> arr.sumRange(0, 2), 9, "sum before update");
        arr.update(1, 2);
        check(() -> arr.sumRange(0, 2), 8, "sum after update");
        check(() -> arr.sumRange(1, 1), 2, "single element");
        summary();
    }
}
