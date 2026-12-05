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
    public ListNode sortList(ListNode head) {
        int len = 0;
        ListNode curr = head;
        while(curr!=null){
            len++;
            curr=curr.next;
        }
        int[] nums = new int[len];
        curr=head;
        for(int i=0; i<len; i++){
            nums[i]=curr.val;
            curr=curr.next;
        }
        Arrays.sort(nums);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for(int i=0; i<len; i++){
            tail.next = new ListNode(nums[i]);
            tail=tail.next;
        }
        return dummy.next;
    }
}