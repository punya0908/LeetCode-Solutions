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
    ListNode merge(ListNode List1, ListNode List2){
        ListNode head = new ListNode(0);
        ListNode h = head;
        while(List1 != null && List2 != null){
            if(List1.val > List2.val){
                h.next = List2;
                List2 = List2.next;
            } else {
                h.next = List1;
                List1 = List1.next;
            }
            h = h.next;
        }
        h.next = (List1==null)? List2 : List1;
        return head.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        // ListNode head = new ListNode(0);
        ListNode h = null;
        if(lists.length > 0){
            h = lists[0];
        }
        for(int i = 1; i < lists.length; i++){
            // ListNode List1 = lists[i-1];
            ListNode List2 = lists[i];
            h = merge(h , List2);
        }
        return h;
    }
}