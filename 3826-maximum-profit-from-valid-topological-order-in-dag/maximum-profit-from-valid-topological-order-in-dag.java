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
        Arrays.fill(dp,-1);
        return solve(0,dp);
    }
    private int solve(int mask,int[]dp){
        if(mask==(1<<n)-1)return 0;
        if(dp[mask]!=-1)return dp[mask];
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
            ans=Math.max(ans,(pos*score[i])+solve(newmask,dp));
        }
        return dp[mask]=ans;
    }
}