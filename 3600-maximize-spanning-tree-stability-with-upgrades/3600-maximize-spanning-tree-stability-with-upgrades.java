class Solution {
    public int maxStability(int n, int[][] edges, int k) {
        return findStab(n,edges,k);
    }
    public static class DSU{
        int par[];
        int rank[];
        DSU(int n){
            par = new int[n];
            rank = new int[n];
            for(int u=0;u<n;u++)
                par[u]=u;
        }
        public int find(int u){
            if(u!=par[u])
                return par[u]=find(par[u]);
            return u;
        }
        public boolean union(int u, int v){
            int ru = find(u); int rv = find(v);
            if(ru==rv)
                return false;
            if(rank[ru]>rank[rv]){
                par[rv]=ru;
            }else if(rank[rv]>rank[ru]){
                par[ru]=rv;
            }else{
                par[rv]=ru;
                rank[ru]++;
            }
            return true;
        }
    }
    public static int findStab(int n, int edges[][], int k){
        int max = 1;
        for(int edge[]:edges)
            if(edge[3]==1)
                max = Math.max(max,edge[2]);
            else
                max = Math.max(max,2*edge[2]);
        int l = 1; int h = max;
        int ans = -1;
        while(l<=h){
            int m = l+(h-l)/2;
            if(canComp(n,m,edges,k)){
                ans = m;
                l=m+1;
            }else{
                h=m-1;
            }
        }
        return ans;
    }
    private static boolean canComp(int n, int m, int edges[][], int k){
        DSU ds = new DSU(n);
        int comps = n;
        for(int edge[]:edges)
            if(edge[3]==1){
                if(edge[2]<m || !ds.union(edge[0],edge[1]))
                    return false;               
                comps--;
            }
        if(comps==1)
            return true;
        List<int[]> ue = new LinkedList<>();
        for(int edge[]:edges){
            if(edge[3]==0){
                if(edge[2]>=m){
                    if(ds.union(edge[0],edge[1]))
                        comps--;
                }else if(2*edge[2]>=m){
                    ue.add(edge);
                }
            }
        }
        for(int edge[]:ue){
            if(k==0 || comps==1)
                break;
            if(ds.union(edge[0],edge[1])){
                comps--;
                k--;
            }
        }
        return comps==1;
    }
}