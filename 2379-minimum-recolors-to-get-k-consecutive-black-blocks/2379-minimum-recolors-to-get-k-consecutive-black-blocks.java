class Solution {
    public int minimumRecolors(String blocks, int k) {
        
        int count  =0 ;
        int left  = 0;

        for(int i=0;i<k;i++){
            char ch  =blocks.charAt(i);
            if(ch=='W'){
                count++;
            }
        }

        int min =  count  ;



        for(int right =k;right<blocks.length();right++){
            char ch  =  blocks.charAt(right);

            if(blocks.charAt(right-k)=='W'){
                count--;
            }
            if(blocks.charAt(right)=='W'){
                count++;
            }

            min = Math.min(min,count);
            

        }
        return min;
    }
}