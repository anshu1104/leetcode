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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // dummy node (start)
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        // jab tak dono list empty nahi hoti
        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                curr.next = list1;     // list1 ka node jodo
                list1 = list1.next;   // list1 aage badhao
            } else {
                curr.next = list2;     // list2 ka node jodo
                list2 = list2.next;   // list2 aage badhao
            }

            curr = curr.next;          // result pointer aage
        }

        // jo list bachi ho, seedha jod do
        if (list1 != null) {
            curr.next = list1;
        } else {
            curr.next = list2;
        }

        return dummy.next; // merged list ka head
    }
}
