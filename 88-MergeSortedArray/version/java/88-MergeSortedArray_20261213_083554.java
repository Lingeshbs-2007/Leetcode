// Last updated: 12/13/2026, 8:35:54 AM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int left = m-1;
4        int right = n-1;
5        int i = m+n-1;
6        while( right >= 0){
7            if(left >= 0 && nums2[right] > nums1[left]){
8                nums1[i] = nums2[right];
9                right--;
10                i--;
11            }
12            else if(left >= 0){
13                nums1[i] = nums1[left];
14                left--;
15                i--;
16            }
17            else{
18                nums1[i] = nums2[right];
19                right--;
20                i--;
21            }
22        }
23    }
24}