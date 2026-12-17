class Solution {
    boolean ans = true;
    void dfs(ArrayList<ArrayList<Integer>> adj, boolean vis[], int colarr[], int node, int col) {
        if (vis[node]) {
            if (colarr[node] != col) ans = false;
            return;
        }

        if (ans == false) return;

        vis[node] = true;
        colarr[node] = col;

        for (int i : adj.get(node)) {
            dfs(adj, vis, colarr, i, -col);
        }
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            for (int j : graph[i]) {
                adj.get(i).add(j);
            }
        }

        boolean vis[] = new boolean[n];
        int colarr[] = new int[n];

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                dfs(adj, vis, colarr, i, 1);
            }
        }

        return ans;
    }
}
