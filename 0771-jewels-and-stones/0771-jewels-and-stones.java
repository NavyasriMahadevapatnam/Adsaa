class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap<Character,Integer> hm=new HashMap<>();
        int count=0;
        for(int i=0;i<jewels.length();i++){
           char  c=jewels.charAt(i);
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        for(int i=0;i<stones.length();i++){
            char s=stones.charAt(i);
            if(hm.containsKey(s)){
                count++;
            }
        }
        
        return count;
    }
}