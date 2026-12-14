// Last updated: 12/14/2026, 9:16:45 AM
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3         int i;
4         for( i = 0 ; i < nums.length ; i++){
5              nums[i] *= nums[i];
6         }
7         Arrays.sort(nums);
8         return nums;
9    }
10}