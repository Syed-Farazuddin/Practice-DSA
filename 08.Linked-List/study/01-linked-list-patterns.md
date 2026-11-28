# Linked List Patterns

```java
class ListNode { int val; ListNode next; }
```

| Operation | Singly linked list | Array |
|---|---|---|
| Access index i | O(n) | O(1) |
| Insert/delete at a known node | O(1) | O(n) |
| Insert at head | O(1) | O(n) |

**Always draw it.** Boxes and arrows on paper before you touch a pointer. Most bugs are losing a `next` reference.

## Tool 1 · Dummy head

A fake node before the head means you never special-case "the head changes":

```java
ListNode dummy = new ListNode(0);
dummy.next = head;
ListNode prev = dummy;
// ... remove / insert using prev ...
return dummy.next;
```

Use it for: merging, removing nodes, partitioning, adding numbers.

## Tool 2 · Slow and fast pointers

| Goal | How |
|---|---|
| Middle node | `slow` moves 1, `fast` moves 2; when `fast` reaches the end, `slow` is in the middle |
| Has a cycle? | If `fast` ever meets `slow`, there's a cycle (Floyd's tortoise and hare) |
| Where the cycle starts | After they meet, move one pointer to `head`; step both by 1; they meet at the cycle start |
| Nth from the end | Move `fast` n steps ahead, then move both until `fast` hits the end |

```java
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) {                       // cycle found
        ListNode p = head;
        while (p != slow) { p = p.next; slow = slow.next; }
        return p;                             // cycle start
    }
}
return null;
```

**Why the cycle-start trick works:** if the distance from head to the cycle start is `a`, and they meet `b` steps into
the cycle (cycle length `c`), then `2(a + b) = a + b + kc`, so `a = kc - b`: walking `a` steps from head and from the
meeting point lands both on the cycle start.

## Tool 3 · Reversal

```java
ListNode reverse(ListNode head) {
    ListNode prev = null, cur = head;
    while (cur != null) {
        ListNode next = cur.next;   // 1. save
        cur.next = prev;            // 2. reverse the arrow
        prev = cur;                 // 3. move prev
        cur = next;                 // 4. move cur
    }
    return prev;
}
```

Recursive: `ListNode rest = reverse(head.next); head.next.next = head; head.next = null; return rest;`

**Reverse Nodes in k-Group:** check that k nodes remain; reverse those k; connect the previous group's tail to the
new group head; the old group head becomes the new tail; repeat.

## Tool 4 · Merge two sorted lists

```java
ListNode merge(ListNode a, ListNode b) {
    ListNode dummy = new ListNode(0), tail = dummy;
    while (a != null && b != null) {
        if (a.val <= b.val) { tail.next = a; a = a.next; }
        else { tail.next = b; b = b.next; }
        tail = tail.next;
    }
    tail.next = a != null ? a : b;
    return dummy.next;
}
```

**Sort List** = merge sort: split at the middle (slow/fast; cut `slow.next`), sort both halves, merge. O(n log n).

## Combining the tools

**Reorder List** `L0 → Ln → L1 → Ln-1 ...`: find the middle (tool 2), reverse the second half (tool 3), then weave the
two halves together.

**Palindrome Linked List:** the same: middle, reverse the second half, compare.

## Deep copy with random pointers

Option A: `HashMap<old, new>`: first pass creates the copies, second pass wires `next` and `random`.
Option B, O(1) extra space: insert each copy right after its original (`A → A' → B → B'`), set
`copy.random = orig.random.next`, then split the two lists apart.

## LRU Cache (the most asked design question)

`get` and `put` in O(1) need two structures:
- `HashMap<key, Node>` to find a node instantly,
- a **doubly linked list** ordered by recency (most recent next to the head), to move/remove a node in O(1).

```java
class LRUCache {
    class Node { int key, val; Node prev, next; Node(int k, int v) { key = k; val = v; } }
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0), tail = new Node(0, 0);   // sentinels
    private final int capacity;

    LRUCache(int capacity) { this.capacity = capacity; head.next = tail; tail.prev = head; }

    int get(int key) {
        Node n = map.get(key);
        if (n == null) return -1;
        remove(n); addFront(n);
        return n.val;
    }

    void put(int key, int value) {
        if (map.containsKey(key)) remove(map.get(key));
        else if (map.size() == capacity) map.remove(evictLast().key);
        Node n = new Node(key, value);
        map.put(key, n);
        addFront(n);
    }

    private void remove(Node n) { n.prev.next = n.next; n.next.prev = n.prev; }
    private void addFront(Node n) { n.next = head.next; n.prev = head; head.next.prev = n; head.next = n; }
    private Node evictLast() { Node n = tail.prev; remove(n); return n; }
}
```

(Note `put` on an existing key removes the old node from the list and the new node replaces it in the map.)

**LFU Cache:** `Map<key, node>`, `Map<freq, doubly linked list>`, and `minFreq`. On access, move the node from its
frequency list to `freq + 1`; evict from the `minFreq` list's tail.
