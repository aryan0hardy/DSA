class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] { entrance[0], entrance[1] });
        maze[entrance[0]][entrance[1]] = '+';
        int level = 0;
        int[] dr = { -1, +1, 0, 0 };
        int[] dc = { 0, 0, -1, +1 };
        while (!q.isEmpty()) {

            int size = q.size();
            // process current level
            while (size-- > 0) {
                int[] curr = q.poll();
                int row = curr[0];
                int col = curr[1];
                //if if we are at boundary
                if (level > 0 && (row == 0 || col == 0 || row == m - 1 || col == n - 1)) {
                    return level;
                }
                // traverse in all four direction
                for (int i = 0; i < 4; i++) {
                    int nr = row + dr[i];
                    int nc = col + dc[i];
                    if (nr >= 0 && nc >= 0 && nr < m && nc < n && maze[nr][nc] == '.') {
                        maze[nr][nc] = '+';
                        q.offer(new int[] { nr, nc });
                    }
                }
            }
            level++;

        }
        return -1;
    }
}