class Solution {

    class Pair {
        int index;
        int height;

        Pair(int index, int height) {
            this.index = index;
            this.height = height;
        }
    }

    public int largestRectangleArea(int[] heights) {
        
        Deque<Pair> stack = new ArrayDeque<>();
        int maxArea = 0;

        for(int i = 0; i < heights.length; i++) {
            int start = i;
            while(!stack.isEmpty() && stack.peek().height > heights[i]) {
                Pair temp = stack.pop();
                maxArea = Math.max(maxArea, temp.height * (i-temp.index));
                start = temp.index;
            }
            stack.push(new Pair(start, heights[i]));
        }

        for(Pair p : stack) {
            maxArea = Math.max(maxArea, p.height * (heights.length - p.index));
        }

        return maxArea;
    }
}