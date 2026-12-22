// Last updated: 12/22/2026, 10:10:37 AM
1class Solution {
2    public int numberOfSubarrays(int[] nums, int k) {
3       return atMost(nums,k) - atMost(nums,k-1);
4    }
5    public int atMost(int[] nums, int k){
6        int left = 0;
7        int count = 0;
8        int oddCount = 0;
9        for(int right = 0 ; right < nums.length ; right++){
10              if(nums[right] % 2 != 0){
11                  oddCount++;
12              }
13              while(oddCount > k){
14                  if(nums[left] % 2 != 0){
15                       oddCount--;
16                  }
17                  left++;
18              }
19              count += right-left+1;
20        }
21        return count;
22    }
23}