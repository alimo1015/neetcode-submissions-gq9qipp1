class Solution {
    int[][] dirs = {{-1,0}, {1,0}, {0,1}, {0,-1}};
    public int numIslands(char[][] grid) {
        int count = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == '1'){
                    count++;
                    dfs(i,j,grid);
                }
            }
        }
        return count;
    }
    public void dfs(int i, int j, char[][] grid){
        if(i < 0 || i == grid.length || j < 0 || j == grid[0].length
        || grid[i][j] != '1'){
            return;
        }
        grid[i][j] = '0';

        for(int[] dir : dirs){
            dfs(dir[0] + i, dir[1] + j, grid);
        }
    }
}
