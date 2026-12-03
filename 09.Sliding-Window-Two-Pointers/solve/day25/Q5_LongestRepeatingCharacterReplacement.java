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
 * Example 1:
 *   Input:  s = "ABAB", k = 2
 *   Output: 4
 *   Why:    Replace both As (or both Bs): "BBBB".
 *
 * Example 2:
 *   Input:  s = "AABABBA", k = 1
 *   Output: 4
 *   Why:    Replace the middle A: "AABBBBA" has "BBBB".
 *
 * Constraints:
 *   - 1 <= s.length <= 10^5
 *   - s has uppercase English letters
 *   - 0 <= k <= s.length
 *
 * Hint (only after 25 min stuck): A window is valid while (length - count of its most frequent
 * letter) <= k.
 */
public class Q5_LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];     // letter counts inside the window [l, r]
        int maxCount = 0;             // highest frequency ever seen in any window (never decreases)
        int best = 0;
        for (int l = 0, r = 0; r < s.length(); r++) {
            maxCount = Math.max(maxCount, ++freq[s.charAt(r) - 'A']);

            // Window is invalid if more than k letters must be replaced. Shrink by one, not to a
            // fresh maximum: the window size stays the same, so we never need the exact current max.
            if (r - l + 1 - maxCount > k) {
                freq[s.charAt(l) - 'A']--;
                l++;
            }

            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_LongestRepeatingCharacterReplacement();
        check(() -> s.characterReplacement("ABAB", 2), 4, "ABAB, k = 2");
        check(() -> s.characterReplacement("AABABBA", 1), 4, "AABABBA, k = 1");
        check(() -> s.characterReplacement("A", 0), 1, "one letter, k = 0");
        check(() -> s.characterReplacement("A", 1), 1, "one letter, k = 1");
        check(() -> s.characterReplacement("ABCD", 0), 1, "k = 0: longest run");
        check(() -> s.characterReplacement("AAAA", 0), 4, "already uniform");
        check(() -> s.characterReplacement("ABCDE", 5), 5, "k = n: everything");
        check(() -> s.characterReplacement("ABAA", 0), 2, "k = 0, run at the end");
        check(() -> s.characterReplacement("ABBB", 2), 4, "k bigger than needed");
        check(() -> s.characterReplacement("BAAAB", 2), 5, "BAAAB, k = 2");
        check(() -> s.characterReplacement("ABCABCABC", 2), 4, "three letters, k = 2");
        check(() -> s.characterReplacement("EOEMQLLQTRQDDCOERARHGAAARRBKCCMFTDAQOLOKARBIJBISTGNKBQGKKTALSQNFSABASNOPBNXLAWJGMEGUFPWLPGODESTEPHEN", 5),
                9, "long string, k = 5");
        check(() -> s.characterReplacement("AB".repeat(50000), 50000), 100000, "100000 characters, k = 50000");
        summary();
    }
}
