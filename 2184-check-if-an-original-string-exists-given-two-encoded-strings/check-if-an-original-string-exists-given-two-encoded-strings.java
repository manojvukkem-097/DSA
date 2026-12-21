class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n1=s1.length(),n2=s2.length();
        Boolean[][][]dp=new Boolean[n1+1][n2+1][2000];
        return helper(0,0,s1,s2,0,dp);
    }
    private boolean helper(int i,int j,String s1,String s2,int diff,Boolean[][][]dp){
        int n1=s1.length();
        int n2=s2.length();
        if(i==n1&&j==n2){
            return diff==0;
        }
        if(dp[i][j][diff+1000]!=null){
            return dp[i][j][diff+1000];
        }
        boolean result=false;
        if(i<n1&&Character.isDigit(s1.charAt(i))){
            int val=0;
            for(int k=i;k<n1&&k<i+3&&Character.isDigit(s1.charAt(k));k++){
                val=val*10+(s1.charAt(k)-'0');
                if(helper(k+1,j,s1,s2,diff+val,dp)){
                    result=true;
                    break;
                }
            }
        }
        else if(j<n2&&Character.isDigit(s2.charAt(j))){
            int val=0;
            for(int k=j;k<n2&&k<j+3&&Character.isDigit(s2.charAt(k));k++){
                val=val*10+(s2.charAt(k)-'0');
                if(helper(i,k+1,s1,s2,diff-val,dp)){
                    result=true;
                    break;
                }
            }
        }
        else if(diff==0){
            if(i<n1&&j<n2&&s1.charAt(i)==s2.charAt(j)){
                result=helper(i+1,j+1,s1,s2,0,dp);
            }
        }
        else if(diff>0){
            result= j<n2&&helper(i,j+1,s1,s2,diff-1,dp);
        }
        else if(diff<0){
            result=i<n1&&helper(i+1,j,s1,s2,diff+1,dp);
        }
        return dp[i][j][diff+1000]=result;
    }
}