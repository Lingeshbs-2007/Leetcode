// Last updated: 12/22/2026, 6:15:17 AM
1class Solution {
2    public int numOfSubarrays(int[] arr, int k, int threshold) {
3        int windowSum = 0;
4        int avg = 0;
5        int count = 0;
6        for(int i = 0 ; i < k ; i++){
7             windowSum += arr[i];
8        }
9        avg = windowSum / k;
10        if( avg >= threshold){
11            count++;
12        }
13        for(int i = k ; i < arr.length ; i++){
14            windowSum += arr[i];
15            windowSum -= arr[i-k];
16            avg = windowSum / k;
17            if( avg >= threshold){
18                count++;
19            }
20        }
21        return count;
22    }
23}