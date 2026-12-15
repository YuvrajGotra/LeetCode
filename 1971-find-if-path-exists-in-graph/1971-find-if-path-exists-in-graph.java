class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            res.add(new ArrayList<>());
        }

        for(int[] edge: edges) {
            int u = edge[0];
            int v = edge[1];

            res.get(u).add(v);
            res.get(v).add(u);
        }

        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        boolean[] vis = new boolean[n];
        vis[source] = true;

        while(!q.isEmpty()) {
            int node = q.poll();
            if(node == destination) return true;

            for(int it: res.get(node)) {
                if(!vis[it]) {
                    vis[it] = true;
                    q.add(it);
                }
            }
        }

        return false;
    }
}