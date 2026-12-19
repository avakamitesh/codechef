// Problem: Check If String Is a Prefix of Array
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Solved on: 2026-12-19T06:33:50.835Z

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for (String w : words) {
            if (!s.startsWith(w, i)) {
                return false;
            }
            i += w.length();
            if (i == s.length()) {
                return true;
            }
        }
        return false;
    }
}