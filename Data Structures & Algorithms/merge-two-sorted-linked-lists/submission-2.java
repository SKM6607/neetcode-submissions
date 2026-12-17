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
        ListNode newHead;
        if(list1==null && list2==null) return null;
        if (list1 == null)
            newHead = list2;
        else if (list2 == null)
            newHead = list1;
        else {
            if (list1.val > list2.val)
                newHead = list2;
            else
                newHead = list1;
        }
        ListNode head=newHead;
        ListNode iter1 = list1;
        ListNode iter2 = list2;
        if (iter1 == newHead)
            iter1 = iter1.next;
        else if (iter2 == newHead)
            iter2 = iter2.next;
        while (iter1 != null && iter2 != null) {
            if (iter1.val > iter2.val) {
                newHead.next = iter2;
                iter2=iter2.next;
            }
            else {
                newHead.next=iter1;
                iter1=iter1.next;
            }
            newHead=newHead.next;
        }
        while(iter1!=null){
            newHead.next=iter1;
            iter1=iter1.next;
            newHead=newHead.next;
        }
        while(iter2!=null){
            newHead.next=iter2;
            iter2=iter2.next;
            newHead=newHead.next;
        }
        return head;
    }
}