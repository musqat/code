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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if (head.next == null) return head;

        ListNode node1 = head;
        ListNode node2 = head.next;
        
        while (node2 != null){
            int gcd = GCD(node1.val, node2.val);
            ListNode tmp = new ListNode(gcd);
            
            node1.next = tmp;
            tmp.next = node2;
            
            node1 = node2;
            node2 = node2.next;
            
        }
        return head;
    }

    private int GCD(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }


}