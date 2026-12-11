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
    public ListNode addTwoNumbers(ListNode list1, ListNode list2) {
        
        ListNode total = new ListNode(0);
        ListNode head = total;
        int carry = 0;

        while(list1 != null || list2 != null) {
            if (list1 != null) {
                carry = carry + list1.val;
                list1 = list1.next;
            }
            if (list2 != null) {
                carry = carry + list2.val;
                list2 = list2.next;
            }

            total.next = new ListNode (carry % 10);
            total = total.next;
            carry = carry / 10;
        }

        if (carry == 1) {
            total.next = new ListNode(1);
        }
        return head.next;
    }
}
