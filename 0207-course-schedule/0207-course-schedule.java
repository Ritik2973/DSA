class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        ArrayList<Integer> ans = new ArrayList<>();
        int in_deg[] = new int[n];

        for (ArrayList<Integer> al : adj) {
            for (int i : al) {
                in_deg[i]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (in_deg[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);

            for (int i : adj.get(node)) {
                in_deg[i]--;

                if (in_deg[i] == 0) {
                    q.add(i);
                }
            }
        }

        return ans.size() == n;
    }
}
