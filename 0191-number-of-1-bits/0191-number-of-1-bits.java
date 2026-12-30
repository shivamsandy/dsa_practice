class Solution {
    public int hammingWeight(int n) {
        // String binary = Integer.toBinaryString(n);

        // int x  = Integer.parseInt(binary);    

        return count_bits(n);
    }
    public int count_bits(int num){
        int count =0;
        while(num!=0){
            num  =  num & (num-1);
            count++;
        }
    return count;
    }
}