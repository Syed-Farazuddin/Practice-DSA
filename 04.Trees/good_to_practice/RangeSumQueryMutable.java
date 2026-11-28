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
 * Example 1:
 *   Input:  ["NumArray", "sumRange", "update", "sumRange"]
 *           [[[1,3,5]], [0, 2], [1, 2], [0, 2]]
 *   Output: [null, 9, null, 8]
 *
 * Constraints:
 *   - 1 <= nums.length <= 3 * 10^4
 *   - -100 <= nums[i] <= 100
 *   - at most 3 * 10^4 calls to update and sumRange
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
        System.out.println("\n— LeetCode example —");
        {
            var arr = new RangeSumQueryMutable(new int[] {1, 3, 5});
            check(() -> arr.sumRange(0, 2), 9, "sumRange(0, 2) → 9");
            arr.update(1, 2);
            check(() -> arr.sumRange(0, 2), 8, "sumRange(0, 2) → 8");
        }
        System.out.println("\n— single element —");
        {
            var arr = new RangeSumQueryMutable(new int[] {7});
            check(() -> arr.sumRange(0, 0), 7, "sumRange(0, 0) → 7");
            arr.update(0, -3);
            check(() -> arr.sumRange(0, 0), -3, "sumRange(0, 0) → -3");
        }
        System.out.println("\n— negatives and zero —");
        {
            var arr = new RangeSumQueryMutable(new int[] {-2, 0, 3, -5, 2, -1});
            check(() -> arr.sumRange(0, 2), 1, "sumRange(0, 2) → 1");
            check(() -> arr.sumRange(2, 5), -1, "sumRange(2, 5) → -1");
            check(() -> arr.sumRange(0, 5), -3, "sumRange(0, 5) → -3");
            arr.update(3, 5);
            check(() -> arr.sumRange(2, 5), 9, "sumRange(2, 5) → 9");
            check(() -> arr.sumRange(3, 3), 5, "sumRange(3, 3) → 5");
        }
        System.out.println("\n— update the same index twice —");
        {
            var arr = new RangeSumQueryMutable(new int[] {1, 2, 3, 4});
            arr.update(2, 10);
            arr.update(2, 0);
            check(() -> arr.sumRange(0, 3), 7, "sumRange(0, 3) → 7");
            check(() -> arr.sumRange(2, 2), 0, "sumRange(2, 2) → 0");
        }
        System.out.println("\n— first and last index —");
        {
            var arr = new RangeSumQueryMutable(new int[] {5, 5, 5, 5, 5});
            arr.update(0, 1);
            arr.update(4, 9);
            check(() -> arr.sumRange(0, 0), 1, "sumRange(0, 0) → 1");
            check(() -> arr.sumRange(4, 4), 9, "sumRange(4, 4) → 9");
            check(() -> arr.sumRange(0, 4), 25, "sumRange(0, 4) → 25");
            check(() -> arr.sumRange(1, 3), 15, "sumRange(1, 3) → 15");
        }
        System.out.println("\n— big values —");
        {
            var arr = new RangeSumQueryMutable(new int[] {100, -100, 100, -100});
            check(() -> arr.sumRange(0, 3), 0, "sumRange(0, 3) → 0");
            arr.update(1, 100);
            check(() -> arr.sumRange(0, 3), 200, "sumRange(0, 3) → 200");
            check(() -> arr.sumRange(1, 2), 200, "sumRange(1, 2) → 200");
        }
        summary();
    }
}
