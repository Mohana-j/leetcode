
class Solution {
    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 2)
                    q.add(new int[]{i, j});

                if (grid[i][j] == 1)
                    fresh++;
            }
        }

        int time = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!q.isEmpty() && fresh > 0) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int[] curr = q.poll();

                for (int d = 0; d < 4; d++) {

                    int r = curr[0] + dr[d];
                    int c = curr[1] + dc[d];

                    if (r >= 0 && r < m &&
                        c >= 0 && c < n &&
                        grid[r][c] == 1) {

                        grid[r][c] = 2;
                        fresh--;

                        q.add(new int[]{r, c});
                    }
                }
            }

            time++;
        }

        return fresh == 0 ? time : -1;
    }
}
