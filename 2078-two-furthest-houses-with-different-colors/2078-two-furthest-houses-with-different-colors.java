class Solution {
    public int maxDistance(int[] colors) {
        int max=0;
        int n=colors.length;
        for(int i=0;i<n-1;i++){
            if(colors[i]!=colors[n-1]){
                max=Math.max(max,Math.abs(i-(n-1)));
            }
        }
        for(int j=n-1;j>=0;j--){
            if(colors[j]!=colors[0]){
                max=Math.max(max,Math.abs(j-0));
            }
        }
        return max;
    }
}