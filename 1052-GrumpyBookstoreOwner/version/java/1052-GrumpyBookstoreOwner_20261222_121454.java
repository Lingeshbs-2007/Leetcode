// Last updated: 12/22/2026, 12:14:54 PM
1class Solution {
2    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
3        int max = 0;
4        int maxSum = 0;
5        for(int i = 0 ; i < customers.length ; i++){
6            if(grumpy[i] == 0){
7                max += customers[i];
8            }
9        }
10        int windowSum = 0;
11        for(int i = 0 ; i < minutes ; i++){
12            if(grumpy[i] == 1){
13                windowSum += customers[i];
14            }
15        }
16        maxSum = windowSum;
17        for(int i = minutes ; i < customers.length ; i++){
18             if(grumpy[i] == 1){
19                 windowSum += customers[i];
20             }
21             if(grumpy[i-minutes] == 1){
22                windowSum -= customers[i-minutes];
23             }
24             maxSum = Math.max(maxSum,windowSum);
25        }
26        return maxSum+max;
27    }
28}