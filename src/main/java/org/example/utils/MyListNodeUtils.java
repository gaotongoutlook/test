package org.example.utils;

import org.example.pojo.ListNode;

public class MyListNodeUtils {

    public static ListNode createListNode(int[] arr) {
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        for (int i = 0; i < arr.length; i++) {
            ListNode node = new ListNode(arr[i]);
            cur.next = node;
            cur = cur.next;
        }
        return dummy.next;
    }

    public static void printListNode(ListNode head) {
        System.out.println();
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.print("]");
        System.out.println();
    }

}
