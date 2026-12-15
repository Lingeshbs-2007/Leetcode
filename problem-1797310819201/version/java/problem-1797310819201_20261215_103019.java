// Last updated: 12/15/2026, 10:30:19 AM
1class Solution {
2    public int trailingZeroes(int n) {
3        // if( n == 1 || n == 0)
4        //     return 0;
5        // long fact = 1;    
6        // for(int i = n ; i >= 1 ; i--){
7        //      fact *= i;
8        // }    
9        // int c = 0;
10        // while( fact != 0){
11        //     long d = fact % 10;
12        //     if( d == 0)
13        //        c++;
14        //     else
15        //        break;   
16        //     fact = fact / 10;   
17        // }
18        // return c;
19        int c = 0 ;
20        while( n > 0){
21            n = n / 5;
22            c += n;
23        }
24        return c;
25    }
26}