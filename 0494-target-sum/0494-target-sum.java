class Solution {
    private void helper(int[] nums, int target, int[] cnt, int i, int sum) {
        if(i == nums.length) {
            if(sum == target) {
                cnt[0]++;
            }
            return ;
        }

        sum += nums[i];
        helper(nums, target, cnt, i+1, sum);
        sum -= nums[i];

        sum -= nums[i];
        helper(nums, target, cnt, i+1, sum);
        sum += nums[i];
    }

    public int findTargetSumWays(int[] nums, int target) {
        int[] cnt = {0};
        helper(nums, target, cnt, 0, 0);
        return cnt[0];
    }
}