// Last updated: 12/11/2026, 1:53:33 PM
1class Solution {
2    public int maxArea(int[] height) {
3        int n = height.length;
4        int left = 0 , right = n-1;
5        int maxArea = 0;
6        while(left <= right){
7            int w = right - left;
8            int h = Math.min(height[left],height[right]);
9            int area = w*h;
10            maxArea = Math.max(area,maxArea);
11            if(height[left] <= height[right])
12                left++;
13            else
14                right--;    
15        }
16        return maxArea;
17    }
18}