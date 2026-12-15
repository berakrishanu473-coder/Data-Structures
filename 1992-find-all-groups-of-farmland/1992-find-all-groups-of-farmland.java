class Solution {
    public void dfs(int[][] land, int i, int j, int[] idx, boolean[][] vis, int m, int n) {
        // int idxi = -1, idxj = -1;
        if(i < 0 || i >= m || j < 0 || j >= n || vis[i][j] || land[i][j] == 0) {
            return;
        }

        vis[i][j] = true;

        idx[0] = Math.max(idx[0], i);
        idx[1] = Math.max(idx[1], j);

        dfs(land, i-1, j, idx, vis, m, n);
        dfs(land, i+1, j, idx, vis, m, n);
        dfs(land, i, j-1, idx, vis, m, n);
        dfs(land, i, j+1, idx, vis, m, n);

    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;

        boolean[][] vis = new boolean[m][n];
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(land[i][j] == 1 && !vis[i][j]) {
                    List<Integer> l = new ArrayList<>();
                    l.add(i);
                    l.add(j);

                    int[] idx = {i, j};

                    dfs(land, i, j, idx, vis, m, n);
                    l.add(idx[0]);
                    l.add(idx[1]);

                    list.add(l);
                }
            }
        }

        int len = list.size();
        int[][] ans = new int[len][4];

        for(int i=0;i<len;i++) {
            for(int j=0;j<4;j++) {
                ans[i][j] = list.get(i).get(j);
            }
        }

        return ans;
    }
}