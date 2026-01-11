class Solution {
    public int maximalRectangle(char[][] matrix) {
        if(matrix == null || matrix.length == 0)
            return 0;
        
        int M = matrix.length;
        int N = matrix[0].length;
        int[] dp = new int[N + 1];
        int res = 0;

        for(int i = 0 ; i < M ; i ++){
            for(int j = 0 ; j < N ; j ++){
                if(matrix[i][j] == '1')
                    dp[j] ++;
                else
                    dp[j] = 0;
            }

            for(int j = 0 ; j < N ; j ++){
                int minLength = dp[j];
                for(int k = 0 ; dp[j + k] != 0 ; k ++){
                    minLength = Math.min(dp[j + k], minLength);
                    res = Math.max(res, minLength * (k + 1));
                }
            }
        }
        return res;
    }
}