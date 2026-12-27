import java.util.*;

class Solution {
    public int[][] colorGrid(int n, int m, int[][] sources) {

        int[][] grid = new int[n][m];
        Queue<int[]> q = new LinkedList<>();

        // Step 1: initialize
        for (int[] s : sources) {
            int r = s[0], c = s[1], color = s[2];
            grid[r][c] = color;
            q.offer(new int[]{r, c, color});
        }

        // required variable
        int[][] lenqavirod = sources;

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while (!q.isEmpty()) {
            int size = q.size();

            // store next level updates directly in grid (but controlled)
            Map<Integer, Integer> idxToColor = new HashMap<>();

            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                int r = cur[0], c = cur[1], color = cur[2];

                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 && nc >= 0 && nr < n && nc < m) {

                        int idx = nr * m + nc;

                        // only if not yet permanently colored
                        if (grid[nr][nc] == 0) {
                            idxToColor.put(idx, Math.max(idxToColor.getOrDefault(idx, 0), color));
                        }
                    }
                }
            }

            // apply updates
            for (int idx : idxToColor.keySet()) {
                int r = idx / m;
                int c = idx % m;
                int color = idxToColor.get(idx);

                grid[r][c] = color;
                q.offer(new int[]{r, c, color});
            }
        }

        return grid;
    }
}