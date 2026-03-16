class Solution {
  public int[] getBiggestThree(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        TreeSet<Integer> set = new TreeSet<>();

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){

                set.add(grid[r][c]);
                if(set.size()>3) set.pollFirst();

                int maxSize=Math.min(Math.min(r,m-1-r),
                                     Math.min(c,n-1-c));

                for(int size=1;size<=maxSize;size++){

                    int sum=0;

                    int x=r-size;
                    int y=c;

                    for(int i=0;i<size;i++)
                        sum+=grid[x+i][y+i];

                    for(int i=0;i<size;i++)
                        sum+=grid[x+size+i][y+size-i];

                    for(int i=0;i<size;i++)
                        sum+=grid[x+2*size-i][y-i];

                    for(int i=0;i<size;i++)
                        sum+=grid[x+size-i][y-size+i];

                    set.add(sum);
                    if(set.size()>3) set.pollFirst();
                }
            }
        }

        int k=set.size();
        int[] res=new int[k];

        for(int i=k-1;i>=0;i--)
            res[i]=set.pollFirst();

        return res;
    }
}