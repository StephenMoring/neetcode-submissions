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
    public ListNode reverseList(ListNode head) {
        ListNode copy = head;
        ListNode prev = null;
        while (copy != null) {
            ListNode next = copy.next;
            copy.next = prev;
            prev = copy;
            copy = next;
            
        }
        return prev;
    }
}
