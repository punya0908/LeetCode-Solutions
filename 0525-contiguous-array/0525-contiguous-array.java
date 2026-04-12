class Solution {
    public int findMaxLength(int[] arr) {

       int maximum=0;
        int sum=0;
        HashMap <Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                sum=sum-1;
            }
            else{
                sum=sum+1;
            }
            if(map.containsKey(sum)){
                int length=i-map.get(sum);
                maximum=Math.max(maximum,length);
            }
            else{
                map.put(sum,i);
            }

        }
        return maximum;
    }
}