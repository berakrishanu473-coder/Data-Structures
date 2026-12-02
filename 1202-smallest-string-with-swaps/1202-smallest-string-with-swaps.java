class Solution {
    public void dfs(int src, List<List<Integer>> adj, boolean[] vis, List<Integer> indices) {
        vis[src] = true;
        indices.add(src);

        for(int dest: adj.get(src)) {
            if(!vis[dest]) {
                dfs(dest, adj, vis, indices);
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        // build adjacency list
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }

        for(List<Integer> pair: pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            adj.get(v).add(u);
            adj.get(u).add(v);
        }

        boolean[] vis = new boolean[n];
        char[] ans = s.toCharArray();

        // connected component
        for(int i=0;i<n;i++) {
            if(!vis[i]) {
                List<Integer> indices = new ArrayList<>();

                dfs(i, adj, vis, indices);

                // sort indices
                Collections.sort(indices);

                // collect characters
                List<Character> chars = new ArrayList<>();

                for(int idx: indices) {
                    chars.add(s.charAt(idx));
                }

                // sort chars
                Collections.sort(chars);

                for(int j=0;j<indices.size();j++) {
                    ans[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(ans);
    }
}