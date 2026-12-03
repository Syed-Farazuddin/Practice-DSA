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
 * Example 1:
 *   Input:  s = "abcabcbb"
 *   Output: 3
 *   Why:    "abc" is the longest without a repeat.
 *
 * Example 2:
 *   Input:  s = "pwwkew"
 *   Output: 3
 *   Why:    "wke". Note "pwke" is a subsequence, not a substring.
 *
 * Constraints:
 *   - 0 <= s.length <= 5 * 10^4
 *   - s has English letters, digits, symbols and spaces
 *
 * Hint (only after 25 min stuck): Variable window: expand right; while the new char is a
 * duplicate, shrink from the left.
 */
public class Q4_LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String str) {
        int best = 0;
        HashSet<Character> set = new HashSet<>();
        for (int r = 0, l = 0; r < str.length(); r++) {
            while (set.contains(str.charAt(r))) {
                set.remove(str.charAt(l));
                l++;
            }
            set.add(str.charAt(r));

            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LongestSubstringWithoutRepeatingCharacters();
        check(() -> s.lengthOfLongestSubstring("abcabcbb"), 3, "abc");
        check(() -> s.lengthOfLongestSubstring("bbbbb"), 1, "b");
        check(() -> s.lengthOfLongestSubstring("pwwkew"), 3, "wke");
        check(() -> s.lengthOfLongestSubstring(""), 0, "empty");
        check(() -> s.lengthOfLongestSubstring(" "), 1, "single space");
        check(() -> s.lengthOfLongestSubstring("a"), 1, "single letter");
        check(() -> s.lengthOfLongestSubstring("au"), 2, "two different letters");
        check(() -> s.lengthOfLongestSubstring("dvdf"), 3, "dvdf → 3 (do not jump the left side too far)");
        check(() -> s.lengthOfLongestSubstring("abba"), 2, "abba → 2 (left side must never move backwards)");
        check(() -> s.lengthOfLongestSubstring("tmmzuxt"), 5, "tmmzuxt → 5");
        check(() -> s.lengthOfLongestSubstring("abcdefghijklmnopqrstuvwxyz"), 26, "all distinct");
        check(() -> s.lengthOfLongestSubstring("a b c a"), 3, "spaces count as characters");
        check(() -> s.lengthOfLongestSubstring("!@#$%^&*()!"), 10, "symbols");
        check(() -> s.lengthOfLongestSubstring("abcdefghij".repeat(5000)), 10, "50000 characters, period 10");
        summary();
    }
}
