// Problem: First Matching Character From Both Ends
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/first-matching-character-from-both-ends/
// Solved on: 2026-12-04T17:40:02.828Z

class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }
            left++;
            right--;
        }

        return -1;
    }
}