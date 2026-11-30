class Solution {
    public int[] sortedSquares(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        int[] result=new int[nums.length];
        int p=nums.length-1;
        int l=0;
        int r=nums.length-1;
        while(l<=r){
            if(nums[l]>nums[r]){
                result[p]=nums[l];
                l++;
            }
            else{
                result[p]=nums[r];
                r--;
            }
            p--;
        }
        return result;

    }
}