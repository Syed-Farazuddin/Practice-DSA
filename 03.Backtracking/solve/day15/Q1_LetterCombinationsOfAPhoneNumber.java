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
        summary();
    }
}
