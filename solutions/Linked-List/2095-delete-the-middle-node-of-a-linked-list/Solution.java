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
    public ListNode deleteMiddle(ListNode head) {

        if (head == null || head.next == null) {
            return null;
        }

        int length = 0;
        ListNode currentNode = head;
        while (currentNode != null) {
            length++;
            currentNode = currentNode.next;
        }
        int middleIndex = length / 2;
        ListNode previousNode = null;
        ListNode middleNode = head;
        
        for (int i = 0; i < middleIndex; i++) {
            previousNode = middleNode;
            middleNode = middleNode.next;
        }
        previousNode.next = middleNode.next;

        return head;
    }
}


// class Solution {
//     public ListNode deleteMiddle(ListNode head) {
//         if (head == null || head.next == null) {
//             return null;
//         }
//         ListNode slow = head; // slow take 1 step
//         ListNode fast = head; //fast take 2 step
//         ListNode prev = null;

//         while (fast != null && fast.next != null) {
//             prev = slow;
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         prev.next = slow.next;
//         return head;
//     }
// }