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
 * Example 1:
 *   Input:  s = "aaabbb"
 *   Output: 2
 *   Why:    Print "aaa", then "bbb".
 *
 * Example 2:
 *   Input:  s = "aba"
 *   Output: 2
 *   Why:    Print "aaa", then "b" over the middle.
 *
 * Constraints:
 *   - 1 <= s.length <= 100
 *   - lowercase English letters only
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
        check(() -> s.strangePrinter("a"), 1, "one letter");
        check(() -> s.strangePrinter("aaaa"), 1, "one repeated letter");
        check(() -> s.strangePrinter("ab"), 2, "two letters");
        check(() -> s.strangePrinter("abc"), 3, "all different → n");
        check(() -> s.strangePrinter("abab"), 3, "abab → 3");
        check(() -> s.strangePrinter("abcabc"), 5, "abcabc → 5");
        check(() -> s.strangePrinter("tbgtgb"), 4, "tbgtgb → 4");
        check(() -> s.strangePrinter("aabbccbbaa"), 3, "nested runs");
        check(() -> s.strangePrinter("dddccbdbababaddcbcaabdbdddcccddbbaabddb"), 15, "39 letters → 15");
        check(() -> s.strangePrinter("abcdefghijklmnopqrstuvwxyzzyxwvutsrqponmlkjihgfedcbaabcdefghijklmnopqrstuvwxyzzyxwvutsrqponmlkjihgfedcba"),
                51, "100 letters (needs interval DP)");
        summary();
    }
}
