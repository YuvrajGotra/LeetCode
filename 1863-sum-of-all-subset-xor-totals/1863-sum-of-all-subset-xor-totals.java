class Solution {
    public int sets(int[] nums, int i, int xor) {
        if(i == nums.length) {
            return xor;
        }

        int pick = sets(nums, i+1, xor^nums[i]);
        int skip = sets(nums, i+1, xor);

        return pick+skip;
    }

    public int subsetXORSum(int[] nums) {
        return sets(nums, 0, 0);

        // int sum = 0;
        // for(List<Integer> it: res) {
        //     int t = 0;  
        //     for(int ele: it) {
        //         t = t ^ ele;
        //     }
        //     sum += t;
        // }
    }
}