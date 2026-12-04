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
    public ListNode partition(ListNode head, int x) {
        int len = 0;
        ListNode curr = head;
        while(curr!=null){
            len++;
            curr=curr.next;
        }
        int[] arr = new int[len];
        curr=head;
        for(int i=0; i<len; i++){
            arr[i]=curr.val;
            curr=curr.next;
        }
        int n = arr.length;
        int index=0;
        int[] ans = new int[len];
        for(int i=0; i<n; i++){
            if(arr[i]<x){
                ans[index++]=arr[i];
            }
        }
        for(int i=0; i<n; i++){
            if(arr[i]>=x){
                ans[index++]=arr[i];
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for(int i =0; i<ans.length; i++){
            ListNode temp = new ListNode(ans[i]);
            tail.next = temp;
            tail = temp;
        }
        return dummy.next;
    }
}