class Solution {
    int rows;
    int cols;
    int[][] offset = {{1,0}, {-1,0}, {0,1}, {0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        rows = heights.length;
        cols = heights[0].length;
        boolean[][] pac = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];

        for(int i = 0; i < cols; i++){
            dfs(0,i, pac, heights);
            dfs(rows-1,i, atl, heights);
        }

        for(int i = 0; i < rows; i++){
            dfs(i,0,pac, heights);
            dfs(i,cols-1,atl, heights);
        }
        for(int i = 0; i < rows;i++){
            for(int j =0; j < cols; j++){
                if(pac[i][j] && atl[i][j]){
                    res.add(List.of(i,j));
                }
            }
        }
        return res;
    }

    public void dfs(int r, int c, boolean[][] ocean, int[][] heights){
        ocean[r][c] = true;

        for(int[] off : offset){
            int newR = r + off[0];
            int newC = c + off[1];
            if(newR >= 0 && newR < rows && newC >= 0 && newC < cols 
            && heights[newR][newC] >= heights[r][c] && !ocean[newR][newC]){
                dfs(newR, newC, ocean, heights);
            }
        }
        return;

    }
}
