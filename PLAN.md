# 30-Day DSA Plan

> Interview in a week? Follow [`SPRINT.md`](SPRINT.md) first: 7 days, ~45 must-know problems from this plan.

Topics run **hardest → easiest** (DP first, arrays last). Inside every topic, questions run **easiest → hardest**, so each topic starts with a warm-up and ends at interview level.

133 problems over 26 days, then 4 days of mock interviews. Tick each box when its file prints `ALL PASSED`.

## Daily routine (about 5 hours)

| Time | What |
|---|---|
| 30 min | Read today's topic in `study/`, then write the core template from memory |
| 3 h | Solve today's questions in order (easy → hard). Timebox: 20 min Easy, 25 min Medium, 40 min Hard |
| 45 min | Re-solve problems you needed help with 1, 3 and 7 days ago (blank file) |
| 20 min | One note per problem: pattern, key insight, time and space complexity |

## Rules

1. Stuck past the timebox? Open the topic's `hints/dayNN.md` and reveal one hint at a time (10 more minutes after
   each). Still stuck after Hint 3? Read the approach (not the code) on LeetCode, close it, then write the code yourself.
2. Solved the first questions of the day but the rest won't move? Open the topic's `ability/dayNN.md`: it tells you
   whether the next question needs a **new approach** and what to learn first. All approaches: [`00.Approaches/`](00.Approaches/README.md).
3. Say the time and space complexity out loud before you code.
4. Add ⭐ next to any problem below where you needed help. ⭐ problems are your re-solve list for days 27-29.
5. Behind schedule? Skip the last question of the day, never the re-solve block.
6. Free time? Pick from that topic's `good_to_practice/` folder.


## 01.DP · Dynamic Programming

Study first: [`01.DP/study/`](01.DP/study/) · Extra: [`good_to_practice/`](01.DP/good_to_practice/README.md)

### Day 1 · 1D DP  ·  [`01.DP/solve/day01`](01.DP/solve/day01/README.md)

