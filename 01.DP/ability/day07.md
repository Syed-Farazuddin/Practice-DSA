# Day 7 · Ability · Hard mix: bitmask, trees, matching

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Word Break | DP-8 · front partition (boolean) | same as Day 6 Q2 |
| Q2 | House Robber III | DP-10 · DP on trees | 🔀 return a pair from a postorder DFS |
| Q3 | Partition to K Equal Sum Subsets | DP-11 · bitmask DP | 🔀 state = set of used elements |
| Q4 | Wildcard Matching | DP-5 · two-string DP | 🔀 (back to Day 4) |
| Q5 | Regular Expression Matching | DP-5 · two-string DP | ➕ `*` attaches to the previous char |

This is a mixed day on purpose: **every question is a different approach**. Getting stuck after Q1 is normal.

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** the "array" is a tree. The state is a node, and each node needs **two** answers from each child
  (robbed / not robbed).
- **Learn:** [`study/08-advanced-dp-trees-bitmask-digit.md`](../study/08-advanced-dp-trees-bitmask-digit.md) · "DP on trees", and
  [`04.Trees/study/04-tree-patterns.md`](../../04.Trees/study/04-tree-patterns.md) · "Pattern 1 · Return a value up".
- **Bridge drill:** write a postorder DFS that returns `int[]{sumOfSubtree, countOfNodes}`. Same skeleton.
- **Retry with:** "Return `{rob, skip}`; parent combines the children's pairs."

## Solved Q2 → unlock Q3 🔀

- **What's new:** the state is a **set** of used elements, stored as an int bitmask. Requires bit operations.
- **Learn:** same study file · "Bitmask DP", and [`10.Arrays-Hashing/study/02-bit-manipulation.md`](../../10.Arrays-Hashing/study/02-bit-manipulation.md) · "Subsets as bitmasks".
- **Bridge drill:** print every mask from `0` to `7` and the elements of `[a, b, c]` it represents, using `(mask >> i) & 1`.
- **Retry with:** "`dp[mask]` = how full the current bucket is using exactly these elements."

## Solved Q3 → unlock Q4 🔀

- **What's new:** nothing new if Day 4 is solid. It's two-string DP where `*` can be decided **one char at a time**.
- **Learn:** [`study/05-dp-on-strings.md`](../study/05-dp-on-strings.md) · "Wildcard Matching (`?` and `*`)".
- **Bridge drill:** match `"adceb"` vs `"*a*b"` on paper: at each `*`, write the two options (stop / eat one).
- **Retry with:** "`*` = `f(i, j-1)` (empty) or `f(i-1, j)` (eat one, stay)."

## Solved Q4 → unlock Q5

- **What's new:** `*` repeats the **previous** char (0 or more times), so you must look one char ahead in the pattern.
- **Learn:** same file · "Regular Expression Matching (`.` and `x*`)".
- **Bridge drill:** split `"c*a*b"` into units: `c*`, `a*`, `b`. Write which units can match `"aab"` and how.
- **Retry with:** "If `p[j+1] == '*'`: skip the unit, or (first char matches) consume one `s` char and stay."
