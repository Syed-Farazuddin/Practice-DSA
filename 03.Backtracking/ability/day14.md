# Day 14 · Ability · Subsets, permutations, combinations

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Subsets | B-1 · take / skip | start |
| Q2 | Subsets II | B-1 (loop form) + B-2 · skip duplicates | ➕ sort + one skip line |
| Q3 | Permutations | B-3 · `used[]` | 🔀 order matters: look at all indices |
| Q4 | Combination Sum | B-4 · target + reuse (`start = i`) | 🔀 back to "forward only", now with a target |
| Q5 | Combination Sum II | B-4 + B-2 | ➕ `i + 1` and the Q2 skip |

All five use **the same template** (choose → recurse → un-choose). What changes is the loop start and the skip rule.

---

## Solved Q1 → unlock Q2

- **What's new:** duplicate inputs. Sort, then skip a value at the **same level** if it equals the previous one.
- **Learn:** [`study/02-subsets-permutations-combinations.md`](../study/02-subsets-permutations-combinations.md) · "Subsets" (the duplicates part).
- **Bridge drill:** draw the loop-form tree for `[1, 2, 2]`. Cross out the branch that repeats `[2]` at depth 1.
- **Retry with:** "`i > start && nums[i] == nums[i-1]` → skip."

## Solved Q2 → unlock Q3 🔀

- **What's new:** order matters. You can't "only look forward"; any unused element can go next.
- **Learn:** same file · "Permutations".
- **Bridge drill:** list the permutations of `[1,2,3]` as a tree: 3 branches, then 2, then 1. 6 leaves.
- **Retry with:** "Loop over all `i`; skip the used ones."

## Solved Q3 → unlock Q4 🔀

- **What's new:** back to forward-only (combinations), with a running **target** and **reuse** allowed.
- **Learn:** same file · "Combinations", and [`study/01-backtracking-template.md`](../study/01-backtracking-template.md) · "The template".
- **Bridge drill:** write the three possible recursive calls and say what each allows: `dfs(i)` reuse, `dfs(i+1)` no reuse, `dfs(0)` permutations.
- **Retry with:** "Pick `candidates[i]`, recurse with `i` (I may pick it again)."

## Solved Q4 → unlock Q5

- **What's new:** both previous tricks at once: no reuse (`i + 1`) and duplicate skipping.
- **Learn:** same file · "Combinations".
- **Bridge drill:** copy Q4, change one argument, paste the skip line from Q2.
- **Retry with:** "Sort, skip same-level duplicates, recurse with `i + 1`."
