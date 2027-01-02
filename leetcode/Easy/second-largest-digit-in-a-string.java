// Problem: Second Largest Digit in a String
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/second-largest-digit-in-a-string/
// Solved on: 2027-01-02T08:33:46.652Z

class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c)) {
                continue;
            }

            int digit = c - '0';
            if (digit > first) {
                second = first;
                first = digit;
            } else if (digit > second && digit < first) {
                second = digit;
            }
        }

        return second;
    }
}