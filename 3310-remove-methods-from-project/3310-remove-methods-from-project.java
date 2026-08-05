class Solution {
    List<Integer>[] g;

    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        g = new ArrayList[n];
        Arrays.setAll(g, key -> new ArrayList<>());
        for (int[] inv : invocations) {
            g[inv[0]].add(inv[1]);
        }
        boolean[] vis = new boolean[n];
        mark(k, vis);
        List<Integer> res = new ArrayList<>();
        for (int[] inv : invocations) {
            int x = inv[0], y = inv[1];
            if (!vis[x] && vis[y]) {
                for (int j = 0; j < n; j++) {
                    res.add(j);
                }
                return res;
            }
        }
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                res.add(i);
            }
        }
        return res;
    }

    public void mark(int node, boolean[] vis) {
        if (vis[node]) {
            return;
        }
        vis[node] = true;
        for (int nxt : g[node]) {
            mark(nxt, vis);
        }
    }
}