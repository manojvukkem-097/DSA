class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int[]color=new int[n];
        Arrays.fill(color,-1);
        for(int i=0;i<n;i++){
            if(color[i]==-1){
                color[i]=0;
                if(!dfs(i,color,graph)){
                    return false;
                }
            }
        }
        return true;
    }
    private boolean dfs(int node,int[]color,int[][]graph){
        int next=1-color[node];
        for(int i:graph[node]){
            if(color[i]==-1){
                color[i]=next;
                if(!dfs(i,color,graph)){
                    return false;
                }
            }else if(color[i]==color[node]){
                return false;
            }
        }
        return true;
    }
}