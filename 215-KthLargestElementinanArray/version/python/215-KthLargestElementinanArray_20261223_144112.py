# Last updated: 12/23/2026, 2:41:12 PM
1class Solution:
2    def findKthLargest(self, nums: list[int], k: int) -> int:
3      nums.sort(reverse=True)  
4      return nums[k-1]