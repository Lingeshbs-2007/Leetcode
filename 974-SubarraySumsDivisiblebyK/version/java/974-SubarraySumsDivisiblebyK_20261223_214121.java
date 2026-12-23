// Last updated: 12/23/2026, 9:41:21 PM
1class Solution {
2    public int subarraysDivByK(int[] nums, int k) {
3        Map<Integer,Integer> m = new HashMap<>();
4        int count = 0;
5        int sum = 0;
6        m.put(0,1);
7        for(int i = 0 ; i < nums.length ; i++){
8            sum += nums[i];
9            int remainder = sum % k;
10            if(remainder < 0){
11                remainder += k;
12            }
13            if(m.containsKey(remainder)){
14                count += m.get(remainder);
15            }
16            m.put(remainder,m.getOrDefault(remainder,0)+1);
17        }
18        return count;
19    }
20}