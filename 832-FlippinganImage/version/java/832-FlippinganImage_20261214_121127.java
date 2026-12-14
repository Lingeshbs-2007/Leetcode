// Last updated: 12/14/2026, 12:11:27 PM
1class Solution {
2    public int[][] flipAndInvertImage(int[][] image) {
3         for(int i = 0 ; i < image.length ; i++){
4             int left = 0;
5             int right = image[i].length-1;
6             while(left <= right){
7                int temp = image[i][left];
8                image[i][left] = image[i][right];
9                image[i][right] = temp;
10                if(image[i][left] == 0){
11                    image[i][left] = 1;
12                }
13                else{
14                    image[i][left] = 0;
15                }
16                if(left != right){
17                    if(image[i][right] == 0)
18                       image[i][right] = 1;
19                    else
20                       image[i][right] = 0;            
21                }    
22                left++;
23                right--;
24             }
25         }
26         return image;
27    }
28}