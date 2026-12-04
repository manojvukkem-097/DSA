class Solution {
    public int firstMatchingIndex(String s) {
        int ans=-1,n=s.length();
        int l=0,r=n-1;
        while(l<=r){
            if(s.charAt(l)==s.charAt(r)){
                ans=l;
                break;
            }else{
                l++;
                r--;
            }
        }
        return ans;
    }
}