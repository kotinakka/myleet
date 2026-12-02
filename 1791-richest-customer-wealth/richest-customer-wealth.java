class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxamount=0;
        for(int i=0;i<accounts.length;i++){
            int sum=0;
            for(int j=0;j<accounts[i].length;j++){
                 sum+=accounts[i][j];
            }
            maxamount=Math.max(sum,maxamount);
        }
        return maxamount;
        
    }
}