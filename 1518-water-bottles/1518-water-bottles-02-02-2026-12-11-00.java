class Solution {
    public int numWaterBottles(int fill, int ex) {
        int count = 0;
        int countF = fill;
        int countE = 0;
        do {
            count += countF;
            countE += countF;
            countF = countE / ex;
            countE = countE % ex;
        } while(countE + countF >= ex);
        return count + countF;
    }
}