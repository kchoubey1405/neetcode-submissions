class Solution {
    int max=0;
    public int maxAreaOfIsland(int[][] grid) {
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    max = Math.max(max,dfs(grid,i,j,0));
                }
            }
        }
        return max;
    }

    public int dfs(int[][] grid,int r, int c, int sum){
        if(r<0 || r>=grid.length || c<0 || c>=grid[0].length || grid[r][c]==0) return 0;
        grid[r][c]=0;
        return 1+dfs(grid,r,c-1,sum) + dfs(grid,r,c+1,sum) + dfs(grid,r-1,c,sum) + dfs(grid,r+1,c,sum);
    }
}
