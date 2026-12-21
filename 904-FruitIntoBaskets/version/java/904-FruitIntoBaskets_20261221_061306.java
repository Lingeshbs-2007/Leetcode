// Last updated: 12/21/2026, 6:13:06 AM
1class Solution {
2    public int totalFruit(int[] fruits) {
3        int left = 0;
4        int maxFruits = 0;
5        Map<Integer,Integer> m = new HashMap<>();
6        for(int right = 0 ; right < fruits.length ; right++){
7            m.put(fruits[right],m.getOrDefault(fruits[right],0)+1);
8            while(m.size() > 2){
9                m.put(fruits[left],m.get(fruits[left])-1);
10                if(m.get(fruits[left]) == 0){
11                    m.remove(fruits[left]);
12                }
13                left++;
14            }
15            maxFruits = Math.max(maxFruits,right-left+1);
16        }
17        return maxFruits;
18    }
19}