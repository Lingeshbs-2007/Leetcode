# Last updated: 12/23/2026, 2:51:05 PM
1import heapq
2
3class Solution:
4    def findKthLargest(self, nums: List[int], k: int) -> int:
5        return heapq.nlargest(k, nums)[-1]