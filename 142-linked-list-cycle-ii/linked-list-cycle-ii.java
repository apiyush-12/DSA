/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
// public class Solution {
//     public ListNode detectCycle(ListNode head) {
//         if(head == null || head.next == null) return null;
//         ListNode slow = head, fast = head;
//         while(fast != null && fast.next != null){
//             fast = fast.next.next;
//             slow = slow.next;
//             if(slow == fast){
//                 int len = findLen(slow);
//                 return getHeadNode(len, head);
//             }
//         }
//         return null;
//     }
//     private int findLen(ListNode node){
//         ListNode temp = node.next;
//         int size = 1;
//         while(temp != node){
//             temp = temp.next;
//             size++;
//         }
//         return size;
//     }
//     private ListNode getHeadNode(int len, ListNode head){
//         ListNode p1 = head, p2 = head;
//         for(int i=0; i<len; i++){
//             p2 = p2.next;
//         }
//         while(p1 != p2){
//             p1 = p1.next;
//             p2 = p2.next;
//         }
//         return p1;
//     }
// }


public class Solution{
    public ListNode detectCycle(ListNode head){
        if(head == null || head.next == null) return null;
        ListNode slow = head, fast = head, ptr = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                while(ptr != slow){
                    ptr = ptr.next;
                    slow = slow.next;
                }
                return ptr;
            }
        }
        return null;
    }
}