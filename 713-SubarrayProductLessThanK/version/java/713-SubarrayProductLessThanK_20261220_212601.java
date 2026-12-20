// Last updated: 12/20/2026, 9:26:01 PM
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        if( k <= 1)
4            return 0;
5        int left = 0;
6        int count = 0;
7        int prod = 1;
8        for(int right = 0 ; right < nums.length ; right++){
9            prod *= nums[right];
10            while(prod >= k){
11                prod /= nums[left];
12                left++;
13            }
14            count += right-left+1;
15        }    
16        return count;
17    }
18}