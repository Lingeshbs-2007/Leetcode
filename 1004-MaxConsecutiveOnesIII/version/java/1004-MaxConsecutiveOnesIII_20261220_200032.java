// Last updated: 12/20/2026, 8:00:32 PM
1class Solution {
2    public int longestOnes(int[] nums, int k) {
3        int left = 0;
4        int maxCount = 0;
5        int zeroCount = 0;
6        for(int right = 0 ; right < nums.length ; right++){
7            if(nums[right] == 0){
8                zeroCount++;
9            }
10            while( zeroCount > k){
11                if( nums[left] == 0){
12                    zeroCount--;
13                }
14                left++;
15            } 
16            maxCount = Math.max( maxCount , right-left+1);
17        }
18        return maxCount;
19    }
20}