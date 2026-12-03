class Solution {
    public int maxDistance(int[] colors) {
        int diff=0;
        int max=0;
        int i=0;
        int sa=colors[0];
        for(int j=0;j<colors.length;j++){
            if(sa!=colors[j]){
                diff=Math.abs(i-j);
                max=Math.max(max,diff);
            }

        }
        return max;
    }
}