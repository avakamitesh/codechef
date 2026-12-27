// Problem: Traffic Signal Color
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/traffic-signal-color/
// Solved on: 2026-12-27T17:46:20.893Z

class Solution {
    public String trafficSignal(int timer) {
        if(timer==0){
           return "Green";
        }
        else if(timer==30){
            return "Orange";

        }
        else if(timer > 30 && timer <= 90){
            return "Red";
        }
        else{
            return "Invalid" ;
        }
     }
}