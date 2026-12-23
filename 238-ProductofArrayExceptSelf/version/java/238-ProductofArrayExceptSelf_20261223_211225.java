// Last updated: 12/23/2026, 9:12:25 PM
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int res[] = new int[nums.length];
4        res[0] = 1;
5        for(int i = 1 ; i < nums.length ; i++){
6            res[i] = res[i-1] * nums[i-1];
7        }
8        int rightProd = 1;
9        for(int r = nums.length-1 ; r >= 0 ; r--){
10            res[r] = rightProd * res[r];
11            rightProd *= nums[r];
12        }
13        return res;
14    }
15}