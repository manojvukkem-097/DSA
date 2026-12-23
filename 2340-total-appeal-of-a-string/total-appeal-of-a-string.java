class Solution {
    public long appealSum(String s) {
        int[]last=new int[26];
        Arrays.fill(last,-1);
        long curr=0,ans=0;
        for(int i=0;i<s.length();i++){
            int idx=s.charAt(i)-'a';
            curr+=i-last[idx];
            ans+=curr;
            last[idx]=i;
        }
        return ans;
    }
}