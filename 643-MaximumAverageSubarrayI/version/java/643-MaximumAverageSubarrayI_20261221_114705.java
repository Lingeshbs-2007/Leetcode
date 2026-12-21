// Last updated: 12/21/2026, 11:47:05 AM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        int sum = 0;
4        double avg = 0;
5        int left = 0;
6        for(int i = 0 ; i < k ; i++){
7            sum += nums[i];
8            avg = (double)sum / k;
9        }
10        double maxAvg = avg;
11        for(int i = k ; i < nums.length ; i++){
12            sum += nums[i];
13            sum -= nums[left];
14            left++;
15            avg = (double)sum / k;
16            maxAvg = Math.max(maxAvg,avg);
17        }
18        return maxAvg;
19    }
20}