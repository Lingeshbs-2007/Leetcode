// Last updated: 12/9/2026, 8:52:20 PM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> res = new ArrayList<>();
4        Arrays.sort(nums);
5        int n = nums.length;
6        for(int i = 0 ; i < n-2 ; i++){
7            if( i > 0 && nums[i] == nums[i-1])
8                continue;
9            int left = i+1;
10            int right = n-1;
11            while(left < right){
12                int sum = nums[i] + nums[left] + nums[right];
13                if( sum == 0){
14                   res.add(Arrays.asList(nums[i],nums[left],nums[right]));
15                   while(left < right && nums[left] == nums[left+1]) 
16                       left++;
17                   while(left < right && nums[right] == nums[right-1])
18                       right--;
19                   left++;
20                   right--;
21                }
22                else if( sum > 0)
23                   right--;
24                else
25                   left++;      
26            }    
27        }
28        return res;
29    }
30}