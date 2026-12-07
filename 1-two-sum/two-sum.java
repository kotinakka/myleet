class Solution {
    public int[] twoSum(int[] nums, int target) {
        Set<Integer> hash=new HashSet<>();
        for(int i=0;i<=nums.length-1;i++){
            int com=target-nums[i];

            if (hash.contains(com)){
                for(int j=0;j<i;j++){
                    if(nums[j]==com) return new int[]{j,i};
                }
            }
            hash.add(nums[i]);
        }
        return new int[]{};
    }
}
        
    
