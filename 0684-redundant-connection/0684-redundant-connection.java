class DSU {
    int[] parent;
    // int[] size;
    DSU(int n){
        parent = new int[n];
        // size = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
            // size[i] = 1;
        }
    }
    int find(int u){
        if(u == parent[u]) return u;
        return parent[u] = find(parent[u]);
    }
    boolean union(int u, int v){
        int pu = find(parent[u]);
        int pv = find(parent[v]);
        if(pu == pv) return false;
        if(pu < pv){
            int t = pu;
            pu = pv;
            pv = t;
        }
        parent[pv] = pu;
        // size[pu] += size[pv];
        return true;
    }
}
class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        DSU dsu = new DSU(n);
        for(int[] e : edges){
            if(!dsu.union(e[0]-1, e[1]-1)) return e;
        }
        return new int[0];
    }
}