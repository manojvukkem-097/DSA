class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length,n=land[0].length;
        Queue<int[]>q=new LinkedList<>();
        List<int[]>temp=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    land[i][j]=0;
                    int r2=i;
                    int c2=j;
                    q.add(new int[]{i,j});
                    while(!q.isEmpty()){
                        int[]item=q.poll();
                        int u=item[0],v=item[1];
                        r2=Math.max(r2,u);
                        c2=Math.max(c2,v);
                        if(u+1<m&&land[u+1][v]==1){
                            q.add(new int[]{u+1,v});
                            land[u+1][v]=0;
                        }
                        if(u-1>=0&&land[u-1][v]==1){
                            q.add(new int[]{u-1,v});
                            land[u-1][v]=0;
                        }
                        if(v-1>=0&&land[u][v-1]==1){
                            q.add(new int[]{u,v-1});
                            land[u][v-1]=0;
                        }
                        if(v+1<n&&land[u][v+1]==1){
                            q.add(new int[]{u,v+1});
                            land[u][v+1]=0;
                        }
                    }
                    temp.add(new int[]{i,j,r2,c2});
                }
            }
        }
        return temp.toArray(new int[0][]);
    }
}