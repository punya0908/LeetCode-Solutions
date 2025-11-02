class Solution {
    void direction(Set<List<Integer>> guarded, Set<List<Integer>> wall, Set<List<Integer>> guardSet, int x, int y, int dx, int dy, int m, int n){
        while(true){
            x += dx;
            y += dy;
            if(x >= 0 && x < m & y >= 0 && y < n && !wall.contains(Arrays.asList(x, y)) && !guardSet.contains(Arrays.asList(x,y))){
                guarded.add(Arrays.asList(x, y));
            } else break;
        }
        return;
    }
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        Set<List<Integer>> wall = new HashSet<>();
        Set<List<Integer>> guardSet = new HashSet<>();
        Set<List<Integer>> guarded = new HashSet<>();

        for (int[] g : guards) {
            guardSet.add(Arrays.asList(g[0], g[1]));
        }

        for (int[] w : walls) {
            wall.add(Arrays.asList(w[0], w[1]));
        }

        for (List<Integer> g : guardSet) {
            int x = g.get(0), y = g.get(1);
            direction(guarded, wall, guardSet, x, y, 1, 0, m, n);  // down
            direction(guarded, wall, guardSet, x, y, -1, 0, m, n); // up
            direction(guarded, wall, guardSet, x, y, 0, 1, m, n);  // right
            direction(guarded, wall, guardSet, x, y, 0, -1, m, n); // left
        }
        
        return (m * n) - guarded.size() - wall.size() - guardSet.size();
    }
}