class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if(intervals.length==0){
            return 0;
        }
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));

        int count  =0 ;
        int last_meeting_time =intervals[0][1];

        for(int i=1;i<intervals.length;i++){
            int current[] =   intervals[i];
            if(current[0]<last_meeting_time){
                count++;
            }else{
                last_meeting_time =current[1];
            }
        }
        return count;
    }
}