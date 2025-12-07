class Solution {
    public int countOdds(int low, int high) {
        int count = 0;
        if(low % 2 == 0){
            low--;
        } else count++;
        if(high % 2 == 0){
            high++;
        } else count++;
        high -= 2;
        high -= low;
        return count + (high/2);
    }
}