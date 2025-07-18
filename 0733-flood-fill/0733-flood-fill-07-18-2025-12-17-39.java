class Solution {
    void dfs(int[][] grid, int i, int j, int r, int c, int old, int color){
        if(i >= r || j >= c || i < 0 || j < 0 || grid[i][j] != old || grid[i][j] == color) return;
        grid[i][j] = color;
        dfs(grid, i,   j+1, r, c, old, color);
        dfs(grid, i-1, j,   r, c, old, color);
        dfs(grid, i,   j-1, r, c, old, color);
        dfs(grid, i+1, j,   r, c, old, color);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int r = image.length;
        int c = image[0].length;
        int old = image[sr][sc];
        if (old == color) return image;
        dfs(image, sr, sc, r, c, old, color);
        return image;
    }
}