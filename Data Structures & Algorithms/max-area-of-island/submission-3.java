class Solution {
    int res = 0;
    int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};
    public int maxAreaOfIsland(int[][] grid) {
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    res = Math.max(res, dfs(i,j,grid,1));
                }
            }
        }
        return res;
    }
    public int dfs(int i, int j, int[][] grid, int size){
        if(i < 0 || i == grid.length || j < 0 || j == grid[0].length
        || grid[i][j] != 1){
            return 0;
        }
        
        grid[i][j] = 0;
        for(int[] dir : dirs){
            size += dfs(i + dir[0], j + dir[1], grid, 1);
        }
        return size;

    }
}
