package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q6 · Minimum Window Substring · Hard
 * https://leetcode.com/problems/minimum-window-substring/
 *
 * Return the smallest substring of s containing every character of t (with multiplicity), or "".
 *
 * Hint (only after 25 min stuck): Count what t needs; expand until satisfied, then shrink while
 * still satisfied, recording the best.
 */
public class Q6_MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        // TODO
        return "";
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_MinimumWindowSubstring();
        check(() -> s.minWindow("ADOBECODEBANC", "ABC"), "BANC", "example 1");
        check(() -> s.minWindow("a", "a"), "a", "example 2");
        check(() -> s.minWindow("a", "aa"), "", "not enough a's");
        summary();
    }
}
