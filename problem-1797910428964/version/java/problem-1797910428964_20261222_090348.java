// Last updated: 12/22/2026, 9:03:48 AM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int left = 0;
4        int windowSum = 0;
5        int maxSum = nums[0];
6
7        for(int right = 0; right < nums.length; right++) {
8            windowSum += nums[right];
9
10            maxSum = Math.max(maxSum, windowSum);
11
12            while(windowSum < 0 && left <= right) {
13                windowSum -= nums[left];
14                left++;
15            }
16        }
17
18        return maxSum;
19    }
20}