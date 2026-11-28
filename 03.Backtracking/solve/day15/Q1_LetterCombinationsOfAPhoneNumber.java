package solve.day15;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 15 · Q1 · Letter Combinations of a Phone Number · Medium
 * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 *
 * Return every letter combination the digits 2-9 could represent on a phone keypad.
 *
 * Example 1:
 *   Input:  digits = "23"
 *   Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]
 *   Why:    2 → abc, 3 → def: 3 · 3 = 9 combinations.
 *
 * Example 2:
 *   Input:  digits = ""
 *   Output: []
 *   Why:    No digits → no combinations (an empty list, not [""]).
 *
 * Constraints:
 *   - 0 <= digits.length <= 4
 *   - digits[i] is in '2'..'9'
 *
 * Hint (only after 25 min stuck): One recursion level per digit, one branch per letter.
 */
public class Q1_LetterCombinationsOfAPhoneNumber {

    public List<String> letterCombinations(String digits) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_LetterCombinationsOfAPhoneNumber();
        checkUnordered(() -> s.letterCombinations("23"), list("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"), "23");
        checkUnordered(() -> s.letterCombinations(""), list(), "empty input");
        checkUnordered(() -> s.letterCombinations("2"), list("a", "b", "c"), "2");
        checkUnordered(() -> s.letterCombinations("7"), list("p", "q", "r", "s"), "7 has four letters");
        checkUnordered(() -> s.letterCombinations("9"), list("w", "x", "y", "z"), "9 has four letters");
        checkUnordered(() -> s.letterCombinations("22"),
                list("aa", "ab", "ac", "ba", "bb", "bc", "ca", "cb", "cc"), "same digit twice");
        checkUnordered(() -> s.letterCombinations("79"),
                list("pw", "px", "py", "pz", "qw", "qx", "qy", "qz", "rw", "rx", "ry", "rz", "sw", "sx", "sy", "sz"), "two four-letter keys → 16");
        checkUnordered(() -> s.letterCombinations("234"),
                list("adg", "adh", "adi", "aeg", "aeh", "aei", "afg", "afh", "afi", "bdg", "bdh", "bdi", "beg", "beh", "bei", "bfg", "bfh", "bfi", "cdg", "cdh", "cdi", "ceg", "ceh", "cei", "cfg", "cfh", "cfi"), "234 → 27");
        check(() -> s.letterCombinations("7979").size(), 256, "7979 → 4^4 = 256");
        check(() -> s.letterCombinations("2345").size(), 81, "2345 → 81");
        summary();
    }
}
