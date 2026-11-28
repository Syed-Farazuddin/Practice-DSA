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
        summary();
    }
}
