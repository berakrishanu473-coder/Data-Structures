class Solution {
    public int dfs(int[][] grid, int i, int j, boolean[][] vis, int n, int m) {
        int area = 0;
        if(i < 0 || j < 0 || i >= n || j >= m || grid[i][j] == 0 || vis[i][j]) {
            return 0;
        }

        vis[i][j] = true;
        area++;

        area += dfs(grid, i-1, j, vis, n, m)
               + dfs(grid, i+1, j, vis, n, m)
               + dfs(grid, i, j-1, vis, n, m)
               + dfs(grid, i, j+1, vis, n, m);

        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int maxArea = 0;

        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j] == 1 && !vis[i][j]) {
                    int area = dfs(grid, i, j, vis, n, m);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }
}