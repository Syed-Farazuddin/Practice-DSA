# Day 23 · Ability · Stacks & monotonic stacks

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Valid Parentheses | K-1 · matching | start |
| Q2 | Min Stack | K-2 · store extra info per entry | 🔀 augmented stack |
| Q3 | Daily Temperatures | K-3 · monotonic decreasing stack | 🔀 pop to answer waiting items |
| Q4 | Largest Rectangle in Histogram | K-4 · previous / next smaller | ➕ (of Q3) increasing stack, compute area on pop |
| Q5 | Trapping Rain Water | W-9 · two pointers (or stack) | 🔀 water at i = min of two walls |

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** each stack entry stores **extra info** (the min at that time) so popping restores it automatically.
- **Learn:** [`study/01-stack-and-monotonic-stack.md`](../study/01-stack-and-monotonic-stack.md) · "Min Stack".
- **Bridge drill:** push `5, 3, 7, 2`, pop twice. Write the pair stack after each step; min goes `5, 3, 3, 2, 3, 3`.
- **Retry with:** "Push `(value, min so far)`."

## Solved Q2 → unlock Q3 🔀

- **What's new:** the **monotonic stack**: items wait on the stack until something bigger arrives and answers them.
- **Learn:** same file · "Monotonic stack".
- **Bridge drill:** trace `[73,74,75,71,69,72,76,73]`: write the stack (indexes) after each day and which days get answered.
- **Retry with:** "While today is warmer than the top, pop and answer it."

## Solved Q3 → unlock Q4

- **What's new:** using the stack for **previous smaller** and **next smaller** at once, and computing the area at pop time.
- **Learn:** same file · "Largest Rectangle in Histogram".
- **Bridge drill:** for `[2,1,5,6,2,3]`, write for each bar its previous-smaller and next-smaller index. Bar `5` (index 2): `1` and `4` → width 2 → area 10.
- **Retry with:** "When a bar is popped, the current index is its right limit and the new top is its left limit."

## Solved Q4 → unlock Q5 🔀

- **What's new:** per-position thinking (`min(maxLeft, maxRight) - h[i]`) and the two-pointer argument for `O(1)` space.
- **Learn:** same file · "Trapping Rain Water", and [`09.Sliding-Window-Two-Pointers/study/01-two-pointers.md`](../../09.Sliding-Window-Two-Pointers/study/01-two-pointers.md) · "Type 1 · Opposite ends".
- **Bridge drill:** build `maxLeft[]` and `maxRight[]` for `[0,1,0,2,1,0,1,3,2,1,2,1]`, then sum `min - h` → 6. Two pointers after.
- **Retry with:** "Water above i is limited by the shorter of the tallest walls on each side."
