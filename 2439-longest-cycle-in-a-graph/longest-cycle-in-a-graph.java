class Solution {
    public int longestCycle(int[] edges) {
        int n=edges.length;
        int ans=-1;
        boolean[]visited=new boolean[n];
        int[]dist=new int[n];
        Arrays.fill(dist,-1);
        for(int i=0;i<n;i++){
            if(visited[i])continue;
            int curr=i;
            int steps=0;
            while(curr!=-1&&!visited[curr]){
                visited[curr]=true;
                dist[curr]=steps++;
                curr=edges[curr];
            }
            if(curr!=-1&&dist[curr]!=-1){
                ans=Math.max(ans,steps-dist[curr]);
            }
            curr=i;
            while(curr!=-1&&dist[curr]!=-1){
                int next=edges[curr];
                dist[curr]=-1;
                curr=next;
            }
        }
        return ans;
    }
}