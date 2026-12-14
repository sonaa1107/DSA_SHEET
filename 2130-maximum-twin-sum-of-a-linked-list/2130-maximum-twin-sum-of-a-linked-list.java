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
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        ListNode revHead=reverse(slow.next);
        slow.next=revHead;
        int maxSum=0;
        ListNode temp=head;
        while(revHead!=null){
            int sum=temp.val+revHead.val;
            maxSum=Math.max(sum,maxSum);
            temp=temp.next;
            revHead=revHead.next;
        }
        return maxSum;

    }
    ListNode reverse(ListNode head){
        ListNode curr=head;
        ListNode temp=head;
        ListNode prev=null;
        while(curr!=null){
            temp=temp.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
}