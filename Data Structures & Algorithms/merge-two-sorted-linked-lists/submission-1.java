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
        
       ListNode tempnode = new ListNode(Integer.MIN_VALUE);
       ListNode res= tempnode;
       while(list1!=null && list2!=null){
        if(list1.val<=list2.val){
            tempnode.next=list1;  
            list1=list1.next;
        }else{
            tempnode.next=list2;  
            list2=list2.next;
        }
        tempnode=tempnode.next;
       }

       if(list1==null){
        tempnode.next=list2;
       }
       if(list2==null){
        tempnode.next=list1;
       }
       return res.next;
    }
}