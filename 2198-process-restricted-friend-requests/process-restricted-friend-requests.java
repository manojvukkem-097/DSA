class Solution {
    int[]parent;
    int[]rank;
    private int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    private void union(int u,int v){
        if(u==v)return;
        if(rank[u]<rank[v]){
            parent[u]=v;
        }else if(rank[u]>rank[v]){
            parent[v]=u;
        }else{
            parent[v]=u;
            rank[u]++;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=0;
        }
        int m=requests.length;
        boolean[]ans=new boolean[m];
        for(int i=0;i<m;i++){
            int u=find(requests[i][0]);
            int v=find(requests[i][1]);
            boolean can=true;
            if(u!=v){
                for(int j=0;j<restrictions.length;j++){
                    int ru=find(restrictions[j][0]);
                    int rv=find(restrictions[j][1]);
                    if((u==ru&&v==rv)||(u==rv&&v==ru)){
                        can=false;
                        break;
                    }
                }
            }
            if(can){
                union(u,v);
            }
            ans[i]=can;
        }
        return ans;
    }
}