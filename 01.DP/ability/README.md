# 01.DP · Ability

**"I solved 3 questions today but I'm stuck on the next 2. What do I learn?"** This folder answers exactly that.

## How to use it

1. Open today's file (e.g. [`day04.md`](day04.md)).
2. Look at the **Approach map** at the top: it shows which approach each question needs and whether the next one
   is the **same approach with a twist (➕)** or a **different approach (🔀)**.
3. Find the section **"Solved up to Qk → unlock Q(k+1)"** for the last question you solved. It tells you:
   - **What's new:** the one idea the next question needs that the previous ones didn't.
   - **Learn:** the exact study note section to read.
   - **Bridge drill:** a 10-minute mini-exercise that builds that idea on its own.
   - **Retry with:** the thought to start the next question from.

| Mark | Meaning |
|---|---|
| ➕ | Same approach as the previous question, one extra twist. Don't switch technique; reread your last solution. |
| 🔀 | Different approach. Your previous solution won't stretch to cover it; learn the new tool first. |

All approach codes (`DP-1`, `DP-5`...) are explained with templates in [`00.Approaches/dp.md`](../../00.Approaches/dp.md).

## Files

- [`day01.md`](day01.md) · 1D DP
- [`day02.md`](day02.md) · DP on grids
- [`day03.md`](day03.md) · Subsequences & knapsack
- [`day04.md`](day04.md) · DP on strings
- [`day05.md`](day05.md) · Stocks & LIS
- [`day06.md`](day06.md) · Partition & interval DP
- [`day07.md`](day07.md) · Hard mix: bitmask, trees, matching

## Topic-level ladder (which skill unlocks which day)

```
DP-1 1D recurrence ──► DP-2 grid ──► DP-3 0/1 knapsack ──► DP-4 unbounded
        │                                    │
        └──► DP-6 state machine (stocks)     └──► DP-5 two strings ──► wildcard / regex (Day 7)
DP-7 LIS (needs binary search, 06.Binary-Search)
DP-8 front partition ──► DP-9 interval (MCM) ──► burst balloons
DP-10 tree DP (needs postorder DFS, 04.Trees) · DP-11 bitmask (needs bit ops, 10.Arrays-Hashing/study/02)
```

If a day feels impossible, check whether the arrow **into** it is solid first.
