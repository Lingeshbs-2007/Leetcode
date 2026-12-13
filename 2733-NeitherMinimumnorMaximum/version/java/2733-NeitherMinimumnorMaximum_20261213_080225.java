// Last updated: 12/13/2026, 8:02:25 AM
1class Solution {
2    public int findNonMinOrMax(int[] nums) {
3        Arrays.sort(nums);
4        if(nums.length < 3)
5            return -1;
6        return nums[1];    
7    }
8}