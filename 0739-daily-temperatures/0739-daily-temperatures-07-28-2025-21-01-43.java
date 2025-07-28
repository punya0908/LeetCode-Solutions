class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> temp = new Stack<>();
        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
            while(!temp.isEmpty() && temperatures[i] > temperatures[temp.peek()]){
                int prev = temp.peek();
                temp.pop();
                ans[prev] = i - prev;
            }
            temp.push(i);
        }
        return ans;
    }
}