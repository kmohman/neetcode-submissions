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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode total = new ListNode(0);
        ListNode head = total;
        
        while (l1 != null || l2 != null){
        if (l1 != null){
            carry = carry + l1.val;
            l1 = l1.next;
        }
        if (l2 != null){
            carry = carry + l2.val;
            l2 = l2.next;
        }
        total.next = new ListNode(carry % 10);
        total = total.next;
        carry = carry / 10;

    }
        if(carry == 1){
            total.next = new ListNode(1);
        }

        return head.next;
    }
}
