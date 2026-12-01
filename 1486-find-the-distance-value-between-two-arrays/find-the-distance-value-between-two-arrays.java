class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int count=0;
        for(int num:arr1){
            int closest = nearest(arr2,num);
            if(Math.abs(num-closest)>d){
                count++;
            }
        
        } 
        return count;  
    }
    private int nearest(int[] arr,int target){
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]==target){
                return arr[mid];
            }
            else if(arr[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        if(left==0)return arr[0];
        if(left==arr.length)return arr[arr.length-1];
        if(Math.abs(target-arr[right])<=Math.abs(target-arr[left])){
            return arr[right];
        }
        else{
            return arr[left];
        }
    }
}