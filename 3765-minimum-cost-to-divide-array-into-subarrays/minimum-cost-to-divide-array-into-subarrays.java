class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[]sum=new long[n];
        long[]csum=new long[n];
        sum[0]=(long)nums[0];
        csum[0]=(long)cost[0];
        for(int i=1;i<n;i++){
            sum[i]=sum[i-1]+nums[i];
            csum[i]=csum[i-1]+cost[i];
        }
        long[]dp=new long[n+1];
        dp[n]=0;
        for(int l=n-1;l>=0;l--){
            long prev=l>0?csum[l-1]:0;
            long shift=(long)k*(csum[n-1]-prev);
            long best=Long.MAX_VALUE;
            for(int r=n-1;r>=l;r--){
                long rcost=sum[r]*(csum[r]-prev);
                long ccost=shift+rcost;
                best=Math.min(best,ccost+dp[r+1]);
            }
            dp[l]=best;
        }
        return dp[0];
    }
}