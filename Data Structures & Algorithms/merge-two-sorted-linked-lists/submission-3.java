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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
       // merge two sorted lists, lengths can differ
       ListNode list1Curr = list1;
       ListNode list2Curr = list2;
       ListNode ret = new ListNode(); 
       ListNode temp = ret;

       while (list1Curr != null || list2Curr != null){
        if (list1Curr == null) {
             ret.next = list2Curr;   
             break;
            // list2Curr = list2Curr.next;
        } else if (list2Curr == null) {
             ret.next = list1Curr;
             break;
            // list1Curr = list1Curr.next;
        } else if (list1Curr != null && list1Curr.val <= list2Curr.val) {
            System.out.println("comparing values " + list1Curr.val + " <= " + list2Curr.val);
            ret.next = list1Curr;
            list1Curr = list1Curr.next;
        } else {
            ret.next = list2Curr;
            list2Curr = list2Curr.next;
        };
        ret = ret.next;
       }
       return temp.next;
    }
}