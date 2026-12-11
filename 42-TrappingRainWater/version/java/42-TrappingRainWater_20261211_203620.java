// Last updated: 12/11/2026, 8:36:20 PM
1class Solution {
2    public int trap(int[] height) {
3        int left = 0 , right = height.length-1;
4        int leftMax = height[left] , rightMax = height[right];
5        int water = 0;
6        while(left < right){
7            if( leftMax < rightMax){
8                left++;
9                leftMax = Math.max(leftMax , height[left]);
10                water += leftMax - height[left];
11            }
12            else{
13                right--;
14                rightMax = Math.max(rightMax ,  height[right]);
15                water += rightMax - height[right];
16            }
17        }
18        return water;
19    }
20}