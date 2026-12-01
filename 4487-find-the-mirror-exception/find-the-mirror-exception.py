class Solution:
    def findMirrorException(self, nums: list[int]) -> int:
        set1=set(nums)
        for num in sorted(set1):
            if(int(str(num)[::-1]) not in set1):
                return num
        return -1
        