// Last updated: 12/24/2026, 10:13:48 AM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode deleteDuplicates(ListNode head) {
13
14        ListNode temp=head;
15        if(temp==null){
16            return head;
17        }
18        while(temp.next!=null){
19            if(temp.val==temp.next.val){
20                temp.next=temp.next.next;
21
22            }
23            else{
24                temp=temp.next;
25            }
26        }
27        
28        return head;
29    }
30}