class Solution {
    public int maxArea(int[] height) {
        int l=0,r=height.length-1;
        int area=0;
        int maxarea=0;
        while(l<r){
         area=(height[l]>height[r]?height[r]:height[l])*Math.abs(l-r);
          maxarea=Math.max(area,maxarea);
            if(height[l]<height[r]){
                l++;

            }
            else{
                r--;
            }
        }
        return maxarea;
        
    }
}