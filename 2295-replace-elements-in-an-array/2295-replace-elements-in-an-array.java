class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int i = 0; i < operations.length; i++) {
            int u = operations[i][0];
            int v = operations[i][1];

            if(map.containsKey(u)) {
                int idx = map.get(u);
                nums[idx] = v;

                map.remove(u);
                map.put(v, idx);
            }
        }

        return nums;
    }
}