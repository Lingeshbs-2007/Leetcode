// Last updated: 12/18/2026, 11:33:33 AM
1class Solution {
2    public int[] diStringMatch(String s) {
3        int result[] = new int[s.length()+1];
4        int left = 0;
5        int right = s.length();
6        int i = 0;
7        while( left < right){
8            if(s.charAt(i) == 'I'){
9                result[i] = left;
10                left++;
11            }
12            else{
13                result[i] = right;
14                right--;
15            }
16            i++;
17        }
18        result[i] = left;
19        return result; 
20    }
21}