// Last updated: 12/14/2026, 9:41:19 AM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        Map<Integer,Integer> m = new HashMap<>();
4        ArrayList<Integer> list = new ArrayList<>();
5        for(int num : nums1)
6           m.put(num,1);
7        for(int num : nums2){
8            if(m.containsKey(num)){
9                list.add(num);
10                m.remove(num);
11            }
12        }   
13        int ans[] = new int[list.size()];
14        for(int i = 0 ; i < ans.length ; i++){
15            ans[i] = list.get(i);
16        }
17        return ans;
18    }
19}