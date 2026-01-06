class Solution {
    public void solveSudoku(char[][] board) {
        solve(board, 0, 0);
    }
    private boolean solve(char[][] board, int row, int col){
        if(row == 9) return true;
        int nextr = row;
        int nextc = col + 1;
        if(nextc == 9){
            nextr = row + 1;
            nextc = 0;
        }
        if(board[row][col] != '.') return solve(board, nextr, nextc);
        for(char d = '1'; d <= '9'; d++){
            if(safe(board, row, col, d)){
                board[row][col] = d;
                if(solve(board, nextr, nextc)) return true;
                board[row][col] = '.';
            }
        }
        return false;
    }
    private boolean safe(char[][] board, int row, int col, char d){
        for(int i = 0; i < 9; i++){
            if(board[i][col] == d) return false;
        }
        for(int j = 0; j < 9; j++){
            if(board[row][j] == d) return false;
        }
        int c = (col/3) * 3, r = (row/3) * 3;
        for(int i = r; i < r+3; i++){
            for(int j = c; j < c+3; j++){
                if(board[i][j] == d) return false;
            }
        }
        return true;
    }
}