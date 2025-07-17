class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        // if(grid[0][0] == 1 || grid[m-1][n-1] == 1) return 0;
        // for(int i = 0; i < m; i++){
        //     if(grid[i][0] == 1){
        //         break;
        //     }
        //     grid[i][0] = -1;
        // }
        // for(int j = 0; j < n; j++){
        //     if(grid[0][j] == 1){
        //         break;
        //     }
        //     grid[0][j] = -1;
        // }
        // if(m == 1 || n == 1) return 1;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    grid[i][j] = 0;
                } else if(i == 0 && j == 0){
                    grid[i][j] = 1;
                } else{
                    int l = i > 0 ? grid[i-1][j] : 0;
                    int r = j > 0 ? grid[i][j-1] : 0;
                    grid[i][j] = l + r;
                }
            }
        }
        return grid[m-1][n-1];
    }
}