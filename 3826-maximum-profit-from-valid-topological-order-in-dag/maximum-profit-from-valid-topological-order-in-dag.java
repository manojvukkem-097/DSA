class Solution {
    int[]pre;
    int n;
    int[]score;
    public int maxProfit(int n, int[][] edges, int[] score) {
        pre=new int[n];
        this.n=n;
        this.score=score;
        for(int[]edge:edges){
            int u=edge[0];
            int v=edge[1];
            pre[v]|=(1<<u);
        }
        int[]dp=new int[1<<n];
        for(int mask=(1<<n)-2;mask>=0;mask--){
            int pos=Integer.bitCount(mask)+1;
            int ans=Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                if((mask&(1<<i))!=0){
                    continue;
                }
                if((mask&pre[i])!=pre[i]){
                    continue;
                }
                int newmask=mask|(1<<i);
                ans=Math.max(ans,(pos*score[i])+dp[newmask]);
            }
            dp[mask]=ans;
        }
        return dp[0];
    }
}