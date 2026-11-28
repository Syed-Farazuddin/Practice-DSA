package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Strange Printer · Hard
 * https://leetcode.com/problems/strange-printer/
 *
 * A printer prints a run of one repeated character per turn, over any range, overwriting what is
 * there. Return the minimum turns to print s.
 *
 * Hint (only after 25 min stuck): Interval DP: f(i, j) starts as 1 + f(i+1, j); if s[k] == s[i],
 * s[i] can be printed together with s[k].
 */
public class StrangePrinter {

    public int strangePrinter(String s) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new StrangePrinter();
        check(() -> s.strangePrinter("aaabbb"), 2, "aaabbb");
        check(() -> s.strangePrinter("aba"), 2, "aba");
        summary();
    }
}
