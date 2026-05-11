class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        for(int num : nums){
            String s = String.valueOf(num);
            for(char ch : s.toCharArray()){
                arr.add(ch - '0');
            }
        }
        int[] result = new int[ arr.size() ];
        for(int i = 0; i < arr.size(); i++){
            result[i] = arr.get(i);
        }
        return result;
    }
}