class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length();
        int n=t.length();
        if(m>n)return false;
        int i=0,j=0;
        for(int k=0;k<n;k++){
            if(j<m&&s.charAt(j)==t.charAt(k)){
                j++;
            }
            j=Math.max(j,i+1);
            if(i<m&&s.charAt(i)==t.charAt(k)){
                i++;
            }
            if(i==m||j==m)return true;
        }
        return false;
    }
}