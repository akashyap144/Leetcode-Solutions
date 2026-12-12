import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        int m = board.length;
        int n = board[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

      
        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') {
                board[0][c] = '#';
                queue.offer(new int[]{0, c});
            }
            if (board[m - 1][c] == 'O') {
                board[m - 1][c] = '#';
                queue.offer(new int[]{m - 1, c});
            }
        }

       
        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') {
                board[r][0] = '#';
                queue.offer(new int[]{r, 0});
            }
            if (board[r][n - 1] == 'O') {
                board[r][n - 1] = '#';
                queue.offer(new int[]{r, n - 1});
            }
        }

        
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && board[nr][nc] == 'O') {
                    board[nr][nc] = '#';
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

    
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }
}
