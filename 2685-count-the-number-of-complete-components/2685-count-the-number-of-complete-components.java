class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);
        for(int[] edge: edges) {
            uf.union(edge[0], edge[1]);
        }

        int[] vertices = new int[n];
        int[] edgeCnt = new int[n];

        for(int i = 0; i < n; i++){
            vertices[uf.find(i)]++;
        }

        for(int[] edge: edges) {
            edgeCnt[uf.find(edge[0])]++;
        }

        int result = 0;
        for(int i = 0; i < n; i++) {
            if(i == uf.find(i)) {
                int v = vertices[i];
                int e = edgeCnt[i];
                if(e == (v * (v - 1))/ 2) result++;
            }
        }
        return result;
    }
}

class UnionFind {
    int[] root;
    int[] rank;
    int component;

    public UnionFind(int n) {
        root = new int[n];
        rank = new int[n];
        component = n;
        for(int i = 0; i < n; i++) {
            root[i] = i;
        }
    }

    int find(int x) {
        while(root[x] != x) {
            root[x] = root[root[x]];
            x = root[x];
        }
        return root[x];
    }

    boolean union(int x, int y) {
        int rx = find(x);
        int ry = find(y);
        if(rx == ry) return false;
        if(rank[rx] < rank[ry]) {int t = rx; rx = ry; ry = t;}
        root[ry] = rx;
        if(rank[rx] == rank[ry]) rank[rx]++;
        component--;
        return true;
    }

    int numComponents() {
        return component;
    }
}