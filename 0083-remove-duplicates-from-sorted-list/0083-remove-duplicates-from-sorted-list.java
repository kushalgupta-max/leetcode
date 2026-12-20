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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode temp=head;
        ListNode tail=new ListNode(100);
        ListNode v=tail;
        HashSet<Integer>set=new HashSet<>();
        while(temp!=null)
        {
            if(!set.contains(temp.val))
            {
                ListNode hell=new ListNode(temp.val);
                v.next=hell;
                v=v.next;
            }
            set.add(temp.val);
            temp=temp.next;
        }
        return tail.next;
    }
}