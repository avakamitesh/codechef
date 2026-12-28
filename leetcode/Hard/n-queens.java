// Problem: N-Queens
// Platform: leetcode
// Rating/Difficulty: Hard
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/n-queens/
// Solved on: 2026-12-28T11:05:48.492Z

import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        backtrack(0, n, board,
                  new boolean[n],         
                  new boolean[2 * n - 1],  
                  new boolean[2 * n - 1],  
                  result);
        return result;
    }

    private void backtrack(int row, int n, char[][] board, boolean[] cols,
                           boolean[] diag, boolean[] antiDiag,
                           List<List<String>> result) {
        if (row == n) {
            List<String> solution = new ArrayList<>(n);
            for (char[] line : board) {
                solution.add(new String(line));
            }
            result.add(solution);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d = row - col + n - 1;
            int a = row + col;
            if (cols[col] || diag[d] || antiDiag[a]) {
                continue;
            }

            
            board[row][col] = 'Q';
            cols[col] = diag[d] = antiDiag[a] = true;

            backtrack(row + 1, n, board, cols, diag, antiDiag, result);

            
            board[row][col] = '.';
            cols[col] = diag[d] = antiDiag[a] = false;
        }
    }
}