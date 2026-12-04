class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int freshcount = 0;
        int n = grid.length;
        int m = grid[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    freshcount += 1;
                }
            }
        }
        if (freshcount == 0) return 0;
        int time = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty()) {
            int s = q.size();
            boolean rottedThisMinute = false;

            for (int l = 0; l < s; l++) {
                int[] temp = q.poll();
                int i = temp[0];
                int j = temp[1];
                for (int[] d : dirs) {
                    int ni = i + d[0];
                    int nj = j + d[1];

                    if (ni >= 0 && ni < n && nj >= 0 && nj < m && grid[ni][nj] == 1) {
                        grid[ni][nj] = 2;
                        q.add(new int[]{ni, nj});
                        freshcount--;
                        rottedThisMinute = true;
                    }
                }
            }
            if (rottedThisMinute) {
                time++;
            }
        }
        return freshcount == 0 ? time : -1;
    }
}
