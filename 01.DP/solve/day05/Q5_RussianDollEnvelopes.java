package solve.day05;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 5 · Q5 · Russian Doll Envelopes · Hard
 * https://leetcode.com/problems/russian-doll-envelopes/
 *
 * An envelope fits inside another if both its width and height are strictly smaller. Return the
 * maximum number of envelopes you can nest.
 *
 * Hint (only after 25 min stuck): Sort by width ascending, and by height DESCENDING for equal
 * widths. Then LIS on heights (n log n).
 */
public class Q5_RussianDollEnvelopes {

    public int maxEnvelopes(int[][] envelopes) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_RussianDollEnvelopes();
        check(() -> s.maxEnvelopes(new int[][] {{5, 4}, {6, 4}, {6, 7}, {2, 3}}), 3, "[2,3] → [5,4] → [6,7]");
        check(() -> s.maxEnvelopes(new int[][] {{1, 1}, {1, 1}, {1, 1}}), 1, "all equal");
        summary();
    }
}
