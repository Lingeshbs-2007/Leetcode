// Last updated: 12/13/2026, 7:28:01 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int maxOnes = 0;
4        int ones = 0;
5        for(int i = 0 ; i < nums.length ; i++){
6            if(nums[i] == 1)
7                ones++;
8            else{
9               maxOnes = Math.max(ones,maxOnes);               
10               ones = 0;
11            }
12        }
13        maxOnes = Math.max(ones,maxOnes);
14        return maxOnes;
15    }
16}