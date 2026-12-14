class Solution {
    private int countinverted(int[][]grid){
        int result=0;
        for(int i=1;i<grid.length;i++){
            for(int j=1;j<grid[0].length-1;j++){
                if(grid[i][j]!=0&&grid[i-1][j-1]!=0&&grid[i-1][j]!=0&&grid[i-1][j+1]!=0){
                    grid[i][j]=Math.min(grid[i-1][j-1],Math.min(grid[i-1][j],grid[i-1][j+1]))+1;
                    result+=grid[i][j]-1;
                }
            }
        }
        return result;
    }
    public int countPyramids(int[][] grid) {
        if (grid.length< 2||grid[0].length < 3) {
            return 0;
        }
        int[][]copy=new int[grid.length][];
        for(int i=0;i<grid.length;i++){
            copy[i]=grid[i].clone();
        }
        int ans=countinverted(grid);
        reverse(copy);
        ans+=countinverted(copy);
        return ans;
    }
    private void reverse(int[][]grid){
        for(int i=0;i<grid.length/2;i++){
            int[]temp=grid[i];
            grid[i]=grid[grid.length-i-1];
            grid[grid.length-i-1]=temp;
        }
    }
}