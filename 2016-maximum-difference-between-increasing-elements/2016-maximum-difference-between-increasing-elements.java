class Solution {
    public int maximumDifference(int[] nums) {
       int diff=0;
       int min=nums[0];
       int mx=-1;
       for(int j=1;j<nums.length;j++){
        if(min<nums[j]){
            diff=nums[j]-min;
            mx=Math.max(diff,mx);
        }
         if(nums[j]<min){
            min=nums[j];
         }
        
       }

        return mx;
    } 
}
