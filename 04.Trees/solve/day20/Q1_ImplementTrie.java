package solve.day20;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 20 · Q1 · Implement Trie (Prefix Tree) · Medium
 * https://leetcode.com/problems/implement-trie-prefix-tree/
 *
 * Implement insert(word), search(word) and startsWith(prefix).
 *
 * Example 1:
 *   Input:  ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
 *           [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
 *   Output: [null, null, true, false, true, null, true]
 *
 * Constraints:
 *   - 1 <= word.length, prefix.length <= 2000
 *   - lowercase English letters only
 *   - at most 3 * 10^4 calls in total
 *
 * Hint (only after 25 min stuck): Each node: children[26] + an isEnd flag.
 */
public class Q1_ImplementTrie {

    public Q1_ImplementTrie() {
        // TODO
    }

    public void insert(String word) {
        // TODO
    }

    public boolean search(String word) {
        // TODO
        return false;
    }

    public boolean startsWith(String prefix) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        System.out.println("\n— LeetCode example —");
        {
            var trie = new Q1_ImplementTrie();
            trie.insert("apple");
            check(() -> trie.search("apple"), true, "search('apple') → true");
            check(() -> trie.search("app"), false, "search('app') → false");
            check(() -> trie.startsWith("app"), true, "startsWith('app') → true");
            trie.insert("app");
            check(() -> trie.search("app"), true, "search('app') → true");
        }
        System.out.println("\n— empty trie —");
        {
            var trie = new Q1_ImplementTrie();
            check(() -> trie.search("a"), false, "search('a') → false");
            check(() -> trie.startsWith("a"), false, "startsWith('a') → false");
        }
        System.out.println("\n— prefix of a word is not a word —");
        {
            var trie = new Q1_ImplementTrie();
            trie.insert("hello");
            check(() -> trie.search("hell"), false, "search('hell') → false");
            check(() -> trie.search("hello"), true, "search('hello') → true");
            check(() -> trie.search("helloo"), false, "search('helloo') → false");
            check(() -> trie.startsWith("hell"), true, "startsWith('hell') → true");
            check(() -> trie.startsWith("hello"), true, "startsWith('hello') → true");
            check(() -> trie.startsWith("helloo"), false, "startsWith('helloo') → false");
        }
        System.out.println("\n— single letters —");
        {
            var trie = new Q1_ImplementTrie();
            trie.insert("a");
            check(() -> trie.search("a"), true, "search('a') → true");
            check(() -> trie.startsWith("a"), true, "startsWith('a') → true");
            check(() -> trie.search("b"), false, "search('b') → false");
            check(() -> trie.startsWith("b"), false, "startsWith('b') → false");
        }
        System.out.println("\n— shared prefixes —");
        {
            var trie = new Q1_ImplementTrie();
            trie.insert("car");
            trie.insert("card");
            trie.insert("care");
            trie.insert("cat");
            check(() -> trie.search("ca"), false, "search('ca') → false");
            check(() -> trie.search("car"), true, "search('car') → true");
            check(() -> trie.search("card"), true, "search('card') → true");
            check(() -> trie.search("cards"), false, "search('cards') → false");
            check(() -> trie.startsWith("ca"), true, "startsWith('ca') → true");
            check(() -> trie.startsWith("card"), true, "startsWith('card') → true");
            check(() -> trie.startsWith("cart"), false, "startsWith('cart') → false");
            check(() -> trie.startsWith("dog"), false, "startsWith('dog') → false");
        }
        System.out.println("\n— inserting the same word twice —");
        {
            var trie = new Q1_ImplementTrie();
            trie.insert("zz");
            trie.insert("zz");
            check(() -> trie.search("zz"), true, "search('zz') → true");
            check(() -> trie.search("z"), false, "search('z') → false");
            check(() -> trie.startsWith("z"), true, "startsWith('z') → true");
        }
        System.out.println("\n— longer word first, then its prefix —");
        {
            var trie = new Q1_ImplementTrie();
            trie.insert("abcdef");
            check(() -> trie.search("abc"), false, "search('abc') → false");
            trie.insert("abc");
            check(() -> trie.search("abc"), true, "search('abc') → true");
            check(() -> trie.search("abcd"), false, "search('abcd') → false");
            check(() -> trie.startsWith("abcde"), true, "startsWith('abcde') → true");
        }
        summary();
    }
}
