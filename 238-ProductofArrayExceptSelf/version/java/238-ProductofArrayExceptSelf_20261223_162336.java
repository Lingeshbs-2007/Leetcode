// Last updated: 12/23/2026, 4:23:36 PM
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int answer[] = new int[nums.length];
4        int prefix[] = new int[nums.length];
5        int suffix[] = new int[nums.length];
6        int i;
7        prefix[0] = 1;
8        for( i = 1 ; i < nums.length ; i++){
9                prefix[i] = prefix[i-1] * nums[i-1];
10        }
11        suffix[nums.length-1] = 1;
12        for( i = nums.length - 2 ; i >= 0 ; i--){
13              suffix[i] = suffix[i+1] * nums[i+1];
14        }
15        for( i  = 0 ; i < nums.length ; i++){
16            answer[i] = prefix[i] * suffix[i];
17        }
18         return answer;
19    }
20}