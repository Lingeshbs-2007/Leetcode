// Last updated: 12/23/2026, 1:56:42 PM
1class Solution {
2    public int subarraySum(int[] nums, int k) {
3        Map<Integer,Integer> m = new HashMap<>();
4        int sum = 0;
5        int count = 0;
6        m.put(0,1);
7        for(int i = 0 ; i < nums.length ; i++){
8             sum += nums[i];
9             int required = sum - k;
10             if(m.containsKey(required)){
11                  count += m.get(required);
12             }
13             m.put(sum,m.getOrDefault(sum,0)+1);
14        }
15        return count;
16    }
17}