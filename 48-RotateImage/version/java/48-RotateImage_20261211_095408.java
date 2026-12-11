// Last updated: 12/11/2026, 9:54:08 AM
1class Solution {
2    public void rotate(int[][] matrix) {
3         int i , j;
4         int n = matrix.length;
5         for( i = 0; i < n ; i++){     // transporse 
6            for(j = i ; j < n ; j++){
7                  int temp = matrix[i][j];
8                  matrix[i][j] = matrix[j][i];
9                  matrix[j][i] = temp;
10            }
11         }
12         for( i = 0 ; i < n ; i++){
13              int st = 0 , end = n -1;   // reverse 
14              while( st < end ){
15                 int temp = matrix[i][st];
16                 matrix[i][st] = matrix[i][end];
17                 matrix[i][end] = temp;
18
19                st++;
20                end--; 
21              }
22         }
23    }
24}