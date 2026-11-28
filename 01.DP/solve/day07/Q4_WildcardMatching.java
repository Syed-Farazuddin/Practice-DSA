package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q4 · Wildcard Matching · Hard
 * https://leetcode.com/problems/wildcard-matching/
 *
 * Pattern p may contain '?' (any one character) and '*' (any sequence, including empty). Does p
 * match the whole of s?
 *
 * Hint (only after 25 min stuck): '*' either matches nothing f(i, j-1) or eats one more character
 * f(i-1, j).
 */
public class Q4_WildcardMatching {

    public boolean isMatch(String s, String p) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_WildcardMatching();
        check(() -> s.isMatch("aa", "a"), false, "aa / a");
        check(() -> s.isMatch("aa", "*"), true, "aa / *");
        check(() -> s.isMatch("cb", "?a"), false, "cb / ?a");
        check(() -> s.isMatch("adceb", "*a*b"), true, "adceb / *a*b");
        summary();
    }
}
