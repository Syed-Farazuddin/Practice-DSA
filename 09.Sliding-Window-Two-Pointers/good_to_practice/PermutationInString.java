package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Permutation in String · Medium
 * https://leetcode.com/problems/permutation-in-string/
 *
 * Does s2 contain a permutation of s1 as a substring?
 *
 * Example 1:
 *   Input:  s1 = "ab", s2 = "eidbaooo"
 *   Output: true
 *   Why:    "ba" is a permutation of "ab" and appears in s2.
 *
 * Example 2:
 *   Input:  s1 = "ab", s2 = "eidboaoo"
 *   Output: false
 *   Why:    b and a are never next to each other.
 *
 * Constraints:
 *   - 1 <= s1.length, s2.length <= 10^4
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Fixed-size window of length s1 with letter counts (int[26]).
 */
public class PermutationInString {

    public boolean checkInclusion(String s1, String s2) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new PermutationInString();
        check(() -> s.checkInclusion("ab", "eidbaooo"), true, "contains ba");
        check(() -> s.checkInclusion("ab", "eidboaoo"), false, "no permutation");
        check(() -> s.checkInclusion("a", "a"), true, "equal single letters");
        check(() -> s.checkInclusion("a", "b"), false, "different single letters");
        check(() -> s.checkInclusion("abc", "ab"), false, "s1 longer than s2");
        check(() -> s.checkInclusion("abc", "cba"), true, "s2 is a full permutation");
        check(() -> s.checkInclusion("adc", "dcda"), true, "adc / dcda");
        check(() -> s.checkInclusion("hello", "ooolleoooleh"), false, "hello / ooolleoooleh → false");
        check(() -> s.checkInclusion("aab", "abab"), true, "multiplicity: aab needs two a's");
        check(() -> s.checkInclusion("ab", "a"), false, "s2 too short");
        check(() -> s.checkInclusion("xyz", "afdgzyxksldfm"), true, "in the middle");
        check(() -> s.checkInclusion("abcdefghij".repeat(100), "j".repeat(9000) + "abcdefghij".repeat(100)),
                true, "1000-letter s1 in a 10000-letter s2 (needs a sliding window)");
        summary();
    }
}
