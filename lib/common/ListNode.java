package common;

import java.util.*;

/** LeetCode's singly linked list node, plus helpers to build and print lists. */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {}

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** of(1, 2, 3) builds 1 -> 2 -> 3. of() is the empty list (null). */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** The values as a list, e.g. [1, 2, 3]. Stops after 10,000 nodes in case the list has a cycle. */
    public static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (ListNode n = head; n != null && out.size() < 10_000; n = n.next) out.add(n.val);
        return out;
    }

    /** A list whose tail points back to the node at index pos (LeetCode's cycle format). pos = -1 means no cycle. */
    public static ListNode withCycle(int pos, int... values) {
        ListNode head = of(values);
        if (pos < 0 || head == null) return head;
        ListNode tail = head;
        while (tail.next != null) tail = tail.next;
        tail.next = nodeAt(head, pos);
        return head;
    }

    /** The node at this index (0-based). */
    public static ListNode nodeAt(ListNode head, int index) {
        ListNode n = head;
        for (int i = 0; i < index && n != null; i++) n = n.next;
        return n;
    }

    @Override
    public String toString() {
        return toList(this).toString();
    }
}
