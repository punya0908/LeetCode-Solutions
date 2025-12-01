class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] visited = new boolean[m][n];
        boolean result = false;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    result = solve(word, board, visited, i, j, m, n, 0);
                    if (result) return true;
                }
            }
        }
        
        return false;
    }
    private boolean solve(String word, char[][] board, boolean[][] visited, int row, int col, int m, int n, int index){
        if(index == word.length()){
            return true;
        }
        if(row >= m || col >= n || row < 0 || col < 0 || board[row][col] != word.charAt(index) || visited[row][col]){
            return false;
        }
        visited[row][col] = true;
        if(solve(word, board, visited, row+1, col, m, n, index + 1)||
        solve(word, board, visited, row, col+1, m, n, index + 1)||
        solve(word, board, visited, row-1, col, m, n, index + 1)||
        solve(word, board, visited, row, col-1, m, n, index + 1)) return true;
        visited[row][col] = false;
        return false;
    }
}