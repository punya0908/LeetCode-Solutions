class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        nQueen(board, 0, n, ans);
        return ans;
    }
    private void nQueen(char[][] board, int row, int n, List<List<String>> ans){
        if(row == n){
            ans.add(convert(board, n));
            return;
        }
        for(int j = 0; j < n; j++){
            if(isSafe(row, j, n, board)){
                board[row][j] = 'Q';
                nQueen(board, row + 1, n, ans);
                board[row][j] = '.';
            }
        }
    }
    private boolean isSafe(int row, int col, int n, char[][] board){
        for(int j = 0; j < n; j++) if(board[row][j] == 'Q') return false;
        for(int j = 0; j < n; j++) if(board[j][col] == 'Q') return false;
        for(int i = row, j = col; i >= 0 && j >= 0; i--, j--) if(board[i][j] == 'Q') return false; 
        for(int i = row, j = col; i >= 0 && j < n; i--, j++) if(board[i][j] == 'Q') return false;
        return true;
    }
    private List<String> convert(char[][] board, int n) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            res.add(new String(board[i]));
        }
        return res;
    }
}