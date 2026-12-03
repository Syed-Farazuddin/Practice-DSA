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
 * Example 1:
 *   Input:  s = "ADOBECODEBANC", t = "ABC"
 *   Output: "BANC"
 *   Why:    "BANC" is the shortest window holding A, B and C.
 *
 * Example 2:
 *   Input:  s = "a", t = "aa"
 *   Output: ""
 *   Why:    t needs two a's; s has one.
 *
 * Constraints:
 *   - 1 <= s.length, t.length <= 10^5
 *   - s and t have English letters
 *   - the answer is unique
 *
 * Hint (only after 25 min stuck): Count what t needs; expand until satisfied, then shrink while
 * still satisfied, recording the best.
 */
public class Q6_MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        int[] need = new int[128];
        for(char ch : t.toCharArray()){
            need[ch]++;
        }
        int missing = t.length(), bestL = 0, best = Integer.MAX_VALUE;

        for(int r = 0, l = 0; r < s.length(); r++){
            char curr = s.charAt(r);
            if(need[curr]-- > 0){
                missing--;
            }

            while(missing == 0){
                if(r-l + 1 < best){
                    bestL = l;
                    best = r-l+1;
                }
                if(++need[s.charAt(l)] > 0 ){
                    missing++;
                }
                l++;
            }
        }
        return best == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + best);
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_MinimumWindowSubstring();
        check(() -> s.minWindow("ADOBECODEBANC", "ABC"), "BANC", "example 1");
        check(() -> s.minWindow("a", "a"), "a", "example 2");
        check(() -> s.minWindow("a", "aa"), "", "not enough a's");
        check(() -> s.minWindow("a", "b"), "", "letter missing");
        check(() -> s.minWindow("ab", "b"), "b", "single letter at the end");
        check(() -> s.minWindow("ab", "a"), "a", "single letter at the start");
        check(() -> s.minWindow("abc", "abc"), "abc", "the whole string");
        check(() -> s.minWindow("aaflslflsldkalskaaa", "aaa"), "aaa", "multiplicity matters");
        check(() -> s.minWindow("cabwefgewcwaefgcf", "cae"), "cwae", "cabwefgewcwaefgcf / cae");
        check(() -> s.minWindow("bba", "ab"), "ba", "bba / ab");
        check(() -> s.minWindow("aA", "aA"), "aA", "case sensitive");
        check(() -> s.minWindow("AAAAAAAAAAB", "AB"), "AB", "window at the very end");
        check(() -> s.minWindow("c".repeat(50000) + "ab" + "c".repeat(49998), "ab"), "ab", "100000 characters, answer is 'ab'");
        summary();
    }
}
