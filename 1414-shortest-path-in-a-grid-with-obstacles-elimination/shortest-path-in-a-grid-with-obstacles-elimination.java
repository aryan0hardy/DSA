class Solution {
    public int shortestPath(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        // Queue stores row, col, remaining eliminations
        Queue<int[]> q = new LinkedList<>();

        boolean[][][] visited = new boolean[m][n][k + 1];

        q.offer(new int[]{0, 0, k});
        visited[0][0][k] = true;

        int step = 0;

        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        while (!q.isEmpty()) {

            int size = q.size();

            // Process current BFS level
            while (size-- > 0) {

                int[] curr = q.poll();

                int row = curr[0];
                int col = curr[1];
                int remainingK = curr[2];

                // Destination reached
                if (row == m - 1 && col == n - 1) {
                    return step;
                }

                // Explore four directions
                for (int i = 0; i < 4; i++) {

                    int nr = row + dr[i];
                    int nc = col + dc[i];

                    // Check boundaries
                    if (nr >= 0 && nc >= 0 &&
                        nr < m && nc < n) {

                        // Eliminate obstacle if present
                        int newK = remainingK - grid[nr][nc];

                        // Check remaining eliminations and visited state
                        if (newK >= 0 &&
                            !visited[nr][nc][newK]) {

                            visited[nr][nc][newK] = true;

                            q.offer(new int[]{nr, nc, newK});
                        }
                    }
                }
            }

            step++;
        }

        return -1;
    }
}