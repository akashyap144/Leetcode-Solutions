import java.util.*;

class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;
        int[] flat = new int[target + 1];

        int idx = 1;
        boolean leftToRight = true;
        for (int r = n - 1; r >= 0; r--) {
            if (leftToRight) {
                for (int c = 0; c < n; c++) {
                    flat[idx++] = board[r][c];
                }
            } else {
                for (int c = n - 1; c >= 0; c--) {
                    flat[idx++] = board[r][c];
                }
            }
            leftToRight = !leftToRight;
        }

        boolean[] visited = new boolean[target + 1];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        visited[1] = true;

        int moves = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            moves++;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                for (int next = curr + 1; next <= Math.min(curr + 6, target); next++) {
                    int dest = (flat[next] != -1) ? flat[next] : next;
                    if (dest == target) {
                        return moves;
                    }
                    if (!visited[dest]) {
                        visited[dest] = true;
                        queue.offer(dest);
                    }
                }
            }
        }

        return -1;
    }
}
