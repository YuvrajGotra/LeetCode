class Solution {
    public int trio(int n, int[] dp) {
        if(n <= 0) return 0;
        if(n == 1) return 1;
        if(dp[n] != -1) return dp[n];
        return dp[n] = trio(n-1, dp) + trio(n-2, dp) + trio(n-3, dp);
    }

    public int tribonacci(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return trio(n, dp);
    }
}