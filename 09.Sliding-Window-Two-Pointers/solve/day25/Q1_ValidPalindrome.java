package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q1 · Valid Palindrome · Easy
 * https://leetcode.com/problems/valid-palindrome/
 *
 * Ignoring case and non-alphanumeric characters, is s a palindrome?
 *
 * Example 1:
 *   Input:  s = "A man, a plan, a canal: Panama"
 *   Output: true
 *   Why:    Letters only, lower-cased: "amanaplanacanalpanama".
 *
 * Example 2:
 *   Input:  s = "race a car"
 *   Output: false
 *   Why:    "raceacar" is not a palindrome.
 *
 * Example 3:
 *   Input:  s = " "
 *   Output: true
 *   Why:    No letters at all: the empty string is a palindrome.
 *
 * Constraints:
 *   - 1 <= s.length <= 2 * 10^5
 *   - s is printable ASCII
 *
 * Hint (only after 25 min stuck): Two pointers from both ends, skipping non-alphanumerics
 * (Character.isLetterOrDigit).
 */
public class Q1_ValidPalindrome {

    public boolean isPalindrome(String s) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ValidPalindrome();
        check(() -> s.isPalindrome("A man, a plan, a canal: Panama"), true, "Panama");
        check(() -> s.isPalindrome("race a car"), false, "race a car");
        check(() -> s.isPalindrome(" "), true, "blank");
        check(() -> s.isPalindrome("a"), true, "one letter");
        check(() -> s.isPalindrome("ab"), false, "two different letters");
        check(() -> s.isPalindrome("Aa"), true, "case does not matter");
        check(() -> s.isPalindrome("0P"), false, "digits count: '0p' is not a palindrome");
        check(() -> s.isPalindrome("1a2"), false, "1a2");
        check(() -> s.isPalindrome("12321"), true, "digits palindrome");
        check(() -> s.isPalindrome(".,"), true, "only punctuation");
        check(() -> s.isPalindrome("a."), true, "letter and punctuation");
        check(() -> s.isPalindrome("No 'x' in Nixon"), true, "No x in Nixon");
        check(() -> s.isPalindrome("ab".repeat(100000)), false, "200000 characters, not a palindrome");
        check(() -> s.isPalindrome("a".repeat(100000) + "b" + "a".repeat(99999)), false, "200000 characters, off by one");
        summary();
    }
}
