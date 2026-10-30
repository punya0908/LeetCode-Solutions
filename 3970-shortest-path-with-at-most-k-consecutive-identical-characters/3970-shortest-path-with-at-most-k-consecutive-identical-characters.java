class Solution {
    class Node{
        long w;
        int ch;
        int city;
        
        public Node(int city,long w,int ch){
            this.city=city;
            this.w=w;
            this.ch=ch;
        }
    }
    public int shortestPath(int n, int[][] edges, String labelschars, int k) {
        int[] chars=new int[n];
        char[] labels=labelschars.toCharArray();
        Arrays.fill(chars,Integer.MAX_VALUE);
         List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            adj.get(edge[0]).add(new int[]{edge[1],edge[2]});
          
        }
        PriorityQueue<Node> pq=new PriorityQueue<>((a,b)->Long.compare(a.w,b.w));
        pq.add(new Node(0,0,1));
        while(!pq.isEmpty()){
            Node nd=pq.poll();
            long w=nd.w;
            int ch=nd.ch;
            int city=nd.city;
            if(ch>=chars[city])continue;
            chars[city]=ch;
            if(city==n-1)return (int)w;
            for(int[] nbr:adj.get(city)){
                int nextcity=nbr[0];
                long totalweight=nbr[1]+w;
                int totalch=ch;
                if(city==nextcity) continue;
                if(labels[city]==labels[nextcity]) totalch++;
                else totalch=1;
                if(totalch>k) continue;
                pq.add(new Node(nextcity,totalweight,totalch));
            }
        }
        return -1;
    }
}