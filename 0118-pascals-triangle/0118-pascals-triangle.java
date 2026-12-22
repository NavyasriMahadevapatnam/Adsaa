class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> hm=new ArrayList<>();
        List<Integer> first= new ArrayList<>();
        first.add(1);
        hm.add(first);
        for(int i=1;i<numRows;i++){
            List<Integer> temp =new ArrayList<>();
            temp.add(1);
            for(int j=1;j<i;j++){
                int val=hm.get(i-1).get(j-1)+hm.get(i-1).get(j);
                temp.add(val);
            }
            temp.add(1);
            hm.add(temp);
        }
    return hm;
    }
}