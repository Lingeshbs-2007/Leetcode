// Last updated: 12/22/2026, 9:03:58 AM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum = 0;
4        int max = nums[0];
5        for(int i = 0 ; i < nums.length ; i++){
6             sum += nums[i];
7             max = Math.max(sum,max);
8             if(sum < 0)
9                sum = 0;
10        }
11        return max;
12    }
13}