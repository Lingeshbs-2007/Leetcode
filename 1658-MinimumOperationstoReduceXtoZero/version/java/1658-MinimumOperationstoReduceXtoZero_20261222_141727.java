// Last updated: 12/22/2026, 2:17:27 PM
1class Solution {
2    public int minOperations(int[] nums, int x) {
3        int totalSum = 0;
4        for(int i = 0 ; i < nums.length ; i++){
5            totalSum += nums[i];
6        }   
7        int target = totalSum - x;
8        if( target < 0)
9            return -1;
10        if( target == 0)
11            return nums.length;    
12        int left = 0;
13        int sum = 0;
14        int max = 0;
15        for(int right = 0 ; right < nums.length ; right++){ 
16            sum += nums[right];
17            while( sum > target){
18                sum -= nums[left];
19                left++;
20            }
21            if( sum == target){
22                 max = Math.max(max,right-left+1);
23            }
24        }
25        return max == 0 ? -1 : nums.length - max;
26    }
27}