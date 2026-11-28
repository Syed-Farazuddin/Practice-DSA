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
        var mf = new Q5_FindMedianFromDataStream();
        mf.addNum(1);
        mf.addNum(2);
        checkClose(() -> mf.findMedian(), 1.5, "median of [1,2]");
        mf.addNum(3);
        checkClose(() -> mf.findMedian(), 2.0, "median of [1,2,3]");
        summary();
    }
}
