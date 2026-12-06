// Problem: Two Sum
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/two-sum/
// Solved on: 2026-12-06T15:08:25.612Z

class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i< nums.length;i++){
            for(int j = i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i, j};
                }
            }        }
            return new int[0];
}
}