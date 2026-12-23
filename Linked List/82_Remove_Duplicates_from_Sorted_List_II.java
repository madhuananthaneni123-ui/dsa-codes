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
        if(head==null || head.next==null) return head;
        ListNode du=new ListNode(-1);
        ListNode prev=du;
        du.next=head;
        ListNode cur=head;
        while(cur!=null) {
            if(cur.next!=null && cur.next.val==cur.val){
                int d=cur.val;
                while(cur!=null && cur.val==d) cur=cur.next;
                prev.next=cur;
            }
            else{
                prev=prev.next;
                cur=cur.next;
            }
        }
        return du.next;
    }
}
