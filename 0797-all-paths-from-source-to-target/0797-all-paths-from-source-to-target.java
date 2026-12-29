class Solution {
    public void allPaths(int[][] graph, int src, List<List<Integer>> ans, List<Integer> list, int n) {
        list.add(src);

        if(src == n-1 ) {
            ans.add(new ArrayList<>(list));
            return;
        }

        
        for(int i=0;i<graph[src].length;i++) {
            allPaths(graph, graph[src][i], ans, list, n);
            list.remove(list.size() - 1);
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        allPaths(graph, 0, ans, list, n);

        return ans;
    }
}