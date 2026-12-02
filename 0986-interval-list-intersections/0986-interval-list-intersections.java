class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        

        // intersting and good question 
        List<int[]> ans  = new ArrayList<>();
        int i=0;
        int j=0;
        
        
        while(i<firstList.length && j<secondList.length){
            int s1 = firstList[i][0];
            int s2 = secondList[j][0];
            int e1 = firstList[i][1];
            int e2 = secondList[j][1];
            if(e1>=s2 && e2>=s1){
                
                ans.add(new int[]{
                    Math.max(s1,s2),
                    Math.min(e1,e2)
                });
            }
            if(e1<e2){
                i++;
            }else{
                j++;
            }
        }

        int result[][] = new int[ans.size()][2];
        for(int k=0;k<ans.size();k++){
            result[k]= ans.get(k);
        }


        return result;
    }
}