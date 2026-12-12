class Solution {
    int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pac = new boolean[heights.length][heights[0].length];
        boolean[][] atl = new boolean[heights.length][heights[0].length];

        for(int r = 0; r < heights.length; r++){
            dfs(r,0,heights,pac);
            dfs(r,heights[0].length-1,heights,atl);
        }
        for(int c = 0; c < heights[0].length; c++){
            dfs(0,c,heights, pac);
            dfs(heights.length-1,c,heights,atl);
        }
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(pac[i][j] && atl[i][j]){
                    res.add(List.of(i,j));
                }
            }
        }
        return res;
    }
    public void dfs(int r, int c, int[][] heights, boolean[][] ocean){
        ocean[r][c] = true;
        for(int[] dir : dirs){
            int newR = r + dir[0];
            int newC = c + dir[1];
            if(newR >= 0 && newR < heights.length && newC >= 0
            && newC < heights[0].length && heights[newR][newC] >= heights[r][c] && !ocean[newR][newC]){
                dfs(newR, newC, heights, ocean);
            }
        }
    }
}
