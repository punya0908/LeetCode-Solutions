class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        Queue<int[]> ans = new LinkedList<>();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(matrix[i][j] == 0){
                    ans.offer(new int[]{i, j});
                }
            }
        }
        while(!ans.isEmpty()){
            int[] temp = ans.remove();
                int x = temp[0];
                int y = temp[1];
            for(int i = 0; i < m; i++){
                matrix[i][y] = 0;
            }
            for(int i = 0; i < n; i++){
                matrix[x][i] = 0;
            }
        }
    }
}