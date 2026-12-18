class Solution {
    public void sets(int[] nums, List<List<Integer>> res, List<Integer> temp, int i) {
        if(i == nums.length) {
            res.add(new ArrayList<>(temp));
            return ;
        }

        List<Integer> t = new ArrayList<>(temp);
        t.add(nums[i]);
        sets(nums, res, t, i+1);
        sets(nums, res, temp, i+1);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        sets(nums, res, temp, 0);

        return res;
    }
}