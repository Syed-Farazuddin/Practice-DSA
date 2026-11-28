# Binary Search

Binary search works whenever you can ask a yes/no question that is **false, false, ..., false, true, true, ..., true**
(monotonic) and you want the boundary. A sorted array is just one case: `nums[i] >= target` is monotonic.

Each step halves the range: **O(log n)**.

## Template 1 · Find an exact value

```java
int search(int[] nums, int target) {
    int lo = 0, hi = nums.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;         // not (lo + hi) / 2: that can overflow
        if (nums[mid] == target) return mid;
        if (nums[mid] < target) lo = mid + 1;
        else hi = mid - 1;
    }
    return -1;
}
```

## Template 2 · First index where a condition becomes true (lower bound)

This one template solves almost everything. **Invariant:** the answer is always inside `[lo, hi]`.

```java
int firstTrue(int lo, int hi) {               // hi can be n (meaning "none")
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        if (condition(mid)) hi = mid;         // mid might be the answer: keep it
        else lo = mid + 1;                    // mid is not the answer: drop it
    }
    return lo;
}
```

| Question | Condition | Range |
|---|---|---|
| Lower bound: first index with `nums[i] >= x` | `nums[mid] >= x` | `[0, n]` |
| Upper bound: first index with `nums[i] > x` | `nums[mid] > x` | `[0, n]` |
| First occurrence of `x` | lower bound, then check `nums[lo] == x` | |
| Last occurrence of `x` | upper bound − 1 | |
| Count of `x` | upper bound − lower bound | |
| Insert position | lower bound | |

Java built-ins: `Arrays.binarySearch(arr, x)` returns *some* index of x, or `-(insertionPoint) - 1` if missing.
`TreeSet` / `TreeMap` have `floor`, `ceiling`, `lower`, `higher`.

## Rotated sorted arrays

`[4, 5, 6, 7, 0, 1, 2]`: around any `mid`, **one half is always sorted**.

```java
while (lo <= hi) {
    int mid = lo + (hi - lo) / 2;
    if (nums[mid] == target) return mid;
    if (nums[lo] <= nums[mid]) {                          // left half is sorted
        if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
        else lo = mid + 1;
    } else {                                              // right half is sorted
        if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
        else hi = mid - 1;
    }
}
```

**Find Minimum in Rotated Sorted Array:** compare `nums[mid]` with `nums[hi]`: if `nums[mid] > nums[hi]` the minimum
is to the right (`lo = mid + 1`), else it's at `mid` or to the left (`hi = mid`).

## Binary search on the answer

When the question is "find the **minimum X** such that something is possible" and "possible" is monotonic in X:

1. Find the range of possible answers `[lo, hi]`.
2. Write `boolean feasible(X)`, usually a greedy O(n) check.
3. Binary search for the first feasible X (Template 2).

```java
int minEatingSpeed(int[] piles, int h) {
    int lo = 1, hi = Arrays.stream(piles).max().getAsInt();
    while (lo < hi) {
        int k = lo + (hi - lo) / 2;
        long hours = 0;
        for (int p : piles) hours += (p + k - 1) / k;     // ceil(p / k)
        if (hours <= h) hi = k;                            // fast enough: try slower
        else lo = k + 1;
    }
    return lo;
}
```

| Problem | Answer range | feasible(X) |
|---|---|---|
| Koko Eating Bananas | `[1, max pile]` | hours at speed X ≤ h |
| Capacity to Ship Packages | `[max weight, sum]` | days needed with capacity X ≤ days |
| Split Array Largest Sum | `[max, sum]` | pieces needed with max sum X ≤ k |
| Minimum Days to Make Bouquets | `[min day, max day]` | bouquets ready by day X ≥ m |
| Aggressive Cows / Magnetic Force | `[1, range]` (maximise: last true) | can place all with gap ≥ X |
| Kth Smallest in a Sorted Matrix | `[min, max]` value | count of elements ≤ X ≥ k |

**Time:** O(n · log(range)).

## Median of Two Sorted Arrays (the hard one)

Binary search the **cut** in the smaller array. Cutting `A` at `i` and `B` at `j = (m + n + 1) / 2 - i` gives a left
half with half of all elements. The cut is right when `A[i-1] <= B[j]` and `B[j-1] <= A[i]` (use ±∞ outside the arrays).
Then the median is `max(left side)` (odd total) or the average of `max(left)` and `min(right)` (even total).
O(log(min(m, n))).

## Avoiding off-by-one bugs

- Decide whether `hi` is inclusive (`lo <= hi`, `hi = mid - 1`) or exclusive (`lo < hi`, `hi = mid`) and stick to it.
- If you write `lo = mid` (not `mid + 1`), use `mid = lo + (hi - lo + 1) / 2`, or the loop never ends when `hi = lo + 1`.
- Test with arrays of size 0, 1 and 2.
