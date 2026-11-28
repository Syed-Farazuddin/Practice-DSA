# Day 4 · Hints · DP on strings

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Longest Common Subsequence · [`Q1_LongestCommonSubsequence.java`](../solve/day04/Q1_LongestCommonSubsequence.java)

<details><summary>Hint 1 · Nudge</summary>

Look only at the last character of each string. Either they're equal or they aren't. What can you do in each case?
</details>

<details><summary>Hint 2 · Approach</summary>

Two strings → two indices `f(i, j)` = LCS of `s1[0..i]` and `s2[0..j]`. Equal → both chars are in the LCS. Not
equal → drop one of them (try both). **DP-5 · two-string DP**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Match: `1 + f(i-1, j-1)`. No match: `max(f(i-1, j), f(i, j-1))`. Use 1-based indexing in the table (`dp[n+1][m+1]`)
so row/column 0 means "empty string" = 0.
</details>

---

## Q2 · Longest Palindromic Subsequence · [`Q2_LongestPalindromicSubsequence.java`](../solve/day04/Q2_LongestPalindromicSubsequence.java)

<details><summary>Hint 1 · Nudge</summary>

A palindrome reads the same forwards and backwards. Is there a second string you could compare `s` against?
</details>

<details><summary>Hint 2 · Approach</summary>

A palindromic subsequence of `s` is a common subsequence of `s` and `reverse(s)`. **DP-5**, reuse Q1.
</details>

<details><summary>Hint 3 · Almost there</summary>

`return lcs(s, new StringBuilder(s).reverse().toString())`. (Interval DP `f(i, j)` on one string also works.)
</details>

---

## Q3 · Delete Operation for Two Strings · [`Q3_DeleteOperationForTwoStrings.java`](../solve/day04/Q3_DeleteOperationForTwoStrings.java)

<details><summary>Hint 1 · Nudge</summary>

After all deletions both strings are identical. What's the longest string they could end up as?
</details>

<details><summary>Hint 2 · Approach</summary>

They end up as their LCS; every other char gets deleted. **DP-5**, reuse Q1.
</details>

<details><summary>Hint 3 · Almost there</summary>

`n + m - 2 * lcs(word1, word2)`.
</details>

---

## Q4 · Edit Distance · [`Q4_EditDistance.java`](../solve/day04/Q4_EditDistance.java)

<details><summary>Hint 1 · Nudge</summary>

Same "look at the last characters" idea. If they differ, you have three operations. What does each one do to `i` and `j`?
</details>

<details><summary>Hint 2 · Approach</summary>

**DP-5** with 3 choices on a mismatch: insert (`j` moves, `i` stays), delete (`i` moves), replace (both move).
</details>

<details><summary>Hint 3 · Almost there</summary>

Match: `f(i-1, j-1)`. Else `1 + min(f(i, j-1), f(i-1, j), f(i-1, j-1))`. Base: `f(0, j) = j`, `f(i, 0) = i`
(turning a prefix into the empty string costs its length).
</details>

---

## Q5 · Distinct Subsequences · [`Q5_DistinctSubsequences.java`](../solve/day04/Q5_DistinctSubsequences.java)

<details><summary>Hint 1 · Nudge</summary>

You're **counting** how many ways `t` appears inside `s`. When `s[i] == t[j]`, are you forced to use that match?
</details>

<details><summary>Hint 2 · Approach</summary>

No. When the chars match you can use it (both move) **or** ignore it and look for `t[j]` earlier in `s` (only `i`
moves). Add both. **DP-5**, counting version.
</details>

<details><summary>Hint 3 · Almost there</summary>

Match: `f(i-1, j-1) + f(i-1, j)`. No match: `f(i-1, j)`. Base: `t` empty → `1`; `s` empty and `t` not → `0`.
Check the `t`-empty base first.
</details>
