// Last updated: 12/11/2026, 9:44:11 AM
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int n = nums.length;
4        int left = 0;
5        for(int right = 0 ; right < n ; right++){
6            if( nums[right] != 0){
7                int temp = nums[right];
8                nums[right] = nums[left];
9                nums[left] = temp;
10                left++;
11            }
12        }
13    }
14}