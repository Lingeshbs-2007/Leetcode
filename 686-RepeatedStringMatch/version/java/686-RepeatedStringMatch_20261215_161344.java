// Last updated: 12/15/2026, 4:13:44 PM
1class Solution {
2    public int repeatedStringMatch(String a, String b) {
3        String s = "";
4        for(int i = 0 ; i < b.length() / a.length() + 2; i++){
5             s += a;
6             if(s.contains(b)){
7                return i+1;
8             }
9        }
10        return -1;
11    }
12}