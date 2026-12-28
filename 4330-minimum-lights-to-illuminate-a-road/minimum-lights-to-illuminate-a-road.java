class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[]diff=new int[n+1];
        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v>0){
                int l=Math.max(0,i-v);
                int r=Math.min(n-1,i+v);
                diff[l]++;
                diff[r+1]--;
            }
        }
        int i=0;
        int curr=0;
        int ans=0;
        while(i<n){
            curr+=diff[i];
            if(curr>0){
                i++;
                continue;
            }
            ans++;
            int covered=Math.min(n-1,i+2);
            i++;
            while(i<=covered){
                curr+=diff[i];
                i++;
            }
        }
        return ans;
    }
}