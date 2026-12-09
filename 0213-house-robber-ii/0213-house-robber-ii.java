class Solution {
    private int[] dp;

    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        dp = new int[n + 1];
        Arrays.fill(dp, -1);
        int pick1 = solve(0, nums,n-2);
        Arrays.fill(dp, -1);
        int pick2 = solve(1, nums,n-1);
        return Math.max(pick1, pick2);
    }

    private int solve(int index, int[] nums, int n) {
        if (index > n)
            return 0;
        if (dp[index] != -1)
            return dp[index];
        int left = nums[index] + solve(index + 2, nums,n);
        int right = solve(index + 1, nums,n);
        return dp[index] = Math.max(left, right);
    }
}