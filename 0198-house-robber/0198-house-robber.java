class Solution {
    private int []dp;
    public int rob(int[] nums) {
        dp = new int[nums.length+1];
        Arrays.fill(dp,-1);
        return solve(0,nums);
    }
    public int solve(int index, int[] nums){
        if(index>=nums.length) return 0;
        if(dp[index]!=-1) return dp[index];
        int left = nums[index]+solve(index+2,nums);
        int right = solve(index+1,nums);
        return dp[index]=Math.max(left,right);
    }
}