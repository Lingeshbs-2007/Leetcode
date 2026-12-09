// Last updated: 12/9/2026, 9:07:05 PM
1import java.util.*;
2class Solution {
3    public static void sortColors(int[] nums) {
4      
5        int i,c0 =0,c1 =0,c2 =0;
6        
7        for( i =0; i < nums.length; i++){
8            
9            if( nums[i] == 0)
10                 c0 += 1;
11            else if( nums[i] == 1)
12                 c1 += 1;
13            else
14                 c2 += 1;          
15        }
16        for( i = 0; i < c0; i++)
17               nums[i] = 0;
18        for( i = c0; i < (c0+c1); i++)
19               nums[i] = 1;
20        for( i = (c0 +c1); i < nums.length ; i++) 
21               nums[i] = 2;
22        for( i = 0; i < nums.length; i++)
23              System.out.print(nums[i] + " ");                 
24            
25
26    }
27}