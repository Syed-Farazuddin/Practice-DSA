# Day 25 · Ability · Two pointers & sliding window

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Valid Palindrome | W-1 · opposite ends | start |
| Q2 | Two Sum II | W-1 · move based on the sum | ➕ the sum decides which pointer moves |
| Q3 | 3Sum | W-2 · sort, fix one, Two Sum II | ➕ outer loop + duplicate skipping |
| Q4 | Longest Substring Without Repeating | W-3 · variable window | 🔀 same-direction window |
| Q5 | Longest Repeating Character Replacement | W-4 · validity via max frequency | ➕ a smarter "is valid" check |
| Q6 | Minimum Window Substring | W-5 · shrink while valid | ➕ minimize instead of maximize |

**Two families:** Q1-Q3 = two pointers from both ends. Q4-Q6 = sliding window. Solving Q1-Q3 doesn't unlock Q4.

---

## Solved Q1 → unlock Q2

- **What's new:** using sorted order to decide **which** pointer to move.
- **Learn:** [`study/01-two-pointers.md`](../study/01-two-pointers.md) · "Type 1 · Opposite ends".
- **Bridge drill:** on `[2,7,11,15]`, target 9, write `l, r, sum` at each step.
- **Retry with:** "Too big → `r--`. Too small → `l++`."

## Solved Q2 → unlock Q3

- **What's new:** reduce 3 to 2 by fixing one element, plus skipping duplicates at **both** levels.
- **Learn:** same file · "Type 1 · Opposite ends" (3Sum part).
- **Bridge drill:** sort `[-1,0,1,2,-1,-4]` and list which `i` values you'd skip.
- **Retry with:** "For each distinct `a`, Two Sum II for `-a` on the right side."

## Solved Q3 → unlock Q4 🔀

- **What's new:** both pointers move **the same direction**; the window grows on the right and shrinks on the left.
- **Learn:** [`study/02-sliding-window.md`](../study/02-sliding-window.md) · "Variable-size window: the master template".
- **Bridge drill:** write the template from memory: `for r { add(r); while (invalid) remove(l++); update answer; }`.
- **Retry with:** "Invalid = some char count > 1."

## Solved Q4 → unlock Q5

- **What's new:** the validity check isn't "no repeats", it's `len - maxFreq <= k`.
- **Learn:** same file · "Variable-size window: the master template".
- **Bridge drill:** for `"AABABBA"`, `k = 1`, compute `len - maxFreq` for the window `"AABA"` (=1, valid) and `"AABAB"` (=2, invalid).
- **Retry with:** "Same template; only the `while` condition changes."

## Solved Q5 → unlock Q6

- **What's new:** you want the **smallest** valid window, so the answer is recorded **inside** the shrink loop, and "valid" means "covers all of `t`" (a `missing` counter).
- **Learn:** same file · "Variable-size window: the master template" (minimum version).
- **Bridge drill:** write the difference in one line: longest → update after shrinking while invalid; shortest → update while shrinking a valid window.
- **Retry with:** "Expand until nothing is missing; shrink while nothing is missing; record each time."
