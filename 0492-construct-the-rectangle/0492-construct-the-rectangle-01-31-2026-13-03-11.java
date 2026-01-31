class Solution {
    public int[] constructRectangle(int area) {
        // int l = area;
        // int w = 1;
        // for(int i = 1; i*i <= area; i++){
        //     int j = area / i;
        //     if(i*j == area){
        //         w = i;
        //         l = j;
        //     }
        // }
        // return new int[]{l, w};
        int i = (int) Math.sqrt(area);
        while (i >= 1 && area % i != 0)
            i--;
        return new int[]{area / i, i};
    }
}