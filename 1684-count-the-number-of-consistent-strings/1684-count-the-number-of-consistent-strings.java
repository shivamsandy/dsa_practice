class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
          int count =0;
        HashSet<Character> set  =  new HashSet<>();
        for(char ch :allowed.toCharArray()){
            set.add(ch);
        }

        for(int i=0;i<words.length;i++){
            String word  = words[i];
            boolean flag  = true;
            for(int j=0;j<word.length();j++){
                char c  =  word.charAt(j);
                if(!set.contains(c)){
                    flag =false;
                    break;
                }

            }
            if(flag) count++;
        }


    return count;
        
    }
}