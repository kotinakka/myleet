class Solution {
    public boolean canJump(int[] nums) {
        int fin=0;
        for(int i=0;i<nums.length;i++){
            if(i>fin) return false;
            if(i+nums[i]>fin){
                fin=i+nums[i];
            }
            if(fin>=nums.length-1)return true;;
        
    
        }
        return false;
        
    }
}