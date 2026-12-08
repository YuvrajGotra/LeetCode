class Solution {
    public int minimumAverageDifference(int[] nums) {
        long rightSum = 0;

        for(int ele: nums) rightSum += ele;

        long leftSum = 0;
        long minDiff = Integer.MAX_VALUE;
        long bestIdx = 0;

        for(int i = 0; i < nums.length; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

            int rightCnt = nums.length - i - 1;
            long leftAvg = leftSum / (i+1);
            long rightAvg = rightSum == 0 ? 0 : rightSum / rightCnt;
            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff) {
                minDiff = diff;
                bestIdx = i;
            }
        }

        return (int) bestIdx;
    }
}