class Solution {
    public int majorityElement(int[] nums) {
        HashMap <Integer,Integer> hm=new HashMap<>(); 
        int n=nums.length;
        for(int i=0;i<n;i++){
          hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        int max=0;
        for(int b:hm.keySet()){
            if(hm.get(b)>n/2){
                max=b;
            }
        }
        return max;
    }
}   
