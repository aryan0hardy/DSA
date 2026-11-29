class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;

        // check for all fresh and rotten oranges

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new int[] { i, j });
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        // make directions
        int[][] dir = {
                { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 }
        };
        int minutes = 0;

        // apply bfs
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {

                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];

                // check for all neighbour
                for (int[] d : dir) {
                    int nr = r + d[0];
                    int nc = c + d[1];

                    // check for valid 
                    if (nr >= 0 && nc >= 0 && nr < m && nc < n && grid[nr][nc] == 1) {
                        // make fresh orange rotten
                        grid[nr][nc] = 2;
                        fresh--;
                        q.offer(new int[] { nr, nc }); // infected ko queue m daal do
                    }
                }
            }
            minutes++;
        }
        return fresh==0?minutes:-1;
    }
}