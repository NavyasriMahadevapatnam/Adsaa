class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int good=0;
        for(int i=0;i<nums.length;i++){
            if(hm.containsKey(nums[i])){
                good=good+hm.get(nums[i]);
                int prev=hm.get(nums[i]);
                hm.put(nums[i],prev+1);
            }else{
                hm.put(nums[i],1);
            }
        }
        return good;
    }
}