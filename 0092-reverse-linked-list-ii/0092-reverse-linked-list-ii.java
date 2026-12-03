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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp = new ListNode(0,head);  //adding dummy node before head node
        ListNode prev = temp;
        for(int i=1; i<left; i++){     //move prev node just before left position
            prev=prev.next;
        }
        ListNode curr = prev.next;        //first node of segment to reverse
        for(int i=0; i<right-left; i++){  //repeating from left to right position
            ListNode ahead = curr.next;
            curr.next = ahead.next;
            ahead.next = prev.next;
            prev.next = ahead;
        }
        return temp.next;
    }
}