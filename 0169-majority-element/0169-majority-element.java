class Solution {
    public int majorityElement(int[] arr) {
        int result = arr[0];
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(result == arr[i]){
                count++;
            }
            else{
                count--;
            }
            if(count < 0){
                result = arr[i];
                count = 0;
            }
        }
        return result;
    }
}