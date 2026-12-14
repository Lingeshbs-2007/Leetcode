// Last updated: 12/14/2026, 9:57:54 AM
1class Solution {
2    public int[] intersect(int[] nums1, int[] nums2) {
3       ArrayList<Integer> list = new ArrayList<>();
4       Map<Integer,Integer> m = new HashMap<>();
5       for(int num : nums1){
6          m.put(num,m.getOrDefault(num,0)+1);
7       }
8       for(int num : nums2){
9          if(m.containsKey(num) && m.get(num) > 0){
10              list.add(num);
11              m.put(num , m.get(num) -1);
12          }
13       }
14       int arr[] = new int[list.size()];
15       for(int i = 0 ; i < arr.length ; i++){
16            arr[i] = list.get(i);
17       }
18       return arr;
19    }
20}