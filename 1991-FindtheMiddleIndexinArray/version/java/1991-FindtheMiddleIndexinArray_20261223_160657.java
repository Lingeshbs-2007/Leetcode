// Last updated: 12/23/2026, 4:06:57 PM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int totalSum = 0;
4        for(int num : nums){
5            totalSum += num;
6        }
7        int leftSum = 0;
8        for(int i = 0 ; i < nums.length ; i++){
9            int rightSum = totalSum - leftSum - nums[i];
10            if(leftSum == rightSum){
11                return i;
12            }
13            leftSum += nums[i];
14        }
15        return -1;
16    }
17}