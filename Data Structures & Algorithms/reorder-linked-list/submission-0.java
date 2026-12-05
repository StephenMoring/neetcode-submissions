/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
       // 0, n-1, 1, n-2, 2, n-3
       // so it seems like I need to know n-1 before beginning
       // I need a pointer at the beginning and a pointer at the end
       // need to split the list into two halves
       ListNode slow = head, fast = head.next;

        // find second half
       while(fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
       }

        // reverse second half
       ListNode second = slow.next;
        slow.next = null;
        ListNode prev = null;
        while(second != null) {
            ListNode temp = second.next;
            second.next = prev;
            prev = second;
            second = temp;
        }

        ListNode first = head;
        second = prev;

        while(second != null) {
            ListNode tmp1 = first.next, tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }
}
