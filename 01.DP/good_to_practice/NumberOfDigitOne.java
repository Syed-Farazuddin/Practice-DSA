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
 * Example 1:
 *   Input:  n = 13
 *   Output: 6
 *   Why:    The 1s appear in 1, 10, 11 (twice), 12, 13.
 *
 * Constraints:
 *   - 0 <= n <= 10^9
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
        check(() -> s.countDigitOne(1), 1, "n = 1");
        check(() -> s.countDigitOne(9), 1, "n = 9: only the number 1");
        check(() -> s.countDigitOne(10), 2, "n = 10");
        check(() -> s.countDigitOne(11), 4, "n = 11");
        check(() -> s.countDigitOne(20), 12, "n = 20");
        check(() -> s.countDigitOne(99), 20, "n = 99");
        check(() -> s.countDigitOne(100), 21, "n = 100");
        check(() -> s.countDigitOne(101), 23, "n = 101");
        check(() -> s.countDigitOne(1000), 301, "n = 1000");
        check(() -> s.countDigitOne(824883294), 767944060, "n = 824883294");
        check(() -> s.countDigitOne(999999999), 900000000, "n = 999999999");
        check(() -> s.countDigitOne(1000000000), 900000001, "n = 10^9 (largest; counting one by one is too slow)");
        summary();
    }
}
