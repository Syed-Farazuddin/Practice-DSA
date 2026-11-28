# Day 15 · Hints · Strings & grids

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Letter Combinations of a Phone Number · [`Q1_LetterCombinationsOfAPhoneNumber.java`](../solve/day15/Q1_LetterCombinationsOfAPhoneNumber.java)

<details><summary>Hint 1 · Nudge</summary>

You don't know how many digits there are, so you can't write nested loops. What can replace a variable number of nested loops?
</details>

<details><summary>Hint 2 · Approach</summary>

Recursion: one level per digit, one branch per letter on that key. **B-5 · build a string position by position**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`String[] KEYS = {"", "", "abc", "def", ...}`. `StringBuilder`: append, recurse, `deleteCharAt(last)`. Empty input → empty list (not `[""]`).
</details>

---

## Q2 · Generate Parentheses · [`Q2_GenerateParentheses.java`](../solve/day15/Q2_GenerateParentheses.java)

<details><summary>Hint 1 · Nudge</summary>

Generating every string of `(` and `)` and filtering is wasteful. At any point while building, when is adding `(` legal? When is `)` legal?
</details>

<details><summary>Hint 2 · Approach</summary>

Only branch into **valid** prefixes: track `open` and `close` counts. **B-5 · generate with constraints**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`open < n` → add `(`. `close < open` → add `)`. Leaf when length is `2n`.
</details>

---

## Q3 · Permutations II · [`Q3_PermutationsII.java`](../solve/day15/Q3_PermutationsII.java)

<details><summary>Hint 1 · Nudge</summary>

Permutations + duplicates. Two equal `1`s used in swapped order make the same permutation. How can you force equal values to always be used in one fixed order?
</details>

<details><summary>Hint 2 · Approach</summary>

Sort, then only allow the second `1` if the first `1` is already used in this branch. **B-3 + B-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`if (used[i]) continue; if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue;`.
</details>

---

## Q4 · Palindrome Partitioning · [`Q4_PalindromePartitioning.java`](../solve/day15/Q4_PalindromePartitioning.java)

<details><summary>Hint 1 · Nudge</summary>

Decide the **first** piece. It goes from index 0 to some `end`. What must be true about it, and what's left to solve?
</details>

<details><summary>Hint 2 · Approach</summary>

Try every `end`; if `s[start..end]` is a palindrome, add it and recurse from `end + 1`. **B-6 · partition a string**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Leaf when `start == n`. Palindrome check with two pointers (or a precomputed `isPal[i][j]` table).
</details>

---

## Q5 · Word Search · [`Q5_WordSearch.java`](../solve/day15/Q5_WordSearch.java)

<details><summary>Hint 1 · Nudge</summary>

From a starting cell, you match the word one letter at a time by moving to neighbours. What stops you from using the same cell twice?
</details>

<details><summary>Hint 2 · Approach</summary>

DFS with **mark & restore**: overwrite the cell while it's on the current path, put it back when you return. **B-7 · grid backtracking**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dfs(r, c, k)`: `k == word.length()` → true. Out of bounds or `board[r][c] != word.charAt(k)` → false. `tmp = board[r][c]; board[r][c] = '#'; found = any of 4 dfs(..., k+1); board[r][c] = tmp; return found;`
</details>
