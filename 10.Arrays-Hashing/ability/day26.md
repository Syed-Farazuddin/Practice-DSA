# Day 26 · Ability · Arrays, hashing & bits

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Two Sum | A-1 · complement lookup in a HashMap | start |
| Q2 | Single Number | A-2 · XOR | 🔀 bit trick, no extra space |
| Q3 | Group Anagrams | A-3 · canonical key → list | 🔀 map from a computed key |
| Q4 | Product of Array Except Self | A-4 · prefix and suffix passes | 🔀 two passes |
| Q5 | Longest Consecutive Sequence | A-5 · HashSet, count only from starts | 🔀 set + "is this a start?" |
| Q6 | Subarray Sum Equals K | A-6 · prefix sum + HashMap of counts | ➕ Q1's lookup on prefix sums |

Each question is a classic trick on its own. Q6 is the only one that builds directly on an earlier one (Q1).

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** XOR's cancelling property.
- **Learn:** [`study/02-bit-manipulation.md`](../study/02-bit-manipulation.md) · "XOR properties (the most useful)".
- **Bridge drill:** compute `4 ^ 1 ^ 2 ^ 1 ^ 2` step by step in binary.
- **Retry with:** "Pairs cancel; XOR everything."

## Solved Q2 → unlock Q3 🔀

- **What's new:** grouping by a **canonical form** you compute from each item.
- **Learn:** [`study/01-hashing-and-prefix-sums.md`](../study/01-hashing-and-prefix-sums.md) · "Hash maps and sets".
- **Bridge drill:** write the key for `"eat"`, `"tea"`, `"tan"` (`aet`, `aet`, `ant`).
- **Retry with:** "Same key → same group."

## Solved Q3 → unlock Q4 🔀

- **What's new:** splitting "everything except me" into a left part and a right part, computed in two sweeps.
- **Learn:** same file · "Prefix sums" (same idea with products).
- **Bridge drill:** for `[1,2,3,4]` write the left-products `[1,1,2,6]` and right-products `[24,12,4,1]`; multiply.
- **Retry with:** "Left pass fills, right pass multiplies in."

## Solved Q4 → unlock Q5 🔀

- **What's new:** making an `O(n²)` scan `O(n)` by only starting from sequence **starts**.
- **Learn:** same file · "Hash maps and sets".
- **Bridge drill:** for `[100,4,200,1,3,2]` mark which numbers are starts (`100, 200, 1`).
- **Retry with:** "Start only where `x - 1` is missing."

## Solved Q5 → unlock Q6

- **What's new:** Q1's "look up what you need" applied to **prefix sums** instead of values, counting instead of finding.
- **Learn:** same file · "Prefix sums".
- **Bridge drill:** for `[1,2,3]`, `k = 3`: write prefixes `0,1,3,6` and, at each, what you look up (`-2, 0, 3`). Count = 2.
- **Retry with:** "Seen prefix `sum - k` before? Each one is a subarray ending here."
