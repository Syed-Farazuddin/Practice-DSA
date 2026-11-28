package solve.day21;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 21 · Q5 · Find Median from Data Stream · Hard
 * https://leetcode.com/problems/find-median-from-data-stream/
 *
 * Support addNum(num) and findMedian() over all numbers added so far.
 *
 * Example 1:
 *   Input:  ["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
 *           [[], [1], [2], [], [3], []]
 *   Output: [null, null, null, 1.5, null, 2.0]
 *
 * Constraints:
 *   - -10^5 <= num <= 10^5
 *   - findMedian is only called after at least one addNum
 *   - at most 5 * 10^4 calls
 *
 * Hint (only after 25 min stuck): Two heaps: a max-heap for the lower half, a min-heap for the
 * upper half. Keep their sizes within 1.
 */
public class Q5_FindMedianFromDataStream {

    public Q5_FindMedianFromDataStream() {
        // TODO
    }

    public void addNum(int num) {
        // TODO
    }

    public double findMedian() {
        // TODO
        return 0.0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        System.out.println("\n— LeetCode example —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(1);
            mf.addNum(2);
            checkClose(() -> mf.findMedian(), 1.5, "findMedian() → 1.5");
            mf.addNum(3);
            checkClose(() -> mf.findMedian(), 2.0, "findMedian() → 2.0");
        }
        System.out.println("\n— one number —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(7);
            checkClose(() -> mf.findMedian(), 7.0, "findMedian() → 7.0");
        }
        System.out.println("\n— negatives —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(-1);
            checkClose(() -> mf.findMedian(), -1.0, "findMedian() → -1.0");
            mf.addNum(-2);
            checkClose(() -> mf.findMedian(), -1.5, "findMedian() → -1.5");
            mf.addNum(-3);
            checkClose(() -> mf.findMedian(), -2.0, "findMedian() → -2.0");
            mf.addNum(-4);
            checkClose(() -> mf.findMedian(), -2.5, "findMedian() → -2.5");
            mf.addNum(-5);
            checkClose(() -> mf.findMedian(), -3.0, "findMedian() → -3.0");
        }
        System.out.println("\n— descending input —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(5);
            mf.addNum(4);
            mf.addNum(3);
            checkClose(() -> mf.findMedian(), 4.0, "findMedian() → 4.0");
            mf.addNum(2);
            checkClose(() -> mf.findMedian(), 3.5, "findMedian() → 3.5");
            mf.addNum(1);
            checkClose(() -> mf.findMedian(), 3.0, "findMedian() → 3.0");
        }
        System.out.println("\n— duplicates —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(2);
            mf.addNum(2);
            mf.addNum(2);
            checkClose(() -> mf.findMedian(), 2.0, "findMedian() → 2.0");
            mf.addNum(3);
            checkClose(() -> mf.findMedian(), 2.0, "findMedian() → 2.0");
        }
        System.out.println("\n— mixed order —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(6);
            checkClose(() -> mf.findMedian(), 6.0, "findMedian() → 6.0");
            mf.addNum(10);
            checkClose(() -> mf.findMedian(), 8.0, "findMedian() → 8.0");
            mf.addNum(2);
            checkClose(() -> mf.findMedian(), 6.0, "findMedian() → 6.0");
            mf.addNum(6);
            checkClose(() -> mf.findMedian(), 6.0, "findMedian() → 6.0");
            mf.addNum(5);
            checkClose(() -> mf.findMedian(), 6.0, "findMedian() → 6.0");
            mf.addNum(0);
            checkClose(() -> mf.findMedian(), 5.5, "findMedian() → 5.5");
            mf.addNum(6);
            checkClose(() -> mf.findMedian(), 6.0, "findMedian() → 6.0");
            mf.addNum(3);
            checkClose(() -> mf.findMedian(), 5.5, "findMedian() → 5.5");
            mf.addNum(1);
            checkClose(() -> mf.findMedian(), 5.0, "findMedian() → 5.0");
            mf.addNum(0);
            checkClose(() -> mf.findMedian(), 4.0, "findMedian() → 4.0");
            mf.addNum(0);
            checkClose(() -> mf.findMedian(), 3.0, "findMedian() → 3.0");
        }
        System.out.println("\n— extreme values (watch the average for overflow) —");
        {
            var mf = new Q5_FindMedianFromDataStream();
            mf.addNum(100000);
            mf.addNum(-100000);
            checkClose(() -> mf.findMedian(), 0.0, "findMedian() → 0.0");
            mf.addNum(100000);
            checkClose(() -> mf.findMedian(), 100000.0, "findMedian() → 100000.0");
        }
        summary();
    }
}
