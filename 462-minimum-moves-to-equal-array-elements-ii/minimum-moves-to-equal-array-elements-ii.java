class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        int count=0;
        while(left<right){
            count+=Math.abs(nums[left]-nums[right]);
            left++;
            right--;

        }
        return count;
        
    }
}