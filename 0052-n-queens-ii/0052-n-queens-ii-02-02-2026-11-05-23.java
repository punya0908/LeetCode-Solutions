class Solution {
    private int count = 0;
    public int totalNQueens(int n) {
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n - 1];
        boolean[] diag2 = new boolean[2 * n - 1];

        backtrack(0, n, cols, diag1, diag2);
        return count;
    }
    private void backtrack(int row, int n, boolean[] columns, boolean[] mainDiagonal, boolean[] antiDiagonal) {

        if (row == n) {
            count++;
            return;
        }

        for (int col = 0; col < n; col++){
            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (columns[col] || mainDiagonal[d1] || antiDiagonal[d2]) {
                continue;
            }

            columns[col] = true;
            mainDiagonal[d1] = true;
            antiDiagonal[d2] = true;

            backtrack(row + 1, n, columns, mainDiagonal, antiDiagonal);

            columns[col] = false;
            mainDiagonal[d1] = false;
            antiDiagonal[d2] = false;
        }
    }
}