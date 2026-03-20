class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] ans = new int[m-k+1][n-k+1];
        for(int[] a: ans) Arrays.fill(a,Integer.MAX_VALUE);

        for(int i=0; i<=(m-k); i++){
            for(int j=0; j<=(n-k); j++){
                int[] arr = new int[k*k];
                int c =0;
                for(int a=i; a<i+k; a++){
                    for(int b=j; b<j+k; b++){
                        arr[c++]=grid[a][b];
                    }
                }
                Arrays.sort(arr);
                for(int a=0; a<arr.length-1; a++){
                    if(arr[a]!=arr[a+1]) ans[i][j]=Math.min(ans[i][j],arr[a+1]-arr[a]);
                }
                if(ans[i][j]==Integer.MAX_VALUE) ans[i][j]=0;
            }
        }
        return ans;
    }
}