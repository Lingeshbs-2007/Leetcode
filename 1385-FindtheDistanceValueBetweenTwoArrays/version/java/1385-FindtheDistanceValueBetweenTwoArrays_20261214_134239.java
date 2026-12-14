// Last updated: 12/14/2026, 1:42:39 PM
1class Solution {
2    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
3        int left = 0;
4        int right = 0;
5        int count = 0;
6        while( left < arr1.length){
7            right = 0;
8            int t  = 0;
9            while(right < arr2.length){
10                int diff = arr1[left] - arr2[right];
11                if(Math.abs(diff) > d && t < arr2.length){
12                    t++;
13                }
14            right++;
15            }
16            if( t == arr2.length)
17                count++;
18            left++;  
19        }  
20        return count;
21    }
22}