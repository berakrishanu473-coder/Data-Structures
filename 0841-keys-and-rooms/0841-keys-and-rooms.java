class Solution {
    public void dfs(List<List<Integer>> rooms, int src, boolean[] vis) {
        vis[src] = true;

        for(int i=0;i<rooms.get(src).size();i++) {
            int dest = rooms.get(src).get(i);
            if(!vis[dest]) {
                dfs(rooms, dest, vis);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] vis = new boolean[n];

        dfs(rooms, 0, vis);

        for(int i=0;i<n;i++) {
            if(!vis[i]) {
                return false;
            }
        }

        return true;
    }
}