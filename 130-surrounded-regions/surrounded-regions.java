class Solution {
    public void solve(char[][] board) {
        int m=board.length,n=board[0].length;
        int[][]visited=new int[m][n];
        for(int i=0;i<m;i++){
            if(board[i][0]=='O'){
                dfs(i,0,board,visited);
            }
            if(board[i][n-1]=='O'){
                dfs(i,n-1,board,visited);
            }
        }
        for(int j=1;j<n-1;j++){
            if(board[0][j]=='O'){
                dfs(0,j,board,visited);
            }
            if(board[m-1][j]=='O'){
                dfs(m-1,j,board,visited);
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O'){
                    if(visited[i][j]!=1){
                        board[i][j]='X';
                    }
                }
            }
        }
    }
    private void dfs(int i,int j,char[][]board,int[][]visited){
        if(i<0||j<0||i>=board.length||j>=board[0].length)return;
        if(visited[i][j]==1||board[i][j]!='O')return;
        visited[i][j]=1;
        dfs(i-1,j,board,visited);
        dfs(i+1,j,board,visited);
        dfs(i,j-1,board,visited);
        dfs(i,j+1,board,visited);
    }
}