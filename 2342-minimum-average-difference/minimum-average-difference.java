class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long min=Integer.MAX_VALUE;
        long ans=-1;
        long[]prefix=new long[n];
        long[]suffix=new long[n];
        for(int i=0;i<n;i++){
            if(i==0){
                prefix[i]=(long)nums[i];
                suffix[n-i-1]=(long)nums[n-i-1];
            }else{
                prefix[i]=prefix[i-1]+(long)nums[i];
                suffix[n-i-1]=suffix[n-i]+(long)nums[n-i-1];
            }
        }
        for(int i=0;i<n;i++){
            long diff=0;
            if(n-i-1>0){
                diff=Math.abs((prefix[i]/(i+1))-((suffix[i]-(long)nums[i])/(n-i-1)));
            }
            else {
                diff=Math.abs(prefix[i]/(i+1));
            }
            if(diff<min){
                min=diff;
                ans=(long)i;
            }
        }
        return (int)ans;
    }
}