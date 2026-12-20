// Last updated: 12/20/2026, 1:12:01 PM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        long windowSum = 0;
4        long maxSum = 0;
5        Map<Integer,Integer> m = new HashMap<>();
6        for(int i = 0 ; i < k ; i++){
7            windowSum += nums[i];
8            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
9        }
10        if(m.size() == k)
11            maxSum = windowSum;
12        for(int i = k ; i < nums.length ; i++){
13            windowSum += nums[i];
14            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
15            windowSum -= nums[i-k];
16            m.put(nums[i-k] , m.get(nums[i-k]) - 1);
17
18            if(m.get(nums[i-k]) == 0)
19                m.remove(nums[i-k]);
20            if(m.size() == k)
21                maxSum = Math.max(maxSum , windowSum);    
22        }    
23        return maxSum;
24    }
25}