// Problem: First Bad Version
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/first-bad-version/
// Solved on: 2027-01-01T16:06:25.909Z



public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;      
            } else {
                left = mid + 1;   
            }
        }

        return left;
    }
}