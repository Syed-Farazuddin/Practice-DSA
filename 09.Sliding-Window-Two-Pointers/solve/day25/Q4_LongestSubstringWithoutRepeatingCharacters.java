package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q4 · Longest Substring Without Repeating Characters · Medium
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Return the length of the longest substring with no repeated characters.
 *
 * Hint (only after 25 min stuck): Variable window: expand right; while the new char is a
 * duplicate, shrink from the left.
 */
public class Q4_LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LongestSubstringWithoutRepeatingCharacters();
        check(() -> s.lengthOfLongestSubstring("abcabcbb"), 3, "abc");
        check(() -> s.lengthOfLongestSubstring("bbbbb"), 1, "b");
        check(() -> s.lengthOfLongestSubstring("pwwkew"), 3, "wke");
        check(() -> s.lengthOfLongestSubstring(""), 0, "empty");
        summary();
    }
}
