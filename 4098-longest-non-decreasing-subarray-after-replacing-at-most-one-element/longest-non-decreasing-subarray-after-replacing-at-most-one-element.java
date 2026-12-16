class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int prevsum=0;
        int i=0;
        int ans=1;
        while(i<n){
            int j=i;
            while(j+1<n&&nums[j]<=nums[j+1]){
                j++;
            }
            int len=j-i+1;
            ans=Math.max(ans,Math.min(n,len+1));
            boolean left=false,curr=false;
            if(i>=2){
                left=nums[i-2]<=nums[i];
            }if(i+1<n&&i>0){
                curr=nums[i-1]<=nums[i+1];
            }
            if(left||curr){
                ans=Math.max(ans,prevsum+len);
            }
            prevsum=len;
            i=j+1;
        }
        return ans;
    }
}