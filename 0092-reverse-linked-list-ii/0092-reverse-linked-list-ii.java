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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        // move prev to the node just before `left`
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode curr = prev.next; // stays as the tail of the reversed part

        for (int i = 0; i < right - left; i++) {
            ListNode next = curr.next;   // node to move to the front
            curr.next = next.next;       // unlink it
            next.next = prev.next;       // point it at the current front
            prev.next = next;            // make it the new front
        }

        return dummy.next;
    }
}
