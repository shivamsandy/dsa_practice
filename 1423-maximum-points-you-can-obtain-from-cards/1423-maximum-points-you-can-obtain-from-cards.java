class Solution {
    public int maxScore(int[] cardPoints, int k) {
        
        int total_sum  =0;
        int len  = cardPoints.length;
        int window_size = len -k;
         

        for(int i=0;i<cardPoints.length;i++){ total_sum +=cardPoints[i];}


        int window_sum =0;
        for(int i=0;i<window_size;i++){
            window_sum +=cardPoints[i];
        }
        int minSum =window_sum;

        for(int i=window_size;i<len;i++){
            window_sum +=cardPoints[i];
            window_sum -= cardPoints[i-window_size];
            minSum  =Math.min(minSum,window_sum);
        }
 

    
    return total_sum -minSum;
        
    }
}