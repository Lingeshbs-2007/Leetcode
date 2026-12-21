// Last updated: 12/21/2026, 11:09:32 AM
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int left = 0;
4        int minAns = Integer.MAX_VALUE;
5        int sum = 0;
6        for(int right = 0 ; right < nums.length ; right++){
7            sum += nums[right];
8            while( sum >= target){
9                  minAns = Math.min(minAns,right-left+1);
10                  sum -= nums[left];
11                  left++;
12            }
13        }
14        // if(minAns == Integer.MAX_VALUE){
15        //     return 0;
16        // }
17        // return minAns;
18        return minAns == Integer.MAX_VALUE ? 0 : minAns;
19    }
20}