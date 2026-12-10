class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = nums[i];
        }

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            map.put(arr[i], i);
        }

        for(int i = 0; i < operations.length; i++) {
            int u = operations[i][0];
            int v = operations[i][1];

            if(map.containsKey(u)) {
                int idx = map.get(u);
                arr[idx] = v;

                map.remove(u);
                map.put(v, idx);
            }
        }

        return arr;
    }
}