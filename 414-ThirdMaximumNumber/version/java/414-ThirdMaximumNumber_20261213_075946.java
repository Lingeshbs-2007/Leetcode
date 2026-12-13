// Last updated: 12/13/2026, 7:59:46 AM
1class Solution {
2    public int thirdMax(int[] nums) {
3        Set<Integer> s = new HashSet<>();
4        for(int num : nums){
5            if(!s.contains(num))
6               s.add(num);
7        }
8        Integer arr[] = s.toArray(new Integer[0]);
9        Arrays.sort(arr,Collections.reverseOrder());
10        if(arr.length >= 3)
11           return arr[2];
12        return arr[0];   
13    }
14}