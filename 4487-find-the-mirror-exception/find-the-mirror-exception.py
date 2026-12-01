class Solution:
    def findMirrorException(self, nums: list[int]) -> int:
        num1=set(nums)
        for num in num1:
            rev=0
            temp=num
            while(temp>0):
                rev=rev*10+temp%10
                temp=temp//10
            
            if rev not  in num1:
                return num
        return -1
        