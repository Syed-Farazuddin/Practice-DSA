# Hashing, Prefix Sums and Array Tricks

## Hash maps and sets

`HashMap` / `HashSet`: O(1) average insert, delete and lookup. Trade memory for speed.

| Pattern | Example |
|---|---|
| **Seen before?** | Two Sum: store `value → index`; look up `target - x` before inserting `x` |
| **Count frequencies** | `map.merge(x, 1, Integer::sum)` → Top K Frequent, Valid Anagram |
| **Group by a key** | Group Anagrams: key = sorted letters (or the 26-count array as a string) |
| **Set for O(1) membership** | Longest Consecutive Sequence: only start counting at `x` when `x - 1` isn't in the set → O(n) |

```java
Map<Integer, Integer> index = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    Integer j = index.get(target - nums[i]);
    if (j != null) return new int[] {j, i};
    index.put(nums[i], i);
}
```

## Prefix sums

`prefix[i]` = sum of the first `i` elements (`prefix[0] = 0`). Then **sum(l..r) = prefix[r + 1] - prefix[l]** in O(1).

```java
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
```

2D: `P[i][j]` = sum of the rectangle from `(0, 0)` to `(i-1, j-1)`; a sub-rectangle's sum uses inclusion-exclusion
of four corners.

### Prefix sum + HashMap: subarrays with a target sum

A subarray `(i, j]` sums to `k` exactly when `prefix[j] - prefix[i] = k`, i.e. we've seen `prefix[j] - k` before.

```java
int subarraySum(int[] nums, int k) {
    Map<Integer, Integer> seen = new HashMap<>();
    seen.put(0, 1);                                  // the empty prefix
    int sum = 0, count = 0;
    for (int x : nums) {
        sum += x;
        count += seen.getOrDefault(sum - k, 0);
        seen.merge(sum, 1, Integer::sum);
    }
    return count;
}
```

Works with **negative numbers** (unlike a sliding window). Variants: Continuous Subarray Sum (store `sum % k`),
Contiguous Array (treat 0 as −1, find sum 0), Path Sum III (the same on a tree path).

### Prefix and suffix products

Product of Array Except Self: `answer[i] = (product of everything left of i) × (product of everything right of i)`.
Fill left products into the answer array, then sweep from the right with a running suffix product. O(1) extra space.

### Difference array: range updates

Add `v` to every element in `[l, r]` many times, then read the array once: `diff[l] += v; diff[r + 1] -= v;`, then
take the prefix sum of `diff`. (Car Pooling, Corporate Flight Bookings.)

## In-place index tricks (O(1) extra space)

When values are in `1..n`, the **array itself can be the hash map**:
- **Cyclic sort:** swap each value `v` to index `v - 1`. Then the first index `i` with `nums[i] != i + 1` reveals the
  missing number (First Missing Positive, Find All Duplicates, Missing Number).
- **Sign marking:** mark that value `v` was seen by making `nums[v - 1]` negative.

## Boyer-Moore voting

Majority element (> n/2): keep a `candidate` and a `count`; equal → `count++`, different → `count--`, zero → take the
new element as candidate. For > n/3 (Majority Element II): two candidates, then a second pass to verify their counts.

## Matrix in-place tricks

- **Set Matrix Zeroes:** use the first row and first column as markers, with two flags for whether they had zeros themselves.
- **Rotate Image 90°:** transpose, then reverse each row.
- **Spiral Order:** four boundaries (`top`, `bottom`, `left`, `right`) shrinking inward.

## Next Permutation

1. From the right, find the first `i` with `nums[i] < nums[i + 1]` (if none, reverse everything).
2. From the right, find the first `j` with `nums[j] > nums[i]`; swap `i` and `j`.
3. Reverse the suffix after `i`.
