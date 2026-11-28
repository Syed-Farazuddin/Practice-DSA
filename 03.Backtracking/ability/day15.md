# Day 15 · Ability · Strings & grids

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Letter Combinations | B-5 · one level per position | start |
| Q2 | Generate Parentheses | B-5 · branch only into valid prefixes | ➕ constraints decide the branches |
| Q3 | Permutations II | B-3 + B-2 | 🔀 (Day 14 ideas) duplicate permutations |
| Q4 | Palindrome Partitioning | B-6 · choose where the first piece ends | 🔀 partition a string |
| Q5 | Word Search | B-7 · grid DFS with mark & restore | 🔀 backtracking on a grid |

---

## Solved Q1 → unlock Q2

- **What's new:** the branches aren't fixed by the input; **counters** decide what's legal next.
- **Learn:** [`study/02-subsets-permutations-combinations.md`](../study/02-subsets-permutations-combinations.md) · "Strings are the same thing".
- **Bridge drill:** for `n = 2` draw the tree with `(open, close)` at each node. 2 leaves: `(())`, `()()`.
- **Retry with:** "Add `(` if I have some left; add `)` only if it closes something."

## Solved Q2 → unlock Q3 🔀

- **What's new:** duplicate-skipping for **permutations** is different from subsets: skip `nums[i]` if it equals `nums[i-1]` and `nums[i-1]` is **not** used.
- **Learn:** same file · "Permutations" (duplicates part).
- **Bridge drill:** label `[1a, 1b, 2]`. Show that the rule only allows `1a` before `1b`, never `1b` before `1a`.
- **Retry with:** "Equal values must be used left to right."

## Solved Q3 → unlock Q4 🔀

- **What's new:** the choice at each level is **how long the next piece is**, with a validity check (palindrome).
- **Learn:** same file · "Strings are the same thing" + [`study/01-backtracking-template.md`](../study/01-backtracking-template.md) · "Backtracking vs DP".
- **Bridge drill:** list every partition of `"aab"` by hand: `[a,a,b]`, `[aa,b]`.
- **Retry with:** "`for end in start..n-1`: if palindrome, add piece, recurse from `end + 1`, remove."

## Solved Q4 → unlock Q5 🔀

- **What's new:** the "used" set is the **board itself**: overwrite a cell while it's on the path, restore it after.
- **Learn:** [`study/03-constraint-search-and-pruning.md`](../study/03-constraint-search-and-pruning.md) · "Mark & restore on grids".
- **Bridge drill:** write the 5-line skeleton: check, save, mark `#`, recurse 4 ways, restore.
- **Retry with:** "DFS from every cell matching `word[0]`."
