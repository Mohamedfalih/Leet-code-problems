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
    public int getDecimalValue(ListNode head) {
        
        ListNode curr = head;
        ListNode prev = null;
        ListNode prePrev = null;

        while(curr != null){
            prev = curr;
            curr = curr.next;
            prev.next = prePrev;
            prePrev = prev;
        }

        ListNode i = prePrev;
        int ans = 0;
        int pow = 0;

        while(i != null){
            ans += (i.val * Math.pow(2 , pow));
            pow++;
            i = i.next;
        }
        return ans;
    }
}