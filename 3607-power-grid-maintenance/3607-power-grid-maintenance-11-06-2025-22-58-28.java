import java.util.*;

class Solution {
    public int[] processQueries(int c, int[][] connections, int[][] queries) {
        
        DSU dsu = new DSU(c);

        // 1️⃣ Union all connections to form components
        for (int[] edge : connections)
            dsu.union(edge[0], edge[1]);

        // 2️⃣ For each component, track which stations are online
        Map<Integer, TreeSet<Integer>> compOnline = new HashMap<>();
        for (int i = 1; i <= c; i++) {
            int root = dsu.find(i);
            compOnline.computeIfAbsent(root, k -> new TreeSet<>()).add(i);
        }

        boolean[] offline = new boolean[c + 1];
        List<Integer> resultList = new ArrayList<>(); // ✅ Fix 1: We need a dynamic list

        // 3️⃣ Process each query
        for (int[] q : queries) {
            int type = q[0], x = q[1];
            int root = dsu.find(x);
            
            if (type == 1) { // maintenance check
                if (!offline[x]) {
                    resultList.add(x); // ✅ Fix 2: You cannot call add() on an array
                } else {
                    TreeSet<Integer> onlineSet = compOnline.get(root);
                    if (onlineSet == null || onlineSet.isEmpty())
                        resultList.add(-1);
                    else
                        resultList.add(onlineSet.first());
                }
            } 
            else if (type == 2) { // take offline
                if (!offline[x]) {
                    offline[x] = true;
                    TreeSet<Integer> onlineSet = compOnline.get(root);
                    if (onlineSet != null)
                        onlineSet.remove(x);
                }
            }
        }

        // ✅ Fix 3: convert list to array before returning
        int[] result = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++)
            result[i] = resultList.get(i);
        
        return result;
    }

    // DSU class stays the same
    static class DSU {
        int[] parent, rank;
        
        DSU(int n) {
            parent = new int[n + 1];
            rank = new int[n + 1];
            for (int i = 1; i <= n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x)
                parent[x] = find(parent[x]);
            return parent[x];
        }

        void union(int a, int b) {
            int pa = find(a), pb = find(b);
            if (pa == pb) return;
            if (rank[pa] < rank[pb]) parent[pa] = pb;
            else if (rank[pa] > rank[pb]) parent[pb] = pa;
            else {
                parent[pb] = pa;
                rank[pa]++;
            }
        }
    }
}
