// Last updated: 12/14/2026, 9:28:25 AM
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3        int left = 0 , right = 0;
4        char a[] = s.toCharArray();
5        char b[] = t.toCharArray();
6        while( left < a.length && right < b.length){
7            if( a[left] == b[right]){
8                left++;
9            }
10            right++;
11        }
12        return left == a.length;
13    }
14}