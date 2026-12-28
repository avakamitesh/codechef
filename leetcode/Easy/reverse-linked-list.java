// Problem: Reverse Linked List
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/reverse-linked-list/
// Solved on: 2026-12-28T17:27:45.516Z

class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;  
            curr.next = prev;           
            prev = curr;                
            curr = next;                
        }

        return prev;
    }
}