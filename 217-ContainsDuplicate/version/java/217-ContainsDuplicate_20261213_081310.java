// Last updated: 12/13/2026, 8:13:10 AM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        //   Arrays.sort(nums);
4        //   for( int i = 1 ; i < nums.length ; i++){
5        //      if( nums[i] == nums[i-1])
6        //          return true;
7        //   }
8        //   return false;
9        Set<Integer> set  = new HashSet<>();
10        for(int num : nums){
11            if(set.contains(num))
12               return true;
13            else
14               set.add(num);   
15        }
16        return false;
17    }
18}