import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        
        Deque<int[]> queue = new ArrayDeque<>();
        int freshCount = 0;

        // 1. Add all initially rotten oranges to the queue and count fresh ones
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }

        
        if (freshCount == 0) {
            return 0;
        }

        int minutes = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};


        while (!queue.isEmpty() && freshCount > 0) {
            minutes++;
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();

                for (int[] dir : directions) {
                    int nextRow = current[0] + dir[0];
                    int nextCol = current[1] + dir[1];
                    if (nextRow >= 0 && nextRow < rows && 
                        nextCol >= 0 && nextCol < cols && 
                        grid[nextRow][nextCol] == 1) {
                        
                        grid[nextRow][nextCol] = 2; 
                        freshCount--;
                        queue.offer(new int[]{nextRow, nextCol});
                    }
                }
            }
        }
        return freshCount == 0 ? minutes : -1;
    }
}
