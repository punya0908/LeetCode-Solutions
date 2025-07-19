class Solution {
    public int orangesRotting(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int fresh = 0;
        int time = 0;
        Queue<ArrayList<Integer>> res = new LinkedList<>();
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(grid[i][j] == 2){
                    ArrayList<Integer> temp = new ArrayList<>();
                    temp.add(i);
                    temp.add(j);
                    res.add(temp);
                } else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        if(fresh == 0) return 0;
        int[] dx = {0,0,1,-1};
        int[] dy = {1,-1,0,0};
        while(!res.isEmpty()){
            int size = res.size();
            for(int i = 0; i < size; i++){
                ArrayList<Integer> temp = res.remove();
                for(int j = 0; j < 4; j++){
                    int x = temp.get(0) + dx[j];
                    int y = temp.get(1) + dy[j];
                    if(x >= 0 && y >= 0 && x < r && y < c && grid[x][y] == 1){
                        ArrayList<Integer> t = new ArrayList<>();
                        t.add(x);
                        t.add(y);
                        res.add(t);
                        grid[x][y] = 2;
                        fresh--;
                    }
                }
            }
            if(!res.isEmpty()) time++;
        }
        if(fresh == 0) return time;
        return -1;
    }
}