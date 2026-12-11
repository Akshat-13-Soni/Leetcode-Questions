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
    public int[] nextLargerNodes(ListNode head) {
        int len=0;
        ListNode curr = head;
        while(curr!=null){
            len++;
            curr=curr.next;
        }
        int[] values = new int[len];
        curr=head;
        for(int i=0; i<len; i++){
            values[i]=curr.val;
            curr=curr.next;
        }
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[len];
        for(int i=0; i<len; i++){
            while(!st.isEmpty() && values[i]>values[st.peek()]){
                ans[st.pop()]=values[i];
            }
            st.push(i);
        }
        return ans;
    }
}