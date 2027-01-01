class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length / 2;

        for(int ele: nums) {
            map.put(ele, map.getOrDefault(ele, 0)+1);
        }

        int res = 0;

        for(int ele: nums) {
            int temp = map.get(ele);

            if(temp > n) {
                res = ele;
            }
        }

        return res;
    }
}