class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                adj.get(graph[i][j]).add(i);
            }
        }

        ArrayList<Integer> ans=new ArrayList<>();
        int in_deg[]=new int[adj.size()];

        for(ArrayList<Integer> al:adj){
            for(int i:al){
                in_deg[i]++;
            }
        }

        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<n;i++){
            if(in_deg[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node=q.poll();
            ans.add(node);

            for(int i:adj.get(node)){
                in_deg[i]--;

                if(in_deg[i]==0){
                    q.add(i);
                }
            }
        }

        Collections.sort(ans);
        return ans;
    }
}