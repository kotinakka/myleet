class Solution {
    public boolean canJump(int[] nums) {
        int fin=nums.length-1;
        for(int i=fin-1;i>=0;i--){
          
            if(i+nums[i]>=fin){
                fin=i;
            }
            
        
    
        }
        return fin==0;
        
    }
}