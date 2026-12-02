class Solution {
    public int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings,(a,b) ->Integer.compare(a[0],b[0]));

        List<int[]> list  = new ArrayList<>();
        list.add(meetings[0]);

        for(int i=1;i<meetings.length;i++){
            int current[] = meetings[i];
            int previous[] =  list.get(list.size()-1);

            if(current[0]<=previous[1]){
                //   previous[0] =  Math.min(previous[0],current[0]);
                previous[1] =  Math.max(previous[1],current[1]);
            }else{

            list.add(current);
            }
        }



        int gaps  =0 ;
       

        for(int i=1;i<list.size();i++){
            if(list.get(i)[0]>list.get(i-1)[1]){
                gaps += list.get(i)[0] -list.get(i-1)[1] -1;
            }
        }


 
            gaps += meetings[0][0] -1 ;
        
        
            gaps += days - list.get(list.size()-1)[1];
         

        return gaps;
    }
}