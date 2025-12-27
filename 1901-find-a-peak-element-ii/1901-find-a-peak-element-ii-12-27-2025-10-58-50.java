class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int low = 0;
        int high = n - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int row = 0; 
            for(int i = 1; i < m; i++){
                if(mat[i][mid] > mat[row][mid]){
                    row = i;
                }
            }
            int left = (mid > 0) ? mat[row][mid-1] : Integer.MIN_VALUE;
            int right = (mid < n - 1) ? mat[row][mid+1] : Integer.MIN_VALUE;
            if(mat[row][mid] > left && mat[row][mid] > right){
                return new int[]{row, mid};
            }
            if (left > mat[row][mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[]{-1, -1};
    }
}