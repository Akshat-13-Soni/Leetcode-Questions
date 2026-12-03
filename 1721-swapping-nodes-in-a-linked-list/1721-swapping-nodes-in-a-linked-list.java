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
    public ListNode swapNodes(ListNode head, int k) {
        //firstly calculating size of list
        int len = 0;
        ListNode curr = head;
        while(curr!=null){
            len++;
            curr=curr.next;
        }

        //convert list to array for swapping
        int[] nums = new int[len];
        curr=head;
        for(int i=0; i<len; i++){
            nums[i]=curr.val;
            curr=curr.next;
        }

        //Swapping nodes
        int m = k-1;
        int n = len-k;
        int temp = nums[m];
        nums[m]=nums[n];
        nums[n]=temp;

        //Converting swapped array back to list
        ListNode start = new ListNode(0);          //placeholder node for the list
        ListNode end = start;                      //end points to the last node of the list
        for(int i=0; i<len; i++){
            end.next = new ListNode(nums[i]);     //stores the new value as a next node
            end=end.next;                         //move end pointer forward for further addition of nodes
        }
        return start.next;
    }
}