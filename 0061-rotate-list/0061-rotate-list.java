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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next == null || k==0){
            return head;
        }
        // count nodes (use t so head isn't lost)
        int n = 0;
        ListNode t = head;
        while (t != null) {
            n++;
            t = t.next;
        }

        // rotating by n = same list, so only k % n matters
        k = k % n;

        for (int i = 0; i < k; i++) {
            ListNode prev = head;
            ListNode curr = head;

            // go to the last node; prev stays one step behind
            while (curr.next != null) {
                prev = curr;                 //second last
                curr = curr.next;            //last
            }

            curr.next = head;  // last node -> old head
            head = curr;       // last node becomes new head
            prev.next = null;  // second-last becomes new tail
        }
        return head;
    }
}