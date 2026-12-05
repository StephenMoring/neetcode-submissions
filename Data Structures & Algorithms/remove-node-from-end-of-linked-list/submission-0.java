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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        List<ListNode> list = new ArrayList<>();
        while(temp != null){
            list.add(temp);
            temp = temp.next;
        }
        System.out.println(list.size());
        int index = list.size() - n;
        ListNode tempNext = list.get(index).next;
        ListNode tempPrev = null;
        if (list.size() - n - 1 < 0) {
            tempPrev = new ListNode();
            tempPrev.next = tempNext;
            return head.next;
        } else {
            tempPrev = list.get(list.size() - n - 1) ;
        }
        tempPrev.next = tempNext;

        
        return head;
    }
}
