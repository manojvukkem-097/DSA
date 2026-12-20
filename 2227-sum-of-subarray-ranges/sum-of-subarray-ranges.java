class Solution {
    private int[]nsee(int[]nums){
        int n=nums.length;
        int[]ans=new int[n];
        int[]s=new int[n];
        int top=-1;
        for(int i=n-1;i>=0;i--){
            while(top!=-1&&nums[s[top]]>nums[i]){
                top--;
            }
            ans[i]=top==-1?n:s[top];
            s[++top]=i;
        }
        return ans;
    }
    private int[]pse(int[]nums){
        int n=nums.length;
        int[]ans=new int[n];
        int[]s=new int[n];
        int top=-1;
        for(int i=0;i<n;i++){
            while(top!=-1&&nums[s[top]]>=nums[i]){
                top--;
            }
            ans[i]=top==-1?-1:s[top];
            s[++top]=i;
        }
        return ans;
    }
    private int[]nge(int[]nums){
        int n=nums.length;
        int[]ans=new int[n];
        int[]s=new int[n];
        int top=-1;
        for(int i=n-1;i>=0;i--){
            while(top!=-1&&nums[s[top]]<=nums[i]){
                top--;
            }
            ans[i]=top==-1?n:s[top];
            s[++top]=i;
        }
        return ans;
    }
    private int[]pgee(int[]nums){
        int n=nums.length;
        int[]ans=new int[n];
        int[]s=new int[n];
        int top=-1;
        for(int i=0;i<n;i++){
            while(top!=-1&&nums[s[top]]<nums[i]){
                top--;
            }
            ans[i]=top==-1?-1:s[top];
            s[++top]=i;
        }
        return ans;
    }
    public long subArrayRanges(int[] nums) {
        long smin=0;
        int n=nums.length;
        int[]ls=pse(nums);
        int[]rs=nsee(nums);
        for(int i=0;i<n;i++){
            int left=i-ls[i];
            int right=rs[i]-i;
            smin+=(long)left*right*nums[i];
        }
        long smax=0;
        int[]lg=pgee(nums);
        int[]rg=nge(nums);
        for(int i=0;i<n;i++){
            int left=i-lg[i];
            int right=rg[i]-i;
            smax+=(long)left*right*nums[i];
        }
        return smax-smin;
    }
}