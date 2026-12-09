// Last updated: 12/9/2026, 11:59:30 AM
1class Solution {
2    public int[] twoSum(int[] numbers, int target) {
3        int n = numbers.length;
4        int left = 0;
5        int right = n-1;
6        while(left < right){
7            int sum = numbers[left] + numbers[right];
8            if(sum == target)
9                 return new int[]{left+1,right+1};
10            else if( sum > target)
11                  right--;
12            else
13                  left++;           
14        }
15        return new int[]{-1,-1};
16    }
17}