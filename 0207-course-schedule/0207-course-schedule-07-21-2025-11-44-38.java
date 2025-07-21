class Solution {
    public boolean canFinish(int v, int[][] arr) {
        ArrayList<Integer>[] adj = new ArrayList[v];
        for(int i = 0; i < v; i++){
            adj[i] = new ArrayList<>();
        }
        for(int[] ar : arr){
            adj[ar[1]].add(ar[0]);
        }
        int[] indeg = new int[v];
        for(int i = 0; i < v; i++){
            for(int num : adj[i]){
                indeg[num]++;
            }
        }
        ArrayList<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < v; i++){
            if(indeg[i] == 0) q.offer(i);
        }
        while(!q.isEmpty()){
            int temp = q.remove();
            res.add(temp);
            for(int num : adj[temp]){
                indeg[num]--;
                if(indeg[num] == 0) q.offer(num);
            }
        }
        return res.size() == v;
    }
}