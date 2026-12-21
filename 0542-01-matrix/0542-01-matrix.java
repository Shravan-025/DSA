import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    dist[i][j] = 0;
                    queue.offer(new int[]{i, j, 0});
                }
            }
        }

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];
            int d = cell[2];

            for (int dir = 0; dir < 4; dir++) {
                int nextRow = row + dRow[dir];
                int nextCol = col + dCol[dir];

                if (nextRow >= 0 && nextCol >= 0 && nextRow < m && nextCol < n && dist[nextRow][nextCol] == -1) {
                    dist[nextRow][nextCol] = d + 1;
                    queue.offer(new int[]{nextRow, nextCol, d + 1});
                }
            }
        }

        return dist;
    }
}
