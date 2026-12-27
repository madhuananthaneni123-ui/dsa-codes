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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->{
            return a.val-b.val;
            });
        for(ListNode i:lists) {
            ListNode temp=i;
            while(temp!=null) {
                pq.offer(temp);
                temp=temp.next;
            }
        }
        ListNode du=new ListNode(-1);
        ListNode temp=du;
        while(!pq.isEmpty()) {
            temp.next=pq.poll();
            temp=temp.next;
        }
        temp.next=null;
        return du.next;
    }
}
