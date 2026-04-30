class Solution {
    public int maxPathScore(int[][] a, int k){
        int r = a.length;
        int c = a[0].length;
        int lim = Math.min(k + 1, r + c + 5);
        int[][][] dp = new int[r][c][lim];

        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        dp[0][0][0] = 0;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                for(int x = 0; x < lim; x++){
                    if(dp[i][j][x] == -1) continue;
                    if(j + 1 < c){
                        int nx = x + (a[i][j + 1] > 0 ? 1 : 0);
                        if(nx < lim){
                            dp[i][j + 1][nx] = Math.max(dp[i][j + 1][nx], dp[i][j][x] + a[i][j + 1]);
                        }
                    }
                    if(i + 1 < r){
                        int nx = x + (a[i + 1][j] > 0 ? 1 : 0);
                        if(nx < lim){
                            dp[i + 1][j][nx] = Math.max(dp[i + 1][j][nx], dp[i][j][x] + a[i + 1][j]);
                        }
                    }
                }
            }
        }
        int ans = -1;
        for(int v : dp[r - 1][c - 1]){
            ans = Math.max(ans, v);
        }
        return ans;
    }
}