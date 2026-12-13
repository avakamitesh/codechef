// Problem: Remove All Adjacent Duplicates In String
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
// Solved on: 2026-12-13T16:29:49.140Z

class Solution {
    public String removeDuplicates(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c: s.toCharArray()){
            int length =stack.length();
            if(length>0&& stack.charAt(length -1)==c){
                    stack.deleteCharAt(length - 1);
            }
            else{
                stack.append(c);

            }
    }
    return stack.toString();
}
}