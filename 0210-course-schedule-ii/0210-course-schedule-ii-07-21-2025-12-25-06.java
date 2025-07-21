class Solution {
    public int[] findOrder(int V, int[][] edges) {
        ArrayList<Integer>[] adj = new ArrayList[V];
        for(int i = 0; i < V; i++){
            adj[i] = new ArrayList<>();
        }
        for(int [] edge : edges){
            adj[edge[0]].add(edge[1]);
        }
        
        int[] indeg = new int[V];
        for(int i = 0; i < V; i++){
            for(int num : adj[i]){
                indeg[num]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < V; i++){
            if(indeg[i] == 0){
                q.offer(i);
            }
        }
        ArrayList<Integer> res = new ArrayList<>();
        while(!q.isEmpty()){
            int temp = q.remove();
            res.add(temp);
            for(int num : adj[temp]){
                indeg[num]--;
                if(indeg[num] == 0) q.offer(num);
            }
        }
        Collections.reverse(res);
        int[] ans = res.stream().mapToInt(Integer::intValue).toArray();
        if(ans.length != V) return new int[0];
        return ans;
    }
}