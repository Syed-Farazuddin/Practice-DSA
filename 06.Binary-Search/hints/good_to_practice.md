# Good to practice · Hints · Binary Search

Open one hint at a time. 10 more minutes after each.

---

## 1 · Find Minimum in Rotated Sorted Array · [`FindMinimumInRotatedSortedArray.java`](../good_to_practice/FindMinimumInRotatedSortedArray.java)

<details><summary>Hint 1 · Nudge</summary>

Compare `nums[mid]` with the **last** element. What does `nums[mid] > nums[hi]` tell you about where the drop is?
</details>

<details><summary>Hint 2 · Approach</summary>

The drop (the minimum) is to the right of `mid`. Otherwise it's at `mid` or to the left. **S-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (lo < hi) { mid; if (nums[mid] > nums[hi]) lo = mid + 1; else hi = mid; } return nums[lo];`
</details>

---

## 2 · Find Peak Element · [`FindPeakElement.java`](../good_to_practice/FindPeakElement.java)

<details><summary>Hint 1 · Nudge</summary>

The array isn't sorted. But if `nums[mid] < nums[mid + 1]`, you're walking uphill. Must there be a peak in that direction?
</details>

<details><summary>Hint 2 · Approach</summary>

Yes: the edges count as `-infinity`, so uphill must end somewhere. Move toward the higher neighbour. **S-7 · binary search on a slope**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (lo < hi) { mid; if (nums[mid] < nums[mid + 1]) lo = mid + 1; else hi = mid; } return lo;`
</details>

---

## 3 · Capacity To Ship Packages Within D Days · [`CapacityToShipPackagesWithinDDays.java`](../good_to_practice/CapacityToShipPackagesWithinDDays.java)

<details><summary>Hint 1 · Nudge</summary>

It's Koko's question in disguise. What's being searched, and what's the yes/no check?
</details>

<details><summary>Hint 2 · Approach</summary>

Search the capacity; check = greedy day count with that capacity `<= days`. **S-4**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Range `[max(weights), sum(weights)]`. Greedy: add packages to the current day until one doesn't fit, then `days++`.
</details>

---

## 4 · Kth Smallest Element in a Sorted Matrix · [`KthSmallestElementInASortedMatrix.java`](../good_to_practice/KthSmallestElementInASortedMatrix.java)

<details><summary>Hint 1 · Nudge</summary>

Binary search on indices doesn't work: the matrix isn't one sorted list. What about binary searching on the **value**?
</details>

<details><summary>Hint 2 · Approach</summary>

For a value `x`, count elements `<= x` in `O(n)` using the staircase walk. Find the smallest `x` with count `>= k`. **S-6 · binary search on value + count**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Count: start bottom-left; `m[r][c] <= x` → `count += r + 1; c++`, else `r--`. Range `[m[0][0], m[n-1][n-1]]`, lower-bound loop.
</details>

---

## 5 · Split Array Largest Sum · [`SplitArrayLargestSum.java`](../good_to_practice/SplitArrayLargestSum.java)

<details><summary>Hint 1 · Nudge</summary>

Have you seen "minimize the maximum load across `k` groups of contiguous items" before?
</details>

<details><summary>Hint 2 · Approach</summary>

It's Capacity To Ship with `days = k`. **S-4**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Same range and greedy check. Use `long` for sums.
</details>
