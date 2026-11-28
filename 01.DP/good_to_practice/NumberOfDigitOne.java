package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 7 · Number of Digit One · Hard
 * https://leetcode.com/problems/number-of-digit-one/
 *
 * Count the total number of digit 1 appearing in all integers from 0 to n.
 *
 * Hint (only after 25 min stuck): Digit DP, or count ones per digit position (look at the digits
 * above and below it).
 */
public class NumberOfDigitOne {

    public int countDigitOne(int n) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new NumberOfDigitOne();
        check(() -> s.countDigitOne(13), 6, "1, 10, 11 (two), 12, 13");
        check(() -> s.countDigitOne(0), 0, "n = 0");
        summary();
    }
}
