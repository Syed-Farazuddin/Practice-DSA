package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q5 · Longest Repeating Character Replacement · Medium
 * https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * You may replace at most k characters. Return the length of the longest substring of one repeated
 * letter.
 *
 * Hint (only after 25 min stuck): A window is valid while (length - count of its most frequent
 * letter) <= k.
 */
public class Q5_LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_LongestRepeatingCharacterReplacement();
        check(() -> s.characterReplacement("ABAB", 2), 4, "ABAB, k = 2");
        check(() -> s.characterReplacement("AABABBA", 1), 4, "AABABBA, k = 1");
        summary();
    }
}
