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
    public int pairSum(ListNode head) {
        int len=0;
        ListNode curr = head;
        while(curr!=null){
            len++;
            curr=curr.next;
        }
        int[] arr = new int[len];
        curr=head;
        for(int i=0; i<len; i++){
            arr[i] = curr.val;
            curr = curr.next;
        }
        int n = arr.length;
        int i = 0;
        int j = n-1;
        int k = (n/2)-1;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        while(i<=k && j>=k){
            sum = arr[i]+arr[j];
            maxSum = Math.max(maxSum, sum);
            i++;
            j--;
        }
        return maxSum;
    }
}