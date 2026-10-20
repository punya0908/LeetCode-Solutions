class Solution {
    public ArrayList<Integer> div(int n){
        double sqrtN = Math.sqrt(n);
        ArrayList<Integer> div = new ArrayList<>();
        for(int i = 1; i < sqrtN; i++){
            if(n % i == 0){
                div.add(i);
                div.add(n / i);
            }
        }

        int sqrtN2 = (int) sqrtN;
        if(n == sqrtN2 * sqrtN2) div.add(sqrtN2);
        return div;
    }

    public boolean sortableTest(int num, int[] nums){
        int N = nums.length;
        int loops = N / num;
        int max = 0;

        for(int i = 0; i < loops; i++){
            int min = nums[num * i];
            int curMax = min;
            int gap = 0;
            int prev = min;
            
            for(int j = 1; j < num; j++){
                int current = nums[num * i + j];
                min = Math.min(min, current);
                curMax = Math.max(curMax, current);
                if(current < prev) gap++;
                prev = current;
            }

            if(nums[num * i] < prev) gap++;
            if(gap > 1 || min < max) return false;

            max = curMax;
        }
        return true;
    }

    public int sortableIntegers(int[] nums) {
        ArrayList<Integer> div = div(nums.length);
        int sum = 0;

        for(int num: div){
            if(sortableTest(num, nums)) sum += num;
        }

        return sum;
    }
}