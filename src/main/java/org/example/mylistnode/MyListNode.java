package org.example.mylistnode;

import org.example.pojo.ListNode;
import org.example.utils.MyListNodeUtils;

import java.util.ArrayList;
import java.util.List;

public class MyListNode {

    /**
     * 删除倒数第N个节点
     */
    public ListNode removeNthFromEnd1 (ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        if (dummy.next == null || n <= 0) {
            return dummy.next;
        }

        // 判断节点的数量 采用两个指针，一个先走N步，另外一个开始走
        ListNode quick = dummy;
        ListNode slow = dummy;

        // 先走N+1步
        int step = n+1;
        while (step>0 && quick != null) {
            quick = quick.next;
            step--;
        }

        // 链表数量小于N个 或者正好是要删除头结点
        if(step>0) {
            return dummy.next;
        }

        while (quick != null) {
            quick = quick.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;

        return dummy.next;
    }

    public ListNode removeNthFromEnd2 (ListNode head, int n) {
        // 特殊情况处理 换头操作和换尾操作
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        if (dummy.next == null || n <= 0) {
            return dummy.next;
        }

        int len = 0;
        ListNode cur = dummy.next;
        while (cur != null) {
            cur = cur.next;
            len++;
        }

        if(len < n) {
            return dummy.next;
        } else if(len == n) {
            dummy.next = dummy.next.next;
            return dummy.next;
        }

        // 正数第 len-n+1个节点
        int count = len-n;
        cur = dummy.next;
        ListNode pre = dummy;
        while (cur != null && count > 0) {
            cur = cur.next;
            count--;
        }
        pre.next = pre.next.next;

        return dummy.next;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2};
        ListNode head = MyListNodeUtils.createListNode(arr);
        ListNode result = new MyListNode().removeNthFromEnd(head, 1);
        MyListNodeUtils.printListNode(result);

        arr = new int[]{1, 2};
        head = MyListNodeUtils.createListNode(arr);
        result = new MyListNode().removeNthFromEnd(head, 2);
        MyListNodeUtils.printListNode(result);
    }

    /**
     * 链表中环的入环节点 是否有环，快慢指针碰到了，然后快指针从头开始遍历，每次走一步，慢指针继续往下走，相交的地方就是入环节点
     */
    public ListNode EntryNodeOfLoop(ListNode pHead) {
        if(pHead==null || pHead.next==null) {
            return null;
        }

        ListNode quick = pHead;
        ListNode slow = pHead;
        while (quick != null && quick.next != null) {
            quick = quick.next.next;
            slow = slow.next;
            if(quick == slow) {
                break;
            }
        }

        // 无环出来执行
        if (quick == null || quick.next == null) {
            return null;
        }

        quick = pHead;
        while (quick.next != null) {
            if (quick == slow) {
                return quick;
            }
            quick = quick.next;
            slow = slow.next;
        }

        return null;
    }

    /**
     * 合并K个已排序的链表
     */
    public ListNode mergeKLists (ArrayList<ListNode> lists) {
        // 此处需要做边界判断
        if (lists == null || lists.size() == 0) {
            return null;
        }
        // 拆分成两半执行 注意数组越界
        ListNode result = mergeKLists(lists, 0, lists.size()-1);
        return result;
    }

    public ListNode mergeKLists (ArrayList<ListNode> lists, int start, int end) {
        if (start == end) {
            return lists.get(start);
        }
        int mid = (start + end) / 2;
        ListNode left = mergeKLists(lists, start, mid);
        ListNode right = mergeKLists(lists, mid + 1, end);
        return merge(left, right);
    }

    public ListNode merge(ListNode left, ListNode right) {
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (left != null && right != null) {
            if (left.val < right.val) {
                cur.next = left;
                left = left.next;
            } else {
                cur.next = right;
                right = right.next;
            }
            cur = cur.next;
        }

        while (left != null) {
            cur.next = left;
            cur = cur.next;
            left = left.next;
        }

        while (right != null) {
            cur.next = right;
            cur = cur.next;
            right = right.next;
        }

        return dummy.next;
    }

    /**
     * 删除倒数第n个节点
     * 需要处理 节点有没有n个 n是倒数第1个 n是头结点 其他情况
     */
    public ListNode removeNthFromEnd (ListNode head, int n) {
        if (head == null || n <= 0) {
            return head;
        }
        // 需要获取倒数第N+1个节点 可以借助虚拟头节点来实现
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode pre = dummy;

        int count = n;

        // 最后一个

        // 头一个

        // 中间情况




    }

}
