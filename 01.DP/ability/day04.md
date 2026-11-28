# Day 4 · Ability · DP on strings

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Longest Common Subsequence | DP-5 · two-string DP | 🔀 from Day 3: one index per string |
| Q2 | Longest Palindromic Subsequence | DP-5 · reduce to LCS(s, reverse s) | ➕ reduction |
| Q3 | Delete Operation for Two Strings | DP-5 · reduce to LCS | ➕ reduction |
| Q4 | Edit Distance | DP-5 · 3 choices on mismatch | ➕ new transitions, new base cases |
| Q5 | Distinct Subsequences | DP-5 · counting | ➕ on a match you may still skip |

One approach all day. Q2 and Q3 are "spot that it's LCS". Q4 and Q5 are "change what happens on match / mismatch".

---

## Solved Day 3 but stuck on Q1

- **What's new:** two **strings**, so two indices, each pointing into its own string.
- **Learn:** [`study/05-dp-on-strings.md`](../study/05-dp-on-strings.md) · "Longest Common Subsequence (LCS): the parent of the family".
- **Bridge drill:** draw the 4×4 table for `"abc"` vs `"ac"` (with an empty-string row and column). Fill it by hand.
- **Retry with:** "Last chars equal → both in. Not equal → drop one, try both."

## Solved Q1 → unlock Q2

- **What's new:** spotting a reduction. One string, but you can **make** a second one.
- **Learn:** same file · "Problems derived from LCS".
- **Bridge drill:** write `"bbbab"` and its reverse one above the other. Circle a common subsequence. Is it a palindrome?
- **Retry with:** "What do I compare `s` with?"

## Solved Q2 → unlock Q3

- **What's new:** another reduction: what survives the deletions?
- **Learn:** same file · "Problems derived from LCS" (the formula table).
- **Bridge drill:** for `"sea"`, `"eat"` write the LCS, then count what's deleted from each string.
- **Retry with:** "Answer = n + m - 2 × LCS."

## Solved Q3 → unlock Q4

- **What's new:** three operations on a mismatch, and the base cases are **not zero** (an empty prefix costs its length).
- **Learn:** same file · "Edit Distance".
- **Bridge drill:** for each operation write how `(i, j)` changes: insert `(i, j-1)`, delete `(i-1, j)`, replace `(i-1, j-1)`. Explain each in one sentence.
- **Retry with:** "Match: free diagonal. Mismatch: 1 + best of three."

## Solved Q4 → unlock Q5

- **What's new:** **counting**, and on a match you still have the option to **not** use it.
- **Learn:** same file · "Distinct Subsequences (count)".
- **Bridge drill:** count by hand how many times `"ab"` appears as a subsequence in `"aab"` (answer 2). Notice you skipped the first `a` once.
- **Retry with:** "Match: use it + skip it. No match: skip it. `t` empty → 1 way."
