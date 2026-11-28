package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Design Add and Search Words Data Structure · Medium
 * https://leetcode.com/problems/design-add-and-search-words-data-structure/
 *
 * addWord(word) stores a word; search(word) returns true if any stored word matches, where '.'
 * matches any letter.
 *
 * Example 1:
 *   Input:  ["WordDictionary", "addWord", "addWord", "addWord", "search", "search", "search", "search"]
 *           [[], ["bad"], ["dad"], ["mad"], ["pad"], ["bad"], [".ad"], ["b.."]]
 *   Output: [null, null, null, null, false, true, true, true]
 *
 * Constraints:
 *   - 1 <= word.length <= 25
 *   - addWord gets lowercase letters; search gets lowercase letters or '.'
 *   - at most 2 dots per search, at most 10^4 calls
 *
 * Hint (only after 25 min stuck): Trie; on '.' try every child (DFS).
 */
public class DesignAddAndSearchWordsDataStructure {

    public DesignAddAndSearchWordsDataStructure() {
        // TODO
    }

    public void addWord(String word) {
        // TODO
    }

    public boolean search(String word) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        System.out.println("\n— LeetCode example —");
        {
            var dict = new DesignAddAndSearchWordsDataStructure();
            dict.addWord("bad");
            dict.addWord("dad");
            dict.addWord("mad");
            check(() -> dict.search("pad"), false, "search('pad') → false");
            check(() -> dict.search("bad"), true, "search('bad') → true");
            check(() -> dict.search(".ad"), true, "search('.ad') → true");
            check(() -> dict.search("b.."), true, "search('b..') → true");
        }
        System.out.println("\n— empty dictionary —");
        {
            var dict = new DesignAddAndSearchWordsDataStructure();
            check(() -> dict.search("a"), false, "search('a') → false");
            check(() -> dict.search("."), false, "search('.') → false");
        }
        System.out.println("\n— dots only —");
        {
            var dict = new DesignAddAndSearchWordsDataStructure();
            dict.addWord("ab");
            check(() -> dict.search(".."), true, "search('..') → true");
            check(() -> dict.search("."), false, "search('.') → false");
            check(() -> dict.search("..."), false, "search('...') → false");
        }
        System.out.println("\n— length must match —");
        {
            var dict = new DesignAddAndSearchWordsDataStructure();
            dict.addWord("abc");
            check(() -> dict.search("ab"), false, "search('ab') → false");
            check(() -> dict.search("abcd"), false, "search('abcd') → false");
            check(() -> dict.search("ab."), true, "search('ab.') → true");
            check(() -> dict.search(".bc"), true, "search('.bc') → true");
            check(() -> dict.search("a.c"), true, "search('a.c') → true");
        }
        System.out.println("\n— dot in different positions with many words —");
        {
            var dict = new DesignAddAndSearchWordsDataStructure();
            dict.addWord("at");
            dict.addWord("and");
            dict.addWord("an");
            dict.addWord("add");
            check(() -> dict.search("a"), false, "search('a') → false");
            check(() -> dict.search(".at"), false, "search('.at') → false");
            dict.addWord("bat");
            check(() -> dict.search(".at"), true, "search('.at') → true");
            check(() -> dict.search("an."), true, "search('an.') → true");
            check(() -> dict.search("a.d."), false, "search('a.d.') → false");
            check(() -> dict.search("b."), false, "search('b.') → false");
            check(() -> dict.search("a.d"), true, "search('a.d') → true");
            check(() -> dict.search("."), false, "search('.') → false");
        }
        System.out.println("\n— single letter words —");
        {
            var dict = new DesignAddAndSearchWordsDataStructure();
            dict.addWord("a");
            dict.addWord("a");
            check(() -> dict.search("."), true, "search('.') → true");
            check(() -> dict.search("a"), true, "search('a') → true");
            check(() -> dict.search("aa"), false, "search('aa') → false");
            check(() -> dict.search(".a"), false, "search('.a') → false");
            check(() -> dict.search("a."), false, "search('a.') → false");
        }
        summary();
    }
}
