class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j=0,n=s.length();
        for(int i=0;i<words.length;i++){
            String curr=words[i];
            int len=curr.length();
            String check="";
            if(j+len<=n){
                check=s.substring(j,j+len);
            }else{
                check=s.substring(j);
            }
            j+=len; 
            if(!curr.equals(check)){
                return false;
            }else{
                if(j>=n){
                    return true;
                }
            }
        }
        return false;
    }
}