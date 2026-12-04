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
    public boolean hasCycle(ListNode head) {
        boolean ret = false;
        Set<ListNode> set = new HashSet<>();
        while(head != null) {
            System.out.println(head.val);
            if (!set.add(head)) return true;
            head = head.next;
        }

        return ret;
    }
}
