
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Convert adjacency matrix representation into ArrayList
        for (int i = 0; i < n; i++) {
            for (int j : graph[i]) {
                adj.get(i).add(j);
            }
        }

        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!dfs(i, 0, adj, color)) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean dfs(int node, int col,
                       ArrayList<ArrayList<Integer>> adj,
                       int[] color) {

        color[node] = col;

        for (int neighbor : adj.get(node)) {

            if (color[neighbor] == -1) {
                if (!dfs(neighbor, 1 - col, adj, color)) {
                    return false;
                }
            } 
            else if (color[neighbor] == color[node]) {
                return false;
            }
        }

        return true;
    }
}
