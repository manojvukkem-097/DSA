class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        long left=0;
        long min=(long)Integer.MAX_VALUE;
        int ans=-1;
        for(int i=0;i<n;i++){
            left+=nums[i];
            long lavg=left/(i+1);
            long ravg=0;
            if(n-i-1>0){
                ravg=(sum-left)/(n-i-1);
            }
            long diff=Math.abs(lavg-ravg);
            if(diff==0)return i;
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}