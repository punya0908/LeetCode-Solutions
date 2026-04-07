class DSU {
    int[] parent, size;
    DSU(int n){
        parent = new int[n];
        size = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
            size[i] = 1;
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
        size[pu] += size[pv];
        return true;
    }
}

class Solution {
    public int findCircleNum(int[][] arr) {
        int n = arr.length;
        DSU dsu = new DSU(n);
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(arr[i][j] == 1 && i != j){
                    dsu.union(i, j);
                }
            }
        }
        int ans = 0;
        for(int i = 0; i < n; i++){
            if(dsu.find(i) == i){
                ans++;
            }
        }
        return ans;
    }
}