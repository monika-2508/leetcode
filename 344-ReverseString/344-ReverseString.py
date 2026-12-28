# Last updated: 12/28/2026, 3:59:22 PM
1class Solution:
2    def reverseString(self, s: list[str]) -> None:
3        """
4        Do not return anything, modify s in-place instead.
5        """
6        left, right = 0, len(s) - 1
7        while left < right:
8            s[left], s[right] = s[right], s[left]
9            left += 1
10            right -= 1