- [x] Q1 · [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) · 🟢 Easy
- [x] Q2 · [Frog Jump](https://www.naukri.com/code360/problems/frog-jump_3621012) · 🟢 Easy
- [x] Q3 · [Frog Jump with K Distances](https://www.geeksforgeeks.org/problems/minimal-cost/1) · 🟡 Medium
- [x] Q4 · [House Robber](https://leetcode.com/problems/house-robber/) · 🟡 Medium
- [x] Q5 · [House Robber II](https://leetcode.com/problems/house-robber-ii/) · 🟡 Medium

### Day 2 · DP on grids  ·  [`01.DP/solve/day02`](01.DP/solve/day02/README.md)

- [ ] Q1 · [Unique Paths](https://leetcode.com/problems/unique-paths/) · 🟡 Medium
- [ ] Q2 · [Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) · 🟡 Medium
- [ ] Q3 · [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) · 🟡 Medium
- [ ] Q4 · [Triangle](https://leetcode.com/problems/triangle/) · 🟡 Medium
- [ ] Q5 · [Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/) · 🟡 Medium

### Day 3 · Subsequences & knapsack  ·  [`01.DP/solve/day03`](01.DP/solve/day03/README.md)

- [ ] Q1 · [Subset Sum](https://www.geeksforgeeks.org/problems/subset-sum-problem-1611555638/1) · 🟡 Medium
- [ ] Q2 · [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) · 🟡 Medium
- [ ] Q3 · [Target Sum](https://leetcode.com/problems/target-sum/) · 🟡 Medium
- [ ] Q4 · [Coin Change](https://leetcode.com/problems/coin-change/) · 🟡 Medium
- [ ] Q5 · [Coin Change II](https://leetcode.com/problems/coin-change-ii/) · 🟡 Medium

### Day 4 · DP on strings  ·  [`01.DP/solve/day04`](01.DP/solve/day04/README.md)

- [ ] Q1 · [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) · 🟡 Medium
- [ ] Q2 · [Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/) · 🟡 Medium
- [ ] Q3 · [Delete Operation for Two Strings](https://leetcode.com/problems/delete-operation-for-two-strings/) · 🟡 Medium
- [ ] Q4 · [Edit Distance](https://leetcode.com/problems/edit-distance/) · 🟡 Medium
- [ ] Q5 · [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) · 🔴 Hard

### Day 5 · Stocks & LIS  ·  [`01.DP/solve/day05`](01.DP/solve/day05/README.md)

- [ ] Q1 · [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) · 🟢 Easy
- [ ] Q2 · [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) · 🟡 Medium
- [ ] Q3 · [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) · 🟡 Medium
- [ ] Q4 · [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) · 🟡 Medium
- [ ] Q5 · [Russian Doll Envelopes](https://leetcode.com/problems/russian-doll-envelopes/) · 🔴 Hard

### Day 6 · Partition & interval DP  ·  [`01.DP/solve/day06`](01.DP/solve/day06/README.md)

- [ ] Q1 · [Maximal Square](https://leetcode.com/problems/maximal-square/) · 🟡 Medium
- [ ] Q2 · [Palindrome Partitioning II](https://leetcode.com/problems/palindrome-partitioning-ii/) · 🔴 Hard
- [ ] Q3 · [Minimum Cost to Cut a Stick](https://leetcode.com/problems/minimum-cost-to-cut-a-stick/) · 🔴 Hard
- [ ] Q4 · [Burst Balloons](https://leetcode.com/problems/burst-balloons/) · 🔴 Hard

### Day 7 · Hard mix: bitmask, trees, matching  ·  [`01.DP/solve/day07`](01.DP/solve/day07/README.md)

- [ ] Q1 · [Word Break](https://leetcode.com/problems/word-break/) · 🟡 Medium
- [ ] Q2 · [House Robber III](https://leetcode.com/problems/house-robber-iii/) · 🟡 Medium
- [ ] Q3 · [Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) · 🟡 Medium
- [ ] Q4 · [Wildcard Matching](https://leetcode.com/problems/wildcard-matching/) · 🔴 Hard
- [ ] Q5 · [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) · 🔴 Hard


## 02.Graphs · Graphs

Study first: [`02.Graphs/study/`](02.Graphs/study/) · Extra: [`good_to_practice/`](02.Graphs/good_to_practice/README.md)

### Day 8 · BFS & DFS basics  ·  [`02.Graphs/solve/day08`](02.Graphs/solve/day08/README.md)

- [ ] Q1 · [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/) · 🟢 Easy
- [ ] Q2 · [Flood Fill](https://leetcode.com/problems/flood-fill/) · 🟢 Easy
- [ ] Q3 · [Number of Provinces](https://leetcode.com/problems/number-of-provinces/) · 🟡 Medium
- [ ] Q4 · [Number of Islands](https://leetcode.com/problems/number-of-islands/) · 🟡 Medium
- [ ] Q5 · [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) · 🟡 Medium

### Day 9 · BFS patterns  ·  [`02.Graphs/solve/day09`](02.Graphs/solve/day09/README.md)

- [ ] Q1 · [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) · 🟡 Medium
- [ ] Q2 · [01 Matrix](https://leetcode.com/problems/01-matrix/) · 🟡 Medium
- [ ] Q3 · [Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) · 🟡 Medium
- [ ] Q4 · [Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/) · 🟡 Medium
- [ ] Q5 · [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) · 🟡 Medium

### Day 10 · Cycles & topological sort  ·  [`02.Graphs/solve/day10`](02.Graphs/solve/day10/README.md)

- [ ] Q1 · [Course Schedule](https://leetcode.com/problems/course-schedule/) · 🟡 Medium
- [ ] Q2 · [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) · 🟡 Medium
- [ ] Q3 · [Find Eventual Safe States](https://leetcode.com/problems/find-eventual-safe-states/) · 🟡 Medium
- [ ] Q4 · [Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) · 🟡 Medium
- [ ] Q5 · [Alien Dictionary](https://www.geeksforgeeks.org/problems/alien-dictionary/1) · 🔴 Hard

### Day 11 · Shortest paths  ·  [`02.Graphs/solve/day11`](02.Graphs/solve/day11/README.md)

- [ ] Q1 · [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/) · 🟡 Medium
- [ ] Q2 · [Network Delay Time](https://leetcode.com/problems/network-delay-time/) · 🟡 Medium
- [ ] Q3 · [Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/) · 🟡 Medium
- [ ] Q4 · [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) · 🟡 Medium
- [ ] Q5 · [Find the City With the Smallest Number of Neighbors at a Threshold Distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) · 🟡 Medium

### Day 12 · Union-Find & MST  ·  [`02.Graphs/solve/day12`](02.Graphs/solve/day12/README.md)

- [ ] Q1 · [Redundant Connection](https://leetcode.com/problems/redundant-connection/) · 🟡 Medium
- [ ] Q2 · [Number of Operations to Make Network Connected](https://leetcode.com/problems/number-of-operations-to-make-network-connected/) · 🟡 Medium
- [ ] Q3 · [Accounts Merge](https://leetcode.com/problems/accounts-merge/) · 🟡 Medium
- [ ] Q4 · [Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) · 🟡 Medium
- [ ] Q5 · [Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/) · 🔴 Hard

### Day 13 · Hard graphs  ·  [`02.Graphs/solve/day13`](02.Graphs/solve/day13/README.md)

- [ ] Q1 · [Word Ladder](https://leetcode.com/problems/word-ladder/) · 🔴 Hard
- [ ] Q2 · [Strongly Connected Components (Kosaraju)](https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1) · 🟡 Medium
- [ ] Q3 · [Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/) · 🔴 Hard
- [ ] Q4 · [Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/) · 🔴 Hard


## 03.Backtracking · Backtracking

Study first: [`03.Backtracking/study/`](03.Backtracking/study/) · Extra: [`good_to_practice/`](03.Backtracking/good_to_practice/README.md)

### Day 14 · Subsets, permutations, combinations  ·  [`03.Backtracking/solve/day14`](03.Backtracking/solve/day14/README.md)

- [ ] Q1 · [Subsets](https://leetcode.com/problems/subsets/) · 🟡 Medium
- [ ] Q2 · [Subsets II](https://leetcode.com/problems/subsets-ii/) · 🟡 Medium
- [ ] Q3 · [Permutations](https://leetcode.com/problems/permutations/) · 🟡 Medium
- [ ] Q4 · [Combination Sum](https://leetcode.com/problems/combination-sum/) · 🟡 Medium
- [ ] Q5 · [Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) · 🟡 Medium

### Day 15 · Strings & grids  ·  [`03.Backtracking/solve/day15`](03.Backtracking/solve/day15/README.md)

- [ ] Q1 · [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) · 🟡 Medium
- [ ] Q2 · [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) · 🟡 Medium
- [ ] Q3 · [Permutations II](https://leetcode.com/problems/permutations-ii/) · 🟡 Medium
- [ ] Q4 · [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) · 🟡 Medium
- [ ] Q5 · [Word Search](https://leetcode.com/problems/word-search/) · 🟡 Medium

### Day 16 · Constraint search & pruning  ·  [`03.Backtracking/solve/day16`](03.Backtracking/solve/day16/README.md)

- [ ] Q1 · [Matchsticks to Square](https://leetcode.com/problems/matchsticks-to-square/) · 🟡 Medium
- [ ] Q2 · [N-Queens](https://leetcode.com/problems/n-queens/) · 🔴 Hard
- [ ] Q3 · [Sudoku Solver](https://leetcode.com/problems/sudoku-solver/) · 🔴 Hard
- [ ] Q4 · [Word Search II](https://leetcode.com/problems/word-search-ii/) · 🔴 Hard


## 04.Trees · Trees & Tries

Study first: [`04.Trees/study/`](04.Trees/study/) · Extra: [`good_to_practice/`](04.Trees/good_to_practice/README.md)

### Day 17 · Traversals  ·  [`04.Trees/solve/day17`](04.Trees/solve/day17/README.md)

- [ ] Q1 · [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) · 🟢 Easy
- [ ] Q2 · [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) · 🟢 Easy
- [ ] Q3 · [Same Tree](https://leetcode.com/problems/same-tree/) · 🟢 Easy
- [ ] Q4 · [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) · 🟢 Easy
- [ ] Q5 · [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) · 🟡 Medium
- [ ] Q6 · [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) · 🟡 Medium

### Day 18 · Heights, paths & LCA  ·  [`04.Trees/solve/day18`](04.Trees/solve/day18/README.md)

- [ ] Q1 · [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) · 🟢 Easy
- [ ] Q2 · [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) · 🟢 Easy
- [ ] Q3 · [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) · 🟡 Medium
- [ ] Q4 · [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) · 🟡 Medium
- [ ] Q5 · [Path Sum III](https://leetcode.com/problems/path-sum-iii/) · 🟡 Medium
- [ ] Q6 · [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) · 🟡 Medium

### Day 19 · BSTs & construction  ·  [`04.Trees/solve/day19`](04.Trees/solve/day19/README.md)

- [ ] Q1 · [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) · 🟢 Easy
- [ ] Q2 · [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) · 🟡 Medium
- [ ] Q3 · [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) · 🟡 Medium
- [ ] Q4 · [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) · 🟡 Medium
- [ ] Q5 · [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) · 🟡 Medium
- [ ] Q6 · [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) · 🟡 Medium

### Day 20 · Tries & hard trees  ·  [`04.Trees/solve/day20`](04.Trees/solve/day20/README.md)

- [ ] Q1 · [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) · 🟡 Medium
- [ ] Q2 · [Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) · 🟡 Medium
- [ ] Q3 · [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) · 🔴 Hard
- [ ] Q4 · [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) · 🔴 Hard
- [ ] Q5 · [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) · 🔴 Hard


## 05.Heaps-Intervals · Heaps & Intervals

Study first: [`05.Heaps-Intervals/study/`](05.Heaps-Intervals/study/) · Extra: [`good_to_practice/`](05.Heaps-Intervals/good_to_practice/README.md)

### Day 21 · Heaps & intervals  ·  [`05.Heaps-Intervals/solve/day21`](05.Heaps-Intervals/solve/day21/README.md)

- [ ] Q1 · [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) · 🟢 Easy
- [ ] Q2 · [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) · 🟡 Medium
- [ ] Q3 · [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) · 🟡 Medium
- [ ] Q4 · [Merge Intervals](https://leetcode.com/problems/merge-intervals/) · 🟡 Medium
- [ ] Q5 · [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) · 🔴 Hard


## 06.Binary-Search · Binary Search

Study first: [`06.Binary-Search/study/`](06.Binary-Search/study/) · Extra: [`good_to_practice/`](06.Binary-Search/good_to_practice/README.md)

### Day 22 · Binary search  ·  [`06.Binary-Search/solve/day22`](06.Binary-Search/solve/day22/README.md)

- [ ] Q1 · [Binary Search](https://leetcode.com/problems/binary-search/) · 🟢 Easy
- [ ] Q2 · [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) · 🟡 Medium
- [ ] Q3 · [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) · 🟡 Medium
- [ ] Q4 · [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) · 🟡 Medium
- [ ] Q5 · [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) · 🔴 Hard


## 07.Stack · Stack & Monotonic Stack

Study first: [`07.Stack/study/`](07.Stack/study/) · Extra: [`good_to_practice/`](07.Stack/good_to_practice/README.md)

### Day 23 · Stacks & monotonic stacks  ·  [`07.Stack/solve/day23`](07.Stack/solve/day23/README.md)

- [ ] Q1 · [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) · 🟢 Easy
- [ ] Q2 · [Min Stack](https://leetcode.com/problems/min-stack/) · 🟡 Medium
- [ ] Q3 · [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) · 🟡 Medium
- [ ] Q4 · [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) · 🔴 Hard
- [ ] Q5 · [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) · 🔴 Hard


## 08.Linked-List · Linked Lists

Study first: [`08.Linked-List/study/`](08.Linked-List/study/) · Extra: [`good_to_practice/`](08.Linked-List/good_to_practice/README.md)

### Day 24 · Linked lists  ·  [`08.Linked-List/solve/day24`](08.Linked-List/solve/day24/README.md)

- [ ] Q1 · [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) · 🟢 Easy
- [ ] Q2 · [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) · 🟢 Easy
- [ ] Q3 · [Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) · 🟡 Medium
- [ ] Q4 · [Reorder List](https://leetcode.com/problems/reorder-list/) · 🟡 Medium
- [ ] Q5 · [LRU Cache](https://leetcode.com/problems/lru-cache/) · 🟡 Medium
- [ ] Q6 · [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) · 🔴 Hard


## 09.Sliding-Window-Two-Pointers · Sliding Window & Two Pointers

Study first: [`09.Sliding-Window-Two-Pointers/study/`](09.Sliding-Window-Two-Pointers/study/) · Extra: [`good_to_practice/`](09.Sliding-Window-Two-Pointers/good_to_practice/README.md)

### Day 25 · Two pointers & sliding window  ·  [`09.Sliding-Window-Two-Pointers/solve/day25`](09.Sliding-Window-Two-Pointers/solve/day25/README.md)

- [ ] Q1 · [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) · 🟢 Easy
- [ ] Q2 · [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) · 🟡 Medium
- [ ] Q3 · [3Sum](https://leetcode.com/problems/3sum/) · 🟡 Medium
- [ ] Q4 · [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) · 🟡 Medium
- [ ] Q5 · [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) · 🟡 Medium
- [ ] Q6 · [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) · 🔴 Hard


## 10.Arrays-Hashing · Arrays, Hashing & Bits

Study first: [`10.Arrays-Hashing/study/`](10.Arrays-Hashing/study/) · Extra: [`good_to_practice/`](10.Arrays-Hashing/good_to_practice/README.md)

### Day 26 · Arrays, hashing & bits  ·  [`10.Arrays-Hashing/solve/day26`](10.Arrays-Hashing/solve/day26/README.md)

- [ ] Q1 · [Two Sum](https://leetcode.com/problems/two-sum/) · 🟢 Easy
- [ ] Q2 · [Single Number](https://leetcode.com/problems/single-number/) · 🟢 Easy
- [ ] Q3 · [Group Anagrams](https://leetcode.com/problems/group-anagrams/) · 🟡 Medium
- [ ] Q4 · [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) · 🟡 Medium
- [ ] Q5 · [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) · 🟡 Medium
- [ ] Q6 · [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) · 🟡 Medium


## 11.Mock-Interviews

- [ ] Day 27 · Mock interview 1 · [`11.Mock-Interviews/day27`](11.Mock-Interviews/day27/README.md)
- [ ] Day 28 · Re-solve day · [`11.Mock-Interviews/day28`](11.Mock-Interviews/day28/README.md)
- [ ] Day 29 · Mock interview 2 · [`11.Mock-Interviews/day29`](11.Mock-Interviews/day29/README.md)
- [ ] Day 30 · Light day · [`11.Mock-Interviews/day30`](11.Mock-Interviews/day30/README.md)
