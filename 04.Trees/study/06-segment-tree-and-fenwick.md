# Segment Trees and Fenwick Trees (Binary Indexed Trees)

**Problem:** an array changes (`update(i, val)`) and you're asked range questions (`sum(l, r)`, min, max) many times.

| Approach | Update | Range query |
|---|---|---|
| Plain array | O(1) | O(n) |
| Prefix sums | O(n) (rebuild) | O(1) |
| **Fenwick tree** | O(log n) | O(log n), sums (and anything invertible) |
| **Segment tree** | O(log n) | O(log n), sum, min, max, gcd, any associative operation |

## Segment tree

A binary tree where each node stores the answer (e.g. the sum) for a range of the array. The root covers `[0, n-1]`;
a node covering `[l, r]` has children `[l, mid]` and `[mid+1, r]`. Leaves are single elements.
Store it in an array of size `4n` (node `i` → children `2i+1`, `2i+2`).

```java
class SegmentTree {
    private final int n;
    private final int[] tree;

    SegmentTree(int[] nums) {
        n = nums.length;
        tree = new int[4 * n];
        if (n > 0) build(nums, 0, 0, n - 1);
    }

    private void build(int[] nums, int node, int l, int r) {
        if (l == r) { tree[node] = nums[l]; return; }
        int mid = (l + r) / 2;
        build(nums, 2 * node + 1, l, mid);
        build(nums, 2 * node + 2, mid + 1, r);
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    void update(int index, int val) { update(0, 0, n - 1, index, val); }

    private void update(int node, int l, int r, int index, int val) {
        if (l == r) { tree[node] = val; return; }
        int mid = (l + r) / 2;
        if (index <= mid) update(2 * node + 1, l, mid, index, val);
        else update(2 * node + 2, mid + 1, r, index, val);
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    int query(int ql, int qr) { return query(0, 0, n - 1, ql, qr); }

    private int query(int node, int l, int r, int ql, int qr) {
        if (qr < l || r < ql) return 0;                    // no overlap
        if (ql <= l && r <= qr) return tree[node];         // full overlap
        int mid = (l + r) / 2;                             // partial overlap: ask both children
        return query(2 * node + 1, l, mid, ql, qr) + query(2 * node + 2, mid + 1, r, ql, qr);
    }
}
```

For **min/max**: replace `+` with `Math.min`/`Math.max` and the "no overlap" value `0` with `+∞`/`-∞`.
**Range updates** (add `x` to every element in `[l, r]`) need **lazy propagation**: rare in interviews, good to know it exists.

## Fenwick tree (BIT)

Shorter to write, only for **prefix**-style queries (sums, counts). 1-indexed. Each index `i` stores the sum of a block
of length `i & -i` (the lowest set bit of `i`) ending at `i`.

```java
class Fenwick {
    private final int[] bit;

    Fenwick(int n) { bit = new int[n + 1]; }

    void add(int i, int delta) {            // i is 1-based
        for (; i < bit.length; i += i & -i) bit[i] += delta;
    }

    int prefixSum(int i) {                  // sum of [1..i]
        int s = 0;
        for (; i > 0; i -= i & -i) s += bit[i];
        return s;
    }

    int rangeSum(int l, int r) { return prefixSum(r) - prefixSum(l - 1); }
}
```

To **set** `nums[i] = val` instead of adding, add `val - current[i]` and keep a copy of the current values.

## Classic use: counting inversions / "smaller numbers after self"

Go from **right to left**. For each value, ask the Fenwick tree "how many values smaller than me have I seen?"
(`prefixSum(rank - 1)`), then add 1 at its rank.

Values can be negative or huge, so **coordinate-compress** first: sort the distinct values and map each value to its
rank `1..k`.

```java
int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();
// rank of x = Arrays.binarySearch(sorted, x) + 1
```

The same trick solves: Count of Smaller Numbers After Self, Reverse Pairs, Count of Range Sum (with prefix sums),
and "how many elements before me are smaller/greater" in general. Merge sort with counting is the alternative.
