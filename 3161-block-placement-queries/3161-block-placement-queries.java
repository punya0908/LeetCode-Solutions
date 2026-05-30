class Solution {
    public List<Boolean> getResults(int[][] queries) {
        int n=queries.length,maxX=0;
        for(int[] q:queries) maxX=Math.max(maxX,q[1]);
        SegTree seg=new SegTree(maxX+1);
        TreeSet<Integer> obs=new TreeSet<>();
        obs.add(0);
        List<Boolean> res=new ArrayList<>();
        for(int[] q:queries){
            if(q[0]==1){
                int x=q[1];
                int a=obs.floor(x); Integer b=obs.higher(x);
                obs.add(x);
                seg.set(x,x-a);
                if(b!=null) seg.set(b,b-x);
            }else{
                int x=q[1],sz=q[2];
                int prev=obs.floor(x);
                int best=Math.max(seg.max(0,x),x-prev);
                res.add(best>=sz);
            }
        }
        return res;
    }
    static final class SegTree{
        int n,size; int[] t;
        SegTree(int n){this.n=n; size=1; while(size<n) size<<=1; t=new int[size<<1];}
        void set(int p,int v){
            if(p<0||p>=n) return;
            int i=p+size; t[i]=v;
            for(i>>=1;i>0;i>>=1) t[i]=Math.max(t[i<<1],t[i<<1|1]);
        }
        int max(int l,int r){
            if(l<0) l=0; if(r>=n) r=n-1; if(l>r) return 0;
            int res=0,L=l+size,R=r+size;
            while(L<=R){
                if((L&1)==1) res=Math.max(res,t[L++]);
                if((R&1)==0) res=Math.max(res,t[R--]);
                L>>=1; R>>=1;
            }
            return res;
        }
    }
}