# Good to practice · Hints · Trees & Tries

Open one hint at a time. 10 more minutes after each.

---

## 1 · Maximum Width of Binary Tree · [`MaximumWidthOfBinaryTree.java`](../good_to_practice/MaximumWidthOfBinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

Width counts the null gaps between nodes too. If you numbered positions like in an array-based heap, how would you get a level's width?
</details>

<details><summary>Hint 2 · Approach</summary>

Index nodes: left child `2i`, right `2i + 1`. Width = last index - first index + 1 per level. **T-2 + T-16 · position indexing**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Queue of `(node, index)`. At each level, subtract the level's first index from every index before computing children, or deep trees overflow.
</details>

---

## 2 · Recover Binary Search Tree · [`RecoverBinarySearchTree.java`](../good_to_practice/RecoverBinarySearchTree.java)

<details><summary>Hint 1 · Nudge</summary>

The inorder of a BST is sorted. Swap two numbers in a sorted list: how many "drops" (`prev > cur`) do you see?
</details>

<details><summary>Hint 2 · Approach</summary>

One or two. The first wrong node is `prev` at the first drop; the second is `cur` at the last drop. **T-9 · inorder = sorted**.
</details>

<details><summary>Hint 3 · Almost there</summary>

During inorder: `if (prev != null && prev.val > cur.val) { if (first == null) first = prev; second = cur; }`. Swap `first.val` and `second.val`.
</details>

---

## 3 · Design Add and Search Words · [`DesignAddAndSearchWordsDataStructure.java`](../good_to_practice/DesignAddAndSearchWordsDataStructure.java)

<details><summary>Hint 1 · Nudge</summary>

Without `.` it's a Trie. What should a `.` do when you're walking down?
</details>

<details><summary>Hint 2 · Approach</summary>

Try **every** child. That makes search a DFS. **T-14 · Trie** + DFS.
</details>

<details><summary>Hint 3 · Almost there</summary>

`search(node, word, i)`: `i == len` → `node.isEnd`. `.` → any non-null child returns true. Else follow the one child.
</details>

---

## 4 · Range Sum Query - Mutable · [`RangeSumQueryMutable.java`](../good_to_practice/RangeSumQueryMutable.java)

<details><summary>Hint 1 · Nudge</summary>

Prefix sums make queries `O(1)` but updates `O(n)`. What structure makes **both** `O(log n)`?
</details>

<details><summary>Hint 2 · Approach</summary>

Fenwick tree (BIT) or segment tree. **T-15**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Fenwick (1-indexed): `add(i, d)`: `for (; i <= n; i += i & -i) bit[i] += d`. `sum(i)`: `for (; i > 0; i -= i & -i) s += bit[i]`. `update` adds `val - nums[i]`. Range = `sum(r+1) - sum(l)`.
</details>

---

## 5 · Vertical Order Traversal · [`VerticalOrderTraversalOfABinaryTree.java`](../good_to_practice/VerticalOrderTraversalOfABinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

Give each node coordinates `(row, col)`. The ordering rules are just a sort order. What's the sort key?
</details>

<details><summary>Hint 2 · Approach</summary>

Collect `(col, row, val)` for every node, sort by col, then row, then value, then group by col. **T-16 · coordinates**.
</details>

<details><summary>Hint 3 · Almost there</summary>

DFS: left = `(row+1, col-1)`, right = `(row+1, col+1)`. `list.sort(comparing col, row, val)`; start a new group when col changes.
</details>

---

## 6 · Count of Smaller Numbers After Self · [`CountOfSmallerNumbersAfterSelf.java`](../good_to_practice/CountOfSmallerNumbersAfterSelf.java)

<details><summary>Hint 1 · Nudge</summary>

Go from right to left. Then the question for each element is: "among numbers I've already seen, how many are smaller?"
</details>

<details><summary>Hint 2 · Approach</summary>

A Fenwick tree over **values** answers "how many seen values `< x`" in `O(log n)`. **T-15**. (Alternative: merge sort counting.)
</details>

<details><summary>Hint 3 · Almost there</summary>

Values can be negative: compress (sort unique values, map to rank `1..m`) or shift by `+10001`. For `i` from right: `ans[i] = sum(rank - 1)`; `add(rank, 1)`.
</details>
