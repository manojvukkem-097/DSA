class Solution {
    public int secondHighest(String s) {
        int first=-1,second=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                if((c-'0')>first){
                    second=first;
                    first=c-'0';
                }else if((c-'0')!=first&&(c-'0')>second){
                    second=c-'0';
                }
            }
        }
        return second;
    }
